package gui.panels;
import gui.utils.UITheme;
import model.User;
import database.DatabaseManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class UsersPanel extends JPanel {
    public UsersPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Registered Users"), BorderLayout.NORTH);
        String[] cols = {"User ID","Name","Email","Role"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        try { for (User u : DatabaseManager.getInstance().getAllUsers()) model.addRow(new Object[]{u.getUserId(),u.getName(),u.getEmail(),u.getRole()}); } catch (Exception ignored) {}
    }
}
