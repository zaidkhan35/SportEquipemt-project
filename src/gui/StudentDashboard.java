package gui;

import gui.panels.*;
import gui.utils.UITheme;
import model.User;
import service.AuthService;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    private final User user;
    private final JTabbedPane tabs = new JTabbedPane();

    public StudentDashboard(User user) {
        super("SEMS – " + user.getName() + " [" + user.getRole() + "]");
        this.user = user;
        buildUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 600));
        setVisible(true);
    }

    private void buildUI() {
        setLayout(new BorderLayout());

        // Top bar
        add(buildTopBar(), BorderLayout.NORTH);

        // Tabs
        tabs.setFont(UITheme.FONT_BOLD);
        tabs.setBackground(UITheme.BG_PANEL);
        tabs.addTab("🏠  Dashboard",        new StudentHomePanel(user));
        tabs.addTab("🎒  Equipment Catalog", new EquipmentCatalogPanel());
        tabs.addTab("📋  My Requests",       new MyRequestsPanel());
        tabs.addTab("📜  Borrow History",    new BorrowHistoryPanel());
        tabs.addTab("💰  My Fines",          new MyFinesPanel());
        tabs.addTab("🔔  Notifications",     new NotificationsPanel(user));
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(UITheme.PRIMARY);
        bar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel logo = new JLabel("🏆 SEMS");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setForeground(Color.WHITE);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        JLabel userLabel = new JLabel("👤 " + user.getName() + "  |  " + user.getRole());
        userLabel.setFont(UITheme.FONT_BODY);
        userLabel.setForeground(Color.WHITE);
        JButton logout = UITheme.accentButton("Logout");
        logout.addActionListener(e -> {
            AuthService.logout();
            dispose();
            new LoginFrame();
        });
        right.add(userLabel);
        right.add(logout);

        bar.add(logo, BorderLayout.WEST);
        bar.add(right, BorderLayout.EAST);
        return bar;
    }
}
