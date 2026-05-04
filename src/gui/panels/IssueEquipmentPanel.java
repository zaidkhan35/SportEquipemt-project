package gui.panels;
import gui.utils.UITheme;
import service.RequestService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class IssueEquipmentPanel extends JPanel {
    private final RequestService svc = new RequestService();
    private DefaultTableModel model;
    private JTable table;
    public IssueEquipmentPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Issue Equipment (UC-04)"), BorderLayout.NORTH);
        String[] cols = {"Request ID","User","Equipment","Qty","From","Till","Purpose"};
        model = new DefaultTableModel(cols, 0);
        table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT,10,5));
        south.setOpaque(false);
        JButton issueBtn = UITheme.primaryButton("Issue Equipment");
        JButton refreshBtn = UITheme.ghostButton("Refresh");
        issueBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this,"Select a request.","Error",JOptionPane.ERROR_MESSAGE); return; }
            try {
                svc.issueEquipment(model.getValueAt(row,0).toString());
                JOptionPane.showMessageDialog(this,"Equipment issued!","Done",JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        });
        refreshBtn.addActionListener(e -> loadData());
        south.add(issueBtn); south.add(refreshBtn);
        add(south, BorderLayout.SOUTH);
        loadData();
    }
    private void loadData() {
        model.setRowCount(0);
        try { for (String[] r : svc.getAllRequests()) if ("APPROVED".equals(r[6])) model.addRow(new Object[]{r[0],r[1],r[2],r[3],r[4],r[5],r[7]}); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
}
