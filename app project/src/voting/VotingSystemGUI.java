package voting;

import javax.swing.*;
import java.awt.*;

public class VotingSystemGUI extends JFrame {
    private JTextField nameField, ageField, voterIDField;
    private JComboBox<String> partyComboBox;
    private CardLayout cardLayout;
    private JPanel cardPanel;

    public VotingSystemGUI() {
        setTitle("Voting System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Create panels
        cardPanel.add(createMainPanel(), "main");
        cardPanel.add(createRegistrationPanel(), "register");
        cardPanel.add(createVotingPanel(), "vote");

        add(cardPanel);
    }

    private JPanel createMainPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        JButton registerButton = new JButton("Register");
        JButton voteButton = new JButton("Vote");

        registerButton.addActionListener(e -> cardLayout.show(cardPanel, "register"));
        voteButton.addActionListener(e -> cardLayout.show(cardPanel, "vote"));

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(registerButton, gbc);

        gbc.gridx = 1;
        panel.add(voteButton, gbc);

        return panel;
    }

    private JPanel createRegistrationPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        nameField = new JTextField(15);
        ageField = new JTextField(15);
        voterIDField = new JTextField(15);
        JButton submitButton = new JButton("Register");
        JButton backButton = new JButton("Back");

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        panel.add(nameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1;
        panel.add(ageField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(new JLabel("Voter ID:"), gbc);
        gbc.gridx = 1;
        panel.add(voterIDField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        panel.add(backButton, gbc);
        gbc.gridx = 1;
        panel.add(submitButton, gbc);

        submitButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                String voterID = voterIDField.getText();

                User user = new User(name, age, voterID);
                boolean success = Registration.registerUser(user);
                
                JOptionPane.showMessageDialog(this, 
                    success ? "Registration successful!" : "Registration failed!");
                
                if (success) {
                    nameField.setText("");
                    ageField.setText("");
                    voterIDField.setText("");
                    cardLayout.show(cardPanel, "main");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid age!");
            }
        });

        backButton.addActionListener(e -> {
            cardLayout.show(cardPanel, "main");
            nameField.setText("");
            ageField.setText("");
            voterIDField.setText("");
        });

        return panel;
    }

    private JPanel createVotingPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        voterIDField = new JTextField(15);
        String[] parties = {"Democratic Party", "Republican Party", "Independent Party"};
        partyComboBox = new JComboBox<>(parties);
        JButton submitButton = new JButton("Cast Vote");
        JButton backButton = new JButton("Back");

        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(new JLabel("Voter ID:"), gbc);
        gbc.gridx = 1;
        panel.add(voterIDField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        panel.add(new JLabel("Select Party:"), gbc);
        gbc.gridx = 1;
        panel.add(partyComboBox, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        panel.add(backButton, gbc);
        gbc.gridx = 1;
        panel.add(submitButton, gbc);

        submitButton.addActionListener(e -> {
            String voterID = voterIDField.getText();
            String party = (String) partyComboBox.getSelectedItem();
            
            boolean success = VotingSystem.castVote(voterID, party);
            
            JOptionPane.showMessageDialog(this, 
                success ? "Vote cast successfully!" : "Voting failed!");
            
            if (success) {
                voterIDField.setText("");
                cardLayout.show(cardPanel, "main");
            }
        });

        backButton.addActionListener(e -> {
            cardLayout.show(cardPanel, "main");
            voterIDField.setText("");
        });

        return panel;
    }
}