package gui;

import gui.utils.UITheme;
import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class RegisterDialog extends JDialog {

    private final JTextField  nameField  = UITheme.styledField();
    private final JTextField  emailField = UITheme.styledField();
    private final JPasswordField passField = UITheme.styledPasswordField();
    private final JTextField  extraField = UITheme.styledField(); // program/department
    private final JComboBox<String> roleCombo = UITheme.styledCombo(
        new String[]{"STUDENT", "TEACHER"});
    private final JLabel statusLabel = new JLabel(" ");
    private final AuthService auth = new AuthService();

    public RegisterDialog(JFrame parent) {
        super(parent, "Register New Account", true);
        buildUI();
        setSize(420, 500);
        setLocationRelativeTo(parent);
        setResizable(false);
    }

    private void buildUI() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(UITheme.BG_PANEL);
        p.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1;
        gc.insets = new Insets(4, 0, 4, 0);

        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.DANGER);

        JLabel title = UITheme.titleLabel("Create Account");

        gc.gridy = 0; p.add(title, gc);
        gc.gridy = 1; p.add(UITheme.bodyLabel("Full Name"), gc);
        gc.gridy = 2; p.add(nameField, gc);
        gc.gridy = 3; p.add(UITheme.bodyLabel("University Email"), gc);
        gc.gridy = 4; p.add(emailField, gc);
        gc.gridy = 5; p.add(UITheme.bodyLabel("Password"), gc);
        gc.gridy = 6; p.add(passField, gc);
        gc.gridy = 7; p.add(UITheme.bodyLabel("Role"), gc);
        gc.gridy = 8; p.add(roleCombo, gc);
        gc.gridy = 9; p.add(UITheme.bodyLabel("Program / Department"), gc);
        gc.gridy = 10; p.add(extraField, gc);
        gc.gridy = 11; gc.insets = new Insets(8, 0, 4, 0);
        p.add(statusLabel, gc);
        gc.gridy = 12;
        JButton btn = UITheme.primaryButton("Register");
        btn.setPreferredSize(new Dimension(0, 40));
        p.add(btn, gc);

        btn.addActionListener(e -> doRegister());
        setContentPane(p);
    }

    private void doRegister() {
        try {
            auth.register(
                nameField.getText().trim(),
                emailField.getText().trim(),
                new String(passField.getPassword()),
                (String) roleCombo.getSelectedItem(),
                extraField.getText().trim()
            );
            JOptionPane.showMessageDialog(this, "Account created! You can now log in.",
                "Success", JOptionPane.INFORMATION_MESSAGE);
            dispose();
        } catch (Exception ex) {
            statusLabel.setText("⚠ " + ex.getMessage());
        }
    }
}
