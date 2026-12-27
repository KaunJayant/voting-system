package voting;

import java.util.Scanner;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Mock election | [C] Console  [G] Desktop: ");
        String mode = input.nextLine().strip();
        if (mode.equalsIgnoreCase("G")) {
            SwingUtilities.invokeLater(() -> new VotingSystemGUI().setVisible(true));
        } else if (mode.equalsIgnoreCase("C")) {
            runConsole(input);
        } else {
            System.out.println("Choose C or G.");
        }
    }

    private static String ask(Scanner input, String prompt) {
        System.out.print(prompt + ": ");
        return input.nextLine().strip();
    }

    private static void runConsole(Scanner input) {
        while (true) {
            System.out.print("[R] Register  [V] Vote  [T] Totals  [Q] Quit: ");
            try {
                String action = input.nextLine().strip().toUpperCase();
                switch (action) {
                    case "R" -> {
                        String name = ask(input, "Name");
                        int age = Integer.parseInt(ask(input, "Age"));
                        String id = ask(input, "Voter ID");
                        boolean ok = Registration.registerUser(new User(name, age, id));
                        System.out.println(ok ? "Registration successful." : "ID already registered.");
                    }
                    case "V" -> {
                        String id = ask(input, "Voter ID");
                        String party = ask(input, String.join(" / ", VotingSystem.PARTIES));
                        System.out.println(VotingSystem.castVote(id, party)
                            ? "Vote recorded." : "Check registration, party and previous votes.");
                    }
                    case "T" -> System.out.print(VotingSystem.results());
                    case "Q" -> { return; }
                    default -> System.out.println("Unknown option.");
                }
            } catch (NumberFormatException ex) {
                System.out.println("Age must be a whole number.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println(ex.getMessage());
            } catch (java.util.NoSuchElementException ex) {
                return;
            }
        }
    }
}
