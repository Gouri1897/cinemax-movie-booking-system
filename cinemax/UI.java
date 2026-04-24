import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UI {

    public static JButton makeBtn(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(fg);
        b.setFont(new Font("SansSerif", Font.BOLD, 13));
        b.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
        return b;
    }

    public static JLabel lbl(String t, Color c, int size, boolean bold) {
        JLabel l = new JLabel(t);
        l.setForeground(c);
        l.setFont(new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size));
        return l;
    }

    public static JTextField input(String prompt) {
        JTextField tf = new JTextField(18);
        tf.setBackground(Theme.BG); tf.setForeground(Theme.TEXT);
        tf.setCaretColor(Theme.TEXT);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return tf;
    }

    public static JPasswordField pwInput() {
        JPasswordField pf = new JPasswordField(18);
        pf.setBackground(Theme.BG); pf.setForeground(Theme.TEXT);
        pf.setCaretColor(Theme.TEXT);
        pf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        pf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        return pf;
    }

    public static JScrollPane scroll(Component c) {
        JScrollPane sp = new JScrollPane(c);
        sp.setBorder(null);
        sp.getViewport().setBackground(Theme.BG);
        sp.setBackground(Theme.BG);
        sp.getVerticalScrollBar().setBackground(Theme.SURFACE);
        return sp;
    }

    public static String fmtTime(String t) {
        try {
            String[] p = t.split(":");
            int h = Integer.parseInt(p[0]), m = Integer.parseInt(p[1]);
            return (h % 12 == 0 ? 12 : h % 12) + ":" + String.format("%02d", m) + (h < 12 ? " AM" : " PM");
        } catch (Exception e) { return t; }
    }

    public static JButton qtyBtn(String t) {
        JButton b = new JButton(t);
        b.setPreferredSize(new Dimension(26, 26));
        b.setBackground(Theme.CARD); b.setForeground(Theme.TEXT);
        b.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setOpaque(true);
        return b;
    }

    public static JTable styledTable(String[] cols, Object[][] data) {
        JTable t = new JTable(new DefaultTableModel(data, cols) {
            public boolean isCellEditable(int r, int c) { return false; }
        });
        t.setBackground(Theme.CARD); t.setForeground(Theme.TEXT);
        t.setFont(new Font("SansSerif", Font.PLAIN, 13));
        t.setRowHeight(36); t.setGridColor(Theme.BORDER); t.setShowGrid(true);
        t.setSelectionBackground(new Color(245, 197, 24, 30));
        t.setSelectionForeground(Theme.TEXT);
        t.getTableHeader().setBackground(Theme.SURFACE);
        t.getTableHeader().setForeground(Theme.MUTED);
        t.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 11));
        t.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));
        t.setFillsViewportHeight(true);
        return t;
    }

    public static JPanel statCard(String label, String value, Color accent) {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Theme.CARD);
        p.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(16, 18, 16, 18)));
        JLabel lbl1 = lbl(label.toUpperCase(), Theme.MUTED, 10, true);
        JLabel val  = lbl(value, accent, 30, true);
        lbl1.setAlignmentX(0); val.setAlignmentX(0);
        p.add(lbl1); p.add(Box.createVerticalStrut(8)); p.add(val);
        return p;
    }
}
