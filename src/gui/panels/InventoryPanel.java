package gui.panels;

import gui.utils.UITheme;
import model.Equipment;
import service.AuthService;
import service.EquipmentService;
import database.DatabaseManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class InventoryPanel extends JPanel {
    private final EquipmentService svc = new EquipmentService();
    private JTable table;
    private DefaultTableModel model;

    // Form fields
    private final JTextField nameField     = UITheme.styledField();
    private final JTextField qtyField      = UITheme.styledField();
    private final JTextField fineField     = UITheme.styledField();
    private final JComboBox<String> catCombo = UITheme.styledCombo(
        new String[]{"Cricket","Football","Basketball","Badminton","Volleyball","Tennis","Hockey","Table Tennis"});
    private final JComboBox<String> condCombo = UITheme.styledCombo(
        new String[]{"NEW","GOOD","FAIR","DAMAGED","RETIRED"});
    private final JComboBox<String> statusCombo = UITheme.styledCombo(
        new String[]{"AVAILABLE","MAINTENANCE","RETIRED"});

    public InventoryPanel() {
        setLayout(new BorderLayout(0, 10));
        setBackground(UITheme.BG_PANEL);
        setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = UITheme.titleLabel("Inventory Management (UC-06)");
        title.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        split.setResizeWeight(0.6);
        split.setDividerSize(6);
        split.setTopComponent(buildTable());
        split.setBottomComponent(buildForm());
        add(split, BorderLayout.CENTER);
        loadData();
    }

    private JScrollPane buildTable() {
        String[] cols = {"ID","Name","Category","Total","Available","Condition","Status","Fine/Day"};
        model = new DefaultTableModel(cols, 0);
        table = UITheme.styledTable(new Object[0][0], cols);
        table.setModel(model);

        // Clicking a row populates the form
        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) return;
            nameField.setText(model.getValueAt(row, 1).toString());
            catCombo.setSelectedItem(model.getValueAt(row, 2).toString());
            qtyField.setText(model.getValueAt(row, 3).toString());
            condCombo.setSelectedItem(model.getValueAt(row, 4).toString());
            statusCombo.setSelectedItem(model.getValueAt(row, 6).toString());
            fineField.setText(model.getValueAt(row, 7).toString());
        });

        return new JScrollPane(table);
    }

    private JPanel buildForm() {
        JPanel card = UITheme.card("Add / Edit Equipment");
        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5, 8, 5, 8);
        gc.fill = GridBagConstraints.HORIZONTAL;

        qtyField.setText("1");
        fineField.setText("50.0");

        // Row 1
        gc.gridy = 0; gc.gridx = 0; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Name:"), gc);
        gc.gridx = 1; gc.weightx = 1;
        form.add(nameField, gc);
        gc.gridx = 2; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Category:"), gc);
        gc.gridx = 3; gc.weightx = 1;
        form.add(catCombo, gc);

        // Row 2
        gc.gridy = 1; gc.gridx = 0; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Quantity:"), gc);
        gc.gridx = 1; gc.weightx = 1;
        form.add(qtyField, gc);
        gc.gridx = 2; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Condition:"), gc);
        gc.gridx = 3; gc.weightx = 1;
        form.add(condCombo, gc);

        // Row 3
        gc.gridy = 2; gc.gridx = 0; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Status:"), gc);
        gc.gridx = 1; gc.weightx = 1;
        form.add(statusCombo, gc);
        gc.gridx = 2; gc.weightx = 0;
        form.add(UITheme.bodyLabel("Fine/Day (PKR):"), gc);
        gc.gridx = 3; gc.weightx = 1;
        form.add(fineField, gc);

        // Buttons
        gc.gridy = 3; gc.gridx = 0; gc.gridwidth = 4;
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        btns.setOpaque(false);
        JButton addBtn    = UITheme.primaryButton("➕ Add New");
        JButton updateBtn = UITheme.accentButton("✎ Update Selected");
        JButton clearBtn  = UITheme.ghostButton("Clear");
        JButton refreshBtn= UITheme.ghostButton("↺ Refresh");

        addBtn.addActionListener(e -> doAdd());
        updateBtn.addActionListener(e -> doUpdate());
        clearBtn.addActionListener(e -> clearForm());
        refreshBtn.addActionListener(e -> loadData());

        btns.add(addBtn); btns.add(updateBtn); btns.add(clearBtn); btns.add(refreshBtn);
        form.add(btns, gc);

        card.add(form, BorderLayout.CENTER);
        return card;
    }

    private void doAdd() {
        try {
            int qty = Integer.parseInt(qtyField.getText().trim());
            double fine = Double.parseDouble(fineField.getText().trim());
            svc.addEquipment(
                nameField.getText().trim(),
                catCombo.getSelectedItem().toString(),
                qty,
                condCombo.getSelectedItem().toString(),
                fine
            );
            JOptionPane.showMessageDialog(this, "Equipment added successfully!", "Done", JOptionPane.INFORMATION_MESSAGE);
            clearForm();
            loadData();
        } catch (NumberFormatException ex) {
            err("Quantity and Fine must be valid numbers.");
        } catch (Exception ex) {
            err(ex.getMessage());
        }
    }

    private void doUpdate() {
        int row = table.getSelectedRow();
        if (row < 0) { err("Select an equipment to update."); return; }
        try {
            String id = model.getValueAt(row, 0).toString();
            Equipment e = svc.getById(id);
            if (e == null) { err("Equipment not found."); return; }
            e.setName(nameField.getText().trim());
            e.setCategory(catCombo.getSelectedItem().toString());
            e.setQuantity(Integer.parseInt(qtyField.getText().trim()));
            e.setCondition(condCombo.getSelectedItem().toString());
            e.setStatus(statusCombo.getSelectedItem().toString());
            e.setFinePerDay(Double.parseDouble(fineField.getText().trim()));
            svc.updateEquipment(e);
            JOptionPane.showMessageDialog(this, "Equipment updated!", "Done", JOptionPane.INFORMATION_MESSAGE);
            loadData();
        } catch (Exception ex) {
            err(ex.getMessage());
        }
    }

    private void clearForm() {
        nameField.setText(""); qtyField.setText("1"); fineField.setText("50.0");
        table.clearSelection();
    }

    private void loadData() {
        model.setRowCount(0);
        try {
            for (Equipment e : svc.getAllEquipment()) {
                model.addRow(new Object[]{
                    e.getEquipmentId(), e.getName(), e.getCategory(),
                    e.getQuantity(), e.getAvailableQty(),
                    e.getCondition(), e.getStatus(), e.getFinePerDay()
                });
            }
        } catch (Exception ex) { err(ex.getMessage()); }
    }

    private void err(String m) {
        JOptionPane.showMessageDialog(this, m, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
