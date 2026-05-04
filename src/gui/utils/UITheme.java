package gui.utils;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class UITheme {
    // Color palette — FAST University green inspired
    public static final Color PRIMARY       = new Color(0, 102, 51);   // Deep green
    public static final Color PRIMARY_LIGHT = new Color(0, 153, 76);
    public static final Color ACCENT        = new Color(255, 180, 0);  // Gold
    public static final Color BG_DARK       = new Color(20, 30, 25);
    public static final Color BG_PANEL      = new Color(240, 245, 242);
    public static final Color BG_WHITE      = Color.WHITE;
    public static final Color TEXT_DARK     = new Color(20, 30, 25);
    public static final Color TEXT_MUTED    = new Color(100, 120, 110);
    public static final Color SUCCESS       = new Color(34, 139, 34);
    public static final Color DANGER        = new Color(180, 30, 30);
    public static final Color WARNING       = new Color(200, 130, 0);
    public static final Color TABLE_ROW_ALT = new Color(240, 248, 244);
    public static final Color BORDER        = new Color(180, 210, 195);

    // Fonts
    public static final Font FONT_TITLE  = new Font("Segoe UI", Font.BOLD,  22);
    public static final Font FONT_HEADER = new Font("Segoe UI", Font.BOLD,  15);
    public static final Font FONT_BODY   = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SMALL  = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_BOLD   = new Font("Segoe UI", Font.BOLD,  13);
    public static final Font FONT_MONO   = new Font("Consolas",  Font.PLAIN, 12);

    // ── Component factories ────────────────────────────────────────────────────
    public static JButton primaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFont(FONT_BOLD);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        return b;
    }

    public static JButton dangerButton(String text) {
        JButton b = primaryButton(text);
        b.setBackground(DANGER);
        return b;
    }

    public static JButton accentButton(String text) {
        JButton b = primaryButton(text);
        b.setBackground(ACCENT);
        b.setForeground(TEXT_DARK);
        return b;
    }

    public static JButton ghostButton(String text) {
        JButton b = new JButton(text);
        b.setFont(FONT_BODY);
        b.setForeground(PRIMARY);
        b.setBackground(Color.WHITE);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY, 1, true),
            BorderFactory.createEmptyBorder(6, 16, 6, 16)));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    public static JTextField styledField() {
        JTextField f = new JTextField();
        f.setFont(FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        return f;
    }

    public static JPasswordField styledPasswordField() {
        JPasswordField f = new JPasswordField();
        f.setFont(FONT_BODY);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)));
        return f;
    }

    public static JComboBox<String> styledCombo(String[] items) {
        JComboBox<String> c = new JComboBox<>(items);
        c.setFont(FONT_BODY);
        c.setBackground(Color.WHITE);
        return c;
    }

    public static JLabel titleLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_TITLE);
        l.setForeground(PRIMARY);
        return l;
    }

    public static JLabel headerLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_HEADER);
        l.setForeground(TEXT_DARK);
        return l;
    }

    public static JLabel bodyLabel(String text) {
        JLabel l = new JLabel(text);
        l.setFont(FONT_BODY);
        l.setForeground(TEXT_DARK);
        return l;
    }

    public static JPanel card(String title) {
        JPanel p = new JPanel(new BorderLayout(0, 10));
        p.setBackground(BG_WHITE);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        if (title != null && !title.isEmpty()) {
            JLabel lbl = headerLabel(title);
            lbl.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
            lbl.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, PRIMARY_LIGHT),
                BorderFactory.createEmptyBorder(0, 0, 8, 0)));
            p.add(lbl, BorderLayout.NORTH);
        }
        return p;
    }

    public static JPanel statCard(String label, String value, Color color) {
        JPanel p = new JPanel(new BorderLayout(0, 5));
        p.setBackground(color);
        p.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
        JLabel lbl = new JLabel(label);
        lbl.setFont(FONT_SMALL);
        lbl.setForeground(new Color(255,255,255,200));
        JLabel val = new JLabel(value);
        val.setFont(new Font("Segoe UI", Font.BOLD, 32));
        val.setForeground(Color.WHITE);
        p.add(lbl, BorderLayout.NORTH);
        p.add(val, BorderLayout.CENTER);
        return p;
    }

    public static JTable styledTable(Object[][] data, String[] cols) {
        JTable t = new JTable(data, cols) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
            @Override public Component prepareRenderer(
                    javax.swing.table.TableCellRenderer r, int row, int col) {
                Component c = super.prepareRenderer(r, row, col);
                c.setBackground(row % 2 == 0 ? BG_WHITE : TABLE_ROW_ALT);
                if (isRowSelected(row)) c.setBackground(new Color(200, 230, 210));
                return c;
            }
        };
        t.setFont(FONT_BODY);
        t.setRowHeight(30);
        t.getTableHeader().setFont(FONT_BOLD);
        t.getTableHeader().setBackground(PRIMARY);
        t.getTableHeader().setForeground(Color.WHITE);
        t.setGridColor(BORDER);
        t.setSelectionBackground(new Color(200, 230, 210));
        t.setSelectionForeground(TEXT_DARK);
        t.setShowVerticalLines(false);
        return t;
    }

    public static void applyGlobalLook() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        UIManager.put("OptionPane.messageFont", FONT_BODY);
        UIManager.put("OptionPane.buttonFont",  FONT_BOLD);
    }

    // Status badge color
    public static Color statusColor(String status) {
        return switch (status.toUpperCase()) {
            case "APPROVED", "PAID", "AVAILABLE"  -> SUCCESS;
            case "REJECTED", "OVERDUE", "DAMAGED" -> DANGER;
            case "PENDING"                         -> WARNING;
            case "ISSUED", "BORROWED"              -> PRIMARY;
            default                                -> TEXT_MUTED;
        };
    }
}
