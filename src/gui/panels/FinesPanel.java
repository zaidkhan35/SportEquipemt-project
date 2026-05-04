package gui.panels;
import gui.utils.UITheme;
import service.FineService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class FinesPanel extends JPanel {
    public FinesPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Fines Management"), BorderLayout.NORTH);
        String[] cols = {"Fine ID","User","Amount (PKR)","Reason","Status","Date"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        try { for (String[] r : new FineService().getAllFines()) model.addRow(r); } catch (Exception ignored) {}
    }
}
