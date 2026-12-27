import javax.swing.*;
import java.util.Scanner;
package voting;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Voting System!");

        System.out.print("Do you want to use the CLI or GUI? (C/G): ");
        String interfaceType = scanner.nextLine().trim().toUpperCase();

        if (interfaceType.equals("C")) {
            runCLI();
        } else if (interfaceType.equals("G")) {
            SwingUtilities.invokeLater(() -> {
                new VotingSystemGUI().setVisible(true);
            });
        } else {
            System.out.println("Invalid option.");
        }
        scanner.close();
    }

    private static void runCLI() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Do you want to Register or Vote? (R/V): ");
        String action = scanner.nextLine().trim().toUpperCase();

        if (action.equals("R")) {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.print("Enter Voter ID: ");
            String voterID = scanner.nextLine();

            User newUser = new User(name, age, voterID);
            boolean registered = Registration.registerUser(newUser);
            System.out.println(registered ? "Registration successful!" : "Voter ID already registered.");

        } else if (action.equals("V")) {
            System.out.print("Enter Voter ID: ");
            String voterID = scanner.nextLine();
            System.out.println("Choose Party: [Democratic Party, Republican Party, Independent Party]");

            String party = scanner.nextLine();
            boolean voted = VotingSystem.castVote(voterID, party);
            System.out.println(voted ? "Vote cast successfully!" : "Vote failed. Please try again.");
        } else {
            System.out.println("Invalid option.");
        }
        scanner.close();
    }
}
