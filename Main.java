import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        Application.launch(InitialPane.class, args) ;
        Profile myprofile = new Profile("Jane Smith","873-999-0034","jsmith@workmail.com","finance");
    }
}

