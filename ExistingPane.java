import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ExistingPane extends VBox {

    public ExistingPane(Stage primaryStage) {
        Label title = new Label("\u2728 My Digi-Dex \u2728");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: magenta; -fx-font-family: 'Courier New';");

        VBox cardsBox = new VBox(15);
        cardsBox.setPadding(new Insets(20));

        List<Profile> sortedProfiles = Rolodex.getProfiles().stream()
                .sorted(Comparator
                        .comparing((Profile p) -> p.getColorCode().toString())
                        .thenComparing(Profile::getName, String.CASE_INSENSITIVE_ORDER))
                .collect(Collectors.toList());

        for (Profile profile : sortedProfiles) {
            VBox card = new VBox(8);
            card.setPadding(new Insets(10));
            card.setStyle("-fx-background-color: black; -fx-border-color: white; -fx-border-width: 2; -fx-background-radius: 8; -fx-border-radius: 8;");

            HBox tab = new HBox();
            tab.setPrefHeight(10);
            tab.setBackground(new Background(new BackgroundFill(profile.getColorCode(), new CornerRadii(8, 8, 0, 0, false), Insets.EMPTY)));

            Label nameLabel = new Label("Name: " + profile.getName());
            nameLabel.setTextFill(Color.CYAN);
            Label numberLabel = new Label("Phone: " + profile.getNumber());
            numberLabel.setTextFill(Color.LIGHTYELLOW);
            Label emailLabel = new Label("Email: " + profile.getEmail());
            emailLabel.setTextFill(Color.LIGHTGREEN);
            Label industryLabel = new Label("Industry: " + profile.getIndustry());
            industryLabel.setTextFill(Color.ORANGE);

            nameLabel.setStyle("-fx-font-family: 'Courier New';");
            numberLabel.setStyle("-fx-font-family: 'Courier New';");
            emailLabel.setStyle("-fx-font-family: 'Courier New';");
            industryLabel.setStyle("-fx-font-family: 'Courier New';");

            card.getChildren().addAll(tab, nameLabel, numberLabel, emailLabel, industryLabel);
            cardsBox.getChildren().add(card);
        }

        ScrollPane scrollPane = new ScrollPane(cardsBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: black;");

        // Update this part to avoid casting ScrollPane to VBox directly
        VBox scrollPaneContent = (VBox) scrollPane.getContent();

        Button backButton = new Button("\u25C0 Back");
        backButton.setStyle("-fx-background-color: magenta; -fx-text-fill: black; -fx-font-family: 'Courier New'; -fx-font-weight: bold;");
        backButton.setOnAction(e -> primaryStage.setScene(InitialPane.createInitialScene(primaryStage)));

        this.setAlignment(Pos.TOP_CENTER);
        this.setSpacing(20);
        this.setPadding(new Insets(20));
        this.setStyle("-fx-background-color: darkblue;");
        this.getChildren().addAll(title, scrollPane, backButton);
    }
}
