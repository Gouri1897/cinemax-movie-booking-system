import javax.swing.*;
import java.awt.*;

public class TicketDialog {

    public static void show(Booking b) {
        JDialog dlg = new JDialog(MainApp.frame, "Booking Confirmed", true);
        dlg.setSize(420, 540);
        dlg.setLocationRelativeTo(MainApp.frame);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.CARD);
        root.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel hdr = new JPanel();
        hdr.setLayout(new BoxLayout(hdr, BoxLayout.Y_AXIS));
        hdr.setBackground(Theme.CARD);
        JLabel ok = UI.lbl("BOOKING CONFIRMED", Theme.GREEN, 16, true);
        ok.setAlignmentX(Component.CENTER_ALIGNMENT);
        JLabel idL = UI.lbl(b.id, Theme.GOLD, 22, true);
        idL.setAlignmentX(Component.CENTER_ALIGNMENT);
        hdr.add(ok); hdr.add(Box.createVerticalStrut(6)); hdr.add(idL);
        root.add(hdr, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.BG);
        body.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));
        addRow(body, "Movie",  b.movie);
        addRow(body, "Date",   b.date);
        addRow(body, "Time",   UI.fmtTime(b.time));
        addRow(body, "Hall",   b.hall);
        addRow(body, "Seats",  String.join(", ", b.seats));
        if (!b.food.isEmpty())   addRow(body, "Food",   b.food);
        if (!b.coupon.isEmpty()) addRow(body, "Coupon", b.coupon + " (-Rs." + (int) b.discount + ")");
        addRow(body, "TOTAL",   "Rs." + (int) b.total);
        root.add(body, BorderLayout.CENTER);

        JPanel ftr = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        ftr.setBackground(Theme.CARD);
        JButton close = UI.makeBtn("Close", Theme.GOLD, Color.BLACK);
        close.addActionListener(e -> dlg.dispose());
        ftr.add(close);
        root.add(ftr, BorderLayout.SOUTH);

        dlg.setContentPane(root);
        dlg.setVisible(true);
    }

    static void addRow(JPanel parent, String k, String v) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(Theme.BG);
        row.setMaximumSize(new Dimension(9999, 26));
        row.add(UI.lbl(k, Theme.MUTED, 12, false), BorderLayout.WEST);
        row.add(UI.lbl(v, k.equals("TOTAL") ? Theme.GOLD : Theme.TEXT, 12, true), BorderLayout.EAST);
        parent.add(row);
        parent.add(Box.createVerticalStrut(6));
    }
}
