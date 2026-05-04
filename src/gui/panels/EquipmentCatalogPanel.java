package gui.panels;
import gui.utils.UITheme;
import model.Equipment;
import service.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class EquipmentCatalogPanel extends JPanel {
    private final EquipmentService equipSvc = new EquipmentService();
    private final RequestService   reqSvc   = new RequestService();
    private DefaultTableModel model;
    private JTable table;
    private final JTextField searchField = UITheme.styledField();
    private final JComboBox<String> catCombo = UITheme.styledCombo(
        new String[]{"All","Cricket","Football","Basketball","Badminton","Volleyball","Tennis","Hockey","Table Tennis"});

    public EquipmentCatalogPanel() {
        setLayout(new BorderLayout(0,10));
        setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20,25,20,25));
        add(buildSearchBar(), BorderLayout.NORTH);
        String[] cols = {"ID","Name","Category","Total Qty","Available","Condition","Status","Fine/Day (PKR)"};
        model = new DefaultTableModel(cols, 0);
        table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(buildRequestForm(), BorderLayout.SOUTH);
        loadData("","");
    }

    private JPanel buildSearchBar() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT,10,0));
        p.setOpaque(false);
        searchField.setPreferredSize(new Dimension(200,34));
        JButton searchBtn = UITheme.ghostButton("Search");
        searchBtn.addActionListener(e -> doSearch());
        searchField.addActionListener(e -> doSearch());
        JButton refresh = UITheme.ghostButton("Refresh");
        refresh.addActionListener(e -> loadData("",""));
        p.add(UITheme.bodyLabel("Search:")); p.add(searchField);
        p.add(UITheme.bodyLabel("Category:")); p.add(catCombo);
        p.add(searchBtn); p.add(refresh);
        return p;
    }

    private JPanel buildRequestForm() {
        JPanel card = UITheme.card("Submit Borrow Request (UC-02) – Select equipment above, then fill in details");
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT,12,5));
        form.setOpaque(false);
        JTextField qtyField     = UITheme.styledField(); qtyField.setPreferredSize(new Dimension(60,32)); qtyField.setText("1");
        JTextField fromField    = UITheme.styledField(); fromField.setPreferredSize(new Dimension(110,32)); fromField.setText(LocalDate.now().toString());
        JTextField tillField    = UITheme.styledField(); tillField.setPreferredSize(new Dimension(110,32)); tillField.setText(LocalDate.now().plusDays(7).toString());
        JTextField purposeField = UITheme.styledField(); purposeField.setPreferredSize(new Dimension(180,32));
        JButton reqBtn = UITheme.primaryButton("Submit Request");
        reqBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) { err("Select an equipment from the table."); return; }
            String eqId = model.getValueAt(row,0).toString();
            String eqName = model.getValueAt(row,1).toString();
            try {
                int qty = Integer.parseInt(qtyField.getText().trim());
                LocalDate from = LocalDate.parse(fromField.getText().trim());
                LocalDate till = LocalDate.parse(tillField.getText().trim());
                reqSvc.submitRequest(eqId, qty, from, till, purposeField.getText().trim());
                JOptionPane.showMessageDialog(this,"Request submitted for " + eqName + "!\nStatus: PENDING","Success",JOptionPane.INFORMATION_MESSAGE);
                loadData("","");
            } catch (Exception ex) { err(ex.getMessage()); }
        });
        form.add(UITheme.bodyLabel("Qty:")); form.add(qtyField);
        form.add(UITheme.bodyLabel("From (YYYY-MM-DD):")); form.add(fromField);
        form.add(UITheme.bodyLabel("Till:")); form.add(tillField);
        form.add(UITheme.bodyLabel("Purpose:")); form.add(purposeField);
        form.add(reqBtn);
        card.add(form, BorderLayout.CENTER);
        return card;
    }

    private void doSearch() {
        String kw  = searchField.getText().trim();
        String cat = "All".equals(catCombo.getSelectedItem().toString()) ? "" : catCombo.getSelectedItem().toString();
        loadData(kw, cat);
    }

    private void loadData(String kw, String cat) {
        model.setRowCount(0);
        try {
            List<Equipment> list = kw.isEmpty() && cat.isEmpty() ? equipSvc.getAllEquipment() : equipSvc.search(kw, cat);
            for (Equipment e : list)
                model.addRow(new Object[]{e.getEquipmentId(),e.getName(),e.getCategory(),e.getQuantity(),e.getAvailableQty(),e.getCondition(),e.getStatus(),e.getFinePerDay()});
        } catch (Exception ex) { err(ex.getMessage()); }
    }

    private void err(String m) { JOptionPane.showMessageDialog(this,m,"Error",JOptionPane.ERROR_MESSAGE); }
}
