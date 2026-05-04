package gui;

import gui.panels.*;
import gui.utils.UITheme;
import model.User;
import service.AuthService;
import database.DatabaseManager;

import javax.swing.*;
import java.awt.*;

public class SportsHeadDashboard extends JFrame {
    private final User user;
    private final JTabbedPane tabs = new JTabbedPane();

    public SportsHeadDashboard(User user) {
        super("SEMS – Admin Dashboard [" + user.getName() + "]");
        this.user = user;
        buildUI();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(1000, 650));
        setVisible(true);
    }

    private void buildUI() {
        setLayout(new BorderLayout());
        add(buildTopBar(), BorderLayout.NORTH);

        tabs.setFont(UITheme.FONT_BOLD);
        tabs.setBackground(UITheme.BG_PANEL);
        tabs.addTab("🏠  Dashboard",        new AdminHomePanel());
        tabs.addTab("📦  Inventory",        new InventoryPanel());
        tabs.addTab("⏳  Pending Requests", new ApprovalPanel());
        tabs.addTab("📋  All Requests",     new AllRequestsPanel());
        tabs.addTab("🎯  Issue Equipment",  new IssueEquipmentPanel());
        tabs.addTab("↩️  Return Equipment", new ReturnEquipmentPanel());
        tabs.addTab("💰  Fines",            new FinesPanel());
        tabs.addTab("🔔  Notifications",    new NotificationsPanel(user));
        tabs.addTab("👥  Users",            new UsersPanel());
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel buildTopBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(UITheme.BG_DARK);
        bar.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel logo = new JLabel("🏆 SEMS – Sports Head Portal");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 18));
        logo.setForeground(UITheme.ACCENT);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        right.setOpaque(false);
        JLabel userLabel = new JLabel("🔑 " + user.getName());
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
