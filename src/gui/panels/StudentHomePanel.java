package gui.panels;
import gui.utils.UITheme;
import model.*;
import service.*;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class StudentHomePanel extends JPanel {
    public StudentHomePanel(User user) {
        setLayout(new BorderLayout(0, 20));
        setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(25, 30, 25, 30));
        JLabel welcome = new JLabel("Welcome back, " + user.getName() + "!");
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcome.setForeground(UITheme.PRIMARY);
        add(welcome, BorderLayout.NORTH);
        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 0));
        cards.setOpaque(false);
        try {
            long available = new EquipmentService().getAllEquipment().stream().filter(e -> "AVAILABLE".equals(e.getStatus())).count();
            cards.add(UITheme.statCard("Available Equipment", String.valueOf(available), UITheme.SUCCESS));
            long pending = new RequestService().getMyRequests().stream().filter(r -> "PENDING".equals(r[5])).count();
            cards.add(UITheme.statCard("My Pending Requests", String.valueOf(pending), UITheme.WARNING));
            long unpaid = new FineService().getMyFines().stream().filter(f -> "PENDING".equals(f[4])).count();
            cards.add(UITheme.statCard("Unpaid Fines", String.valueOf(unpaid), UITheme.DANGER));
        } catch (Exception e) {
            cards.add(UITheme.statCard("Loading...", "-", UITheme.TEXT_MUTED));
        }
        JPanel center = new JPanel(new BorderLayout(0, 15));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        JLabel tip = UITheme.bodyLabel("Use the tabs above to browse equipment, submit requests, and view your borrowing history.");
        tip.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(UITheme.BORDER), BorderFactory.createEmptyBorder(12,15,12,15)));
        tip.setBackground(Color.WHITE); tip.setOpaque(true);
        center.add(tip, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);
    }
}
