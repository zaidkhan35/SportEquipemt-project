package gui.panels;
import gui.utils.UITheme;
import service.RequestService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class AllRequestsPanel extends JPanel {
    private final RequestService svc = new RequestService();
    private DefaultTableModel model;
    public AllRequestsPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("All Requests"), BorderLayout.NORTH);
        String[] cols = {"Request ID","User","Equipment","Qty","From","Till","Status","Rejection Reason"};
        model = new DefaultTableModel(cols, 0);
        JTable table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JButton refresh = UITheme.ghostButton("Refresh");
        refresh.addActionListener(e -> loadData());
        add(refresh, BorderLayout.SOUTH);
        loadData();
    }
    private void loadData() {
        model.setRowCount(0);
        try { for (String[] r : svc.getAllRequests()) model.addRow(new Object[]{r[0],r[1],r[2],r[3],r[4],r[5],r[6],r[8]}); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
}
