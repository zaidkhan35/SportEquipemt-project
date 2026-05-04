package gui.panels;
import gui.utils.UITheme;
import service.RequestService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ApprovalPanel extends JPanel {
    private final RequestService svc = new RequestService();
    private DefaultTableModel model;
    private JTable table;
    public ApprovalPanel() {
        setLayout(new BorderLayout(0,10));
        setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        JLabel title = UITheme.titleLabel("Pending Approval Requests (UC-03)");
        title.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
        add(title, BorderLayout.NORTH);
        String[] cols = {"Request ID","Student/Teacher","Equipment","Qty","From","Till","Purpose"};
        model = new DefaultTableModel(cols, 0);
        table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        JPanel south = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        south.setOpaque(false);
        JButton approve = UITheme.primaryButton("Approve");
        JButton reject  = UITheme.dangerButton("Reject");
        JButton refresh = UITheme.ghostButton("Refresh");
        approve.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a request first."); return; }
            try { svc.approveRequest(model.getValueAt(row,0).toString()); JOptionPane.showMessageDialog(this,"Approved!","Done",JOptionPane.INFORMATION_MESSAGE); loadData(); }
            catch (Exception ex) { err(ex.getMessage()); }
        });
        reject.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select a request first."); return; }
            String reason = JOptionPane.showInputDialog(this,"Enter rejection reason:","Reject",JOptionPane.WARNING_MESSAGE);
            if (reason == null) return;
            try { svc.rejectRequest(model.getValueAt(row,0).toString(), reason); loadData(); }
            catch (Exception ex) { err(ex.getMessage()); }
        });
        refresh.addActionListener(e -> loadData());
        south.add(approve); south.add(reject); south.add(refresh);
        add(south, BorderLayout.SOUTH);
        loadData();
    }
    private void loadData() {
        model.setRowCount(0);
        try { for (String[] r : svc.getPendingRequests()) model.addRow(new Object[]{r[0],r[1],r[2],r[3],r[4],r[5],r[7]}); }
        catch (Exception ex) { err(ex.getMessage()); }
    }
    private void err(String m) { JOptionPane.showMessageDialog(this,m,"Error",JOptionPane.ERROR_MESSAGE); }
}
