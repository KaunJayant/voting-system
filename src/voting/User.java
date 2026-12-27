package voting;

public record User(String name, int age, String voterId) {
    public User {
        name = name.strip();
        voterId = voterId.strip().toUpperCase(java.util.Locale.ROOT);
        if (name.isEmpty() || name.length() > 50 || age < 18 || age > 130) {
            throw new IllegalArgumentException("Enter a name and an age between 18 and 130.");
        }
        if (!voterId.matches("[A-Z0-9-]{1,20}")) {
            throw new IllegalArgumentException("Use 1–20 letters, digits or hyphens for the ID.");
        }
    }
}
