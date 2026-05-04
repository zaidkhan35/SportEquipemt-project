package gui.panels;
import gui.utils.UITheme;
import database.DatabaseManager;
import javax.swing.*;
import java.awt.*;

public class AdminHomePanel extends JPanel {
    public AdminHomePanel() {
        setLayout(new BorderLayout(0, 20));
        setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        JLabel title = new JLabel("Admin Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(UITheme.PRIMARY);
        add(title, BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(2, 2, 20, 20));
        cards.setOpaque(false);
        try {
            int[] stats = DatabaseManager.getInstance().getDashboardStats();
            cards.add(UITheme.statCard("Pending Requests", String.valueOf(stats[0]), UITheme.WARNING));
            cards.add(UITheme.statCard("Items Borrowed",   String.valueOf(stats[1]), UITheme.PRIMARY));
            cards.add(UITheme.statCard("Total Equipment",  String.valueOf(stats[2]), UITheme.SUCCESS));
            cards.add(UITheme.statCard("Unpaid Fines",     String.valueOf(stats[3]), UITheme.DANGER));
        } catch (Exception e) {
            cards.add(UITheme.statCard("-", "-", UITheme.TEXT_MUTED));
        }
        add(cards, BorderLayout.CENTER);
    }
}
