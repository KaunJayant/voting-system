package voting;

import java.awt.*;
import javax.swing.*;

public class VotingSystemGUI extends JFrame {
    public VotingSystemGUI() {
        super("Mock election");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        var tabs = new JTabbedPane();
        tabs.addTab("Register", registrationPanel());
        tabs.addTab("Vote", ballotPanel());
        var totals = new JTextArea(5, 28);
        totals.setEditable(false);
        totals.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        tabs.addTab("Totals", totals);
        tabs.addChangeListener(event -> {
            if (tabs.getSelectedComponent() == totals) {
                try {
                    totals.setText(VotingSystem.results());
                } catch (IllegalStateException ex) {
                    totals.setText(ex.getMessage());
                }
            }
        });
        add(tabs);
        pack();
        setMinimumSize(new Dimension(480, 265));
        setLocationRelativeTo(null);
    }

    private JPanel form() {
        var panel = new JPanel(new GridLayout(4, 2, 10, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return panel;
    }

    private void field(JPanel panel, String title, JComponent component) {
        var label = new JLabel(title);
        label.setLabelFor(component);
        panel.add(label);
        panel.add(component);
    }

    private JPanel registrationPanel() {
        var panel = form();
        var name = new JTextField(16);
        var age = new JTextField();
        var id = new JTextField();
        field(panel, "Name", name);
        field(panel, "Age (18+)", age);
        field(panel, "Voter ID", id);
        var submit = new JButton("Register");
        field(panel, "Use demo details only", submit);
        submit.addActionListener(event -> {
            try {
                User user = new User(name.getText(), Integer.parseInt(age.getText().strip()), id.getText());
                if (Registration.registerUser(user)) {
                    name.setText("");
                    age.setText("");
                    id.setText("");
                    JOptionPane.showMessageDialog(this, "Registered. Open Vote to cast a ballot.");
                } else {
                    JOptionPane.showMessageDialog(this, "This ID is already registered.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Age must be a whole number.");
            } catch (IllegalArgumentException | IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        return panel;
    }

    private JPanel ballotPanel() {
        var panel = form();
        var id = new JTextField();
        var party = new JComboBox<>(VotingSystem.PARTIES.toArray(String[]::new));
        party.setSelectedIndex(-1);
        field(panel, "Voter ID", id);
        field(panel, "Party", party);
        var submit = new JButton("Cast vote");
        field(panel, "One vote per ID", submit);
        submit.addActionListener(event -> {
            if (party.getSelectedIndex() < 0) {
                JOptionPane.showMessageDialog(this, "Select a party first.");
                return;
            }
            try {
                if (VotingSystem.castVote(id.getText(), (String) party.getSelectedItem())) {
                    id.setText("");
                    party.setSelectedIndex(-1);
                    JOptionPane.showMessageDialog(this, "Vote recorded.");
                } else {
                    JOptionPane.showMessageDialog(this, "Check registration and previous votes.");
                }
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
        return panel;
    }
}
