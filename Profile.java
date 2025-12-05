public class Profile {
    private String name;
    private String number;
    private String email;
    private String industry;

    public Profile(String name, String number, String email, String industry) {
        this.setName(name);
        this.setNumber(number);
        this.setEmail(email);
        this.setIndustry(industry);
    }

    public Profile() {
        this.setName("");
        this.setNumber("");
        this.setEmail("");
        this.setIndustry("");
    }
    public javafx.scene.paint.Color getColorCode() {
        return switch (industry.toLowerCase()) {
            case "technology" -> javafx.scene.paint.Color.LIGHTBLUE;
            case "finance" -> javafx.scene.paint.Color.LIGHTGREEN;
            case "healthcare" -> javafx.scene.paint.Color.LIGHTPINK;
            default -> javafx.scene.paint.Color.LIGHTGRAY;
        };
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    @Override
    public String toString() {
        String output = name + " " + number + " " + email + " " + industry;
        return output;
    }
}
