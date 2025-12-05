import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class NewPane extends VBox {

    public NewPane(Stage primaryStage) {
        setSpacing(20);  // Increase spacing between elements
        setPadding(new Insets(20));
        setStyle("-fx-background-color: darkblue;");
        setAlignment(Pos.CENTER);

        Label title = new Label("Add New Contact");
        title.setStyle("-fx-font-size: 24px; -fx-text-fill: magenta; -fx-font-family: 'Courier New';");

        // Create buttons with more spacing between them
        Button scanBtn = new Button("📷 Scan QR Code");
        Button manualBtn = new Button("✍️ Enter Manually");
        Button backBtn = new Button("⬅ Back");

        // Apply styles to buttons
        scanBtn.setStyle("-fx-background-color: #00ffff; -fx-font-family: 'Courier New';");
        manualBtn.setStyle("-fx-background-color: #ff66ff; -fx-font-family: 'Courier New';");
        backBtn.setStyle("-fx-background-color: magenta; -fx-font-family: 'Courier New';");

        // Add buttons with appropriate spacing
        VBox buttonBox = new VBox(15, scanBtn, manualBtn, backBtn);
        buttonBox.setAlignment(Pos.CENTER);

        getChildren().addAll(title, buttonBox);

        // Set actions for buttons
        scanBtn.setOnAction(e -> scanQRCode(primaryStage));
        manualBtn.setOnAction(e -> showManualEntry(primaryStage));
        backBtn.setOnAction(e -> primaryStage.setScene(InitialPane.createInitialScene(primaryStage)));
    }

    private void showManualEntry(Stage primaryStage) {
        getChildren().clear();

        // Create input fields with better spacing
        TextField nameField = new TextField();
        nameField.setPromptText("Name");
        nameField.setMaxWidth(300); // Set max width for input fields

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");
        phoneField.setMaxWidth(300);

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        emailField.setMaxWidth(300);

        TextField industryField = new TextField();
        industryField.setPromptText("Industry");
        industryField.setMaxWidth(300);

        // Create save and back buttons
        Button saveBtn = new Button("💾 Save Contact");
        saveBtn.setStyle("-fx-background-color: lime; -fx-font-family: 'Courier New';");

        Button backBtn = new Button("⬅ Back");
        backBtn.setOnAction(e -> {
            getChildren().clear();
            new NewPane(primaryStage); // Reset the pane
            primaryStage.setScene(new Scene(new NewPane(primaryStage), 500, 600));
        });

        saveBtn.setOnAction(e -> {
            Profile profile = new Profile(
                    nameField.getText(),
                    phoneField.getText(),
                    emailField.getText(),
                    industryField.getText()
            );
            Rolodex.addProfile(profile);

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Contact saved to Digi-Dex!");
            alert.showAndWait();
            primaryStage.setScene(InitialPane.createInitialScene(primaryStage));
        });

        // Add fields and buttons with spacing
        VBox formBox = new VBox(15, nameField, phoneField, emailField, industryField, saveBtn, backBtn);
        formBox.setAlignment(Pos.CENTER);

        getChildren().add(formBox);
    }

    private void scanQRCode(Stage primaryStage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select QR Code Image");
        File file = fileChooser.showOpenDialog(primaryStage);
        if (file != null) {
            try {
                BufferedImage bufferedImage = ImageIO.read(file);
                LuminanceSource source = new BufferedImageLuminanceSource(bufferedImage);
                BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));
                Result result = new MultiFormatReader().decode(bitmap);

                String qrText = result.getText();
                // Assume QR format: name,phone,email,industry
                String[] data = qrText.split(",");
                if (data.length == 4) {
                    Profile profile = new Profile(data[0], data[1], data[2], data[3]);
                    Rolodex.addProfile(profile);

                    Alert alert = new Alert(Alert.AlertType.INFORMATION, "Scanned and added: " + profile.getName());
                    alert.showAndWait();
                    primaryStage.setScene(InitialPane.createInitialScene(primaryStage));
                } else {
                    showError("QR Code format incorrect. Expected: name,phone,email,industry");
                }
            } catch (Exception ex) {
                showError("Could not read QR code.");
                ex.printStackTrace();
            }
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.showAndWait();
    }
}
