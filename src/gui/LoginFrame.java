package gui;

import gui.utils.UITheme;
import service.AuthService;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private final JTextField     emailField    = UITheme.styledField();
    private final JPasswordField passwordField = UITheme.styledPasswordField();
    private final JButton        loginBtn      = UITheme.primaryButton("Login");
    private final JButton        registerBtn   = UITheme.ghostButton("Register New Account");
    private final JLabel         statusLabel   = new JLabel(" ");
    private final AuthService    authService   = new AuthService();

    public LoginFrame() {
        super("Sports Equipment Management System – Login");
        UITheme.applyGlobalLook();
        buildUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    private void buildUI() {
        setLayout(new BorderLayout());

        // Left hero panel
        JPanel hero = new JPanel(new GridBagLayout());
        hero.setBackground(UITheme.PRIMARY);
        hero.setPreferredSize(new Dimension(380, 600));
        JPanel heroContent = new JPanel();
        heroContent.setOpaque(false);
        heroContent.setLayout(new BoxLayout(heroContent, BoxLayout.Y_AXIS));

        JLabel icon = new JLabel("🏆");
        icon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        icon.setAlignmentX(CENTER_ALIGNMENT);

        JLabel title = new JLabel("SEMS");
        title.setFont(new Font("Segoe UI", Font.BOLD, 42));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("<html><center>Sports Equipment<br>Management System</center></html>");
        subtitle.setFont(UITheme.FONT_BODY);
        subtitle.setForeground(new Color(255, 255, 255, 180));
        subtitle.setAlignmentX(CENTER_ALIGNMENT);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel univ = new JLabel("FAST-NUCES Peshawar");
        univ.setFont(UITheme.FONT_SMALL);
        univ.setForeground(UITheme.ACCENT);
        univ.setAlignmentX(CENTER_ALIGNMENT);

        heroContent.add(Box.createVerticalStrut(20));
        heroContent.add(icon);
        heroContent.add(Box.createVerticalStrut(15));
        heroContent.add(title);
        heroContent.add(Box.createVerticalStrut(8));
        heroContent.add(subtitle);
        heroContent.add(Box.createVerticalStrut(30));
        heroContent.add(univ);

        hero.add(heroContent);

        // Right form panel
        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(UITheme.BG_PANEL);
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.insets = new Insets(6, 40, 6, 40);
        gc.weightx = 1;

        JLabel welcome = UITheme.titleLabel("Welcome Back");
        JLabel sub2 = UITheme.bodyLabel("Sign in to your account");
        sub2.setForeground(UITheme.TEXT_MUTED);

        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.DANGER);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Hint labels
        JLabel emailHint = new JLabel("Demo: admin@fast.edu.pk / admin123");
        emailHint.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        emailHint.setForeground(UITheme.TEXT_MUTED);

        gc.gridy = 0; gc.insets = new Insets(30, 40, 4, 40);
        form.add(welcome, gc);
        gc.gridy = 1; gc.insets = new Insets(0, 40, 20, 40);
        form.add(sub2, gc);
        gc.gridy = 2; gc.insets = new Insets(6, 40, 2, 40);
        form.add(UITheme.bodyLabel("University Email"), gc);
        gc.gridy = 3; gc.insets = new Insets(0, 40, 6, 40);
        form.add(emailField, gc);
        gc.gridy = 4; gc.insets = new Insets(0, 40, 2, 40);
        form.add(UITheme.bodyLabel("Password"), gc);
        gc.gridy = 5; gc.insets = new Insets(0, 40, 6, 40);
        form.add(passwordField, gc);
        gc.gridy = 6; gc.insets = new Insets(0, 40, 2, 40);
        form.add(emailHint, gc);
        gc.gridy = 7; gc.insets = new Insets(4, 40, 4, 40);
        form.add(statusLabel, gc);
        gc.gridy = 8; gc.insets = new Insets(4, 40, 6, 40);
        loginBtn.setPreferredSize(new Dimension(0, 42));
        form.add(loginBtn, gc);
        gc.gridy = 9; gc.insets = new Insets(4, 40, 30, 40);
        form.add(registerBtn, gc);

        add(hero, BorderLayout.WEST);
        add(form, BorderLayout.CENTER);

        // Events
        loginBtn.addActionListener(e -> doLogin());
        passwordField.addActionListener(e -> doLogin());
        registerBtn.addActionListener(e -> openRegister());
    }

    private void doLogin() {
        String email = emailField.getText().trim();
        String pass  = new String(passwordField.getPassword());
        loginBtn.setEnabled(false);
        loginBtn.setText("Signing in...");
        SwingWorker<User, Void> worker = new SwingWorker<>() {
            @Override protected User doInBackground() throws Exception {
                return authService.login(email, pass);
            }
            @Override protected void done() {
                try {
                    User u = get();
                    dispose();
                    openDashboard(u);
                } catch (Exception ex) {
                    statusLabel.setText("⚠ " + ex.getCause().getMessage());
                    loginBtn.setEnabled(true);
                    loginBtn.setText("Login");
                    passwordField.setText("");
                }
            }
        };
        worker.execute();
    }

    private void openDashboard(User u) {
        switch (u.getRole()) {
            case "SPORTS_HEAD" -> new SportsHeadDashboard(u);
            default            -> new StudentDashboard(u);
        }
    }

    private void openRegister() {
        new RegisterDialog(this).setVisible(true);
    }
}
