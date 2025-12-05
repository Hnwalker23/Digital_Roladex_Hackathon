
import java.util.ArrayList;
import java.util.List;

public class Rolodex {
    private static final List<Profile> profiles = new ArrayList<>();

    static {
        profiles.add(new Profile("Alice", "1234567890", "alice@example.com", "Technology"));
        profiles.add(new Profile("Bob", "9876543210", "bob@example.com", "Finance"));
        profiles.add(new Profile("Charlie", "5556667777", "charlie@example.com", "Healthcare"));
        profiles.add(new Profile("Dave", "3334445555", "dave@example.com", "Technology"));
        // Add more profiles as needed
    }

    public static List<Profile> getProfiles() {
        return profiles;
    }
    public static void addProfile(Profile profile) {
        profiles.add(profile);
    }
}
