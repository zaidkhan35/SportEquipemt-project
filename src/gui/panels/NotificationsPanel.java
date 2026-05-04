package gui.panels;
import gui.utils.UITheme;
import model.User;
import database.DatabaseManager;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class NotificationsPanel extends JPanel {
    public NotificationsPanel(User user) {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Notifications"), BorderLayout.NORTH);
        String[] cols = {"ID","Message","Type","Date","Read"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        try { for (String[] r : DatabaseManager.getInstance().getNotificationsForUser(user.getUserId())) model.addRow(new Object[]{r[0],r[1],r[2],r[3],"1".equals(r[4])?"Yes":"No"}); } catch (Exception ignored) {}
    }
}
