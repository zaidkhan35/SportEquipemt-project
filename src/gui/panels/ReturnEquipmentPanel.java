package gui.panels;
import gui.utils.UITheme;
import service.RequestService;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
public class ReturnEquipmentPanel extends JPanel {
    private final RequestService svc = new RequestService();
    private DefaultTableModel model;
    private JTable table;
    public ReturnEquipmentPanel() {
        setLayout(new BorderLayout(0,10)); setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(UITheme.titleLabel("Return Equipment (UC-05)"), BorderLayout.NORTH);
        String[] cols = {"Issuance ID","Borrower","Equipment","Qty Issued","Issue Date","Due Date"};
        model = new DefaultTableModel(cols, 0);
        table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildReturnForm(), BorderLayout.SOUTH);
        loadData();
    }
    private JPanel buildReturnForm() {
        JPanel card = UITheme.card("Process Return");
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT,10,5));
        form.setOpaque(false);
        JComboBox<String> condCombo = UITheme.styledCombo(new String[]{"GOOD","FAIR","DAMAGED","RETIRED"});
        JCheckBox damagedBox = new JCheckBox("Damaged?");
        damagedBox.setOpaque(false); damagedBox.setFont(UITheme.FONT_BODY);
        JTextField damageAmt = UITheme.styledField();
        damageAmt.setPreferredSize(new Dimension(90,32)); damageAmt.setText("0"); damageAmt.setEnabled(false);
        damagedBox.addActionListener(e -> damageAmt.setEnabled(damagedBox.isSelected()));
        JButton returnBtn = UITheme.primaryButton("Process Return");
        JButton refreshBtn = UITheme.ghostButton("Refresh");
        returnBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this,"Select a record.","Error",JOptionPane.ERROR_MESSAGE); return; }
            try {
                double amt = 0;
                try { amt = Double.parseDouble(damageAmt.getText().trim()); } catch (Exception ignored) {}
                svc.returnEquipment(model.getValueAt(row,0).toString(), condCombo.getSelectedItem().toString(), damagedBox.isSelected(), amt);
                JOptionPane.showMessageDialog(this,"Return processed! Check Fines tab for any charges.","Done",JOptionPane.INFORMATION_MESSAGE);
                loadData();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
        });
        refreshBtn.addActionListener(e -> loadData());
        form.add(UITheme.bodyLabel("Condition:")); form.add(condCombo);
        form.add(damagedBox); form.add(UITheme.bodyLabel("Damage Fine (PKR):")); form.add(damageAmt);
        form.add(returnBtn); form.add(refreshBtn);
        card.add(form, BorderLayout.CENTER);
        return card;
    }
    private void loadData() {
        model.setRowCount(0);
        try { for (String[] r : svc.getActiveIssuances()) model.addRow(new Object[]{r[0],r[1],r[2],r[3],r[4],r[5]}); }
        catch (Exception ex) { JOptionPane.showMessageDialog(this,ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE); }
    }
}
