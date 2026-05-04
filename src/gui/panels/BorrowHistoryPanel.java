package gui.panels;
import gui.utils.UITheme;
import service.RequestService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class BorrowHistoryPanel extends JPanel {
    public BorrowHistoryPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Borrowing History (FR-16)"), BorderLayout.NORTH);
        String[] cols = {"Request ID","Equipment","Qty","From","Till","Status","Rejection Reason"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        try { for (String[] r : new RequestService().getMyRequests()) model.addRow(r); } catch (Exception ignored) {}
    }
}
