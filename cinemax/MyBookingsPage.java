import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MyBookingsPage {

    public static JPanel build() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hdr.setBackground(Theme.CARD);
        hdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        hdr.add(UI.lbl("My Bookings", Theme.TEXT, 14, true));
        card.add(hdr, BorderLayout.NORTH);

        List<Booking> list = AppState.bookings.stream()
                .filter(b -> AppState.currentUser != null && b.custId.equals(AppState.currentUser.id))
                .toList();

        if (list.isEmpty()) {
            JPanel empty = new JPanel();
            empty.setBackground(Theme.CARD);
            empty.add(UI.lbl("No bookings yet.", Theme.MUTED, 13, false));
            card.add(empty, BorderLayout.CENTER);
        } else {
            String[] cols = {"ID", "Movie", "Date", "Hall", "Seats", "Coupon", "Total", "Status", "Action"};
            Object[][] data = list.stream().map(b -> new Object[]{
                    b.id, b.movie,
                    b.date + " " + UI.fmtTime(b.time),
                    b.hall,
                    String.join(", ", b.seats.subList(0, Math.min(4, b.seats.size())))
                            + (b.seats.size() > 4 ? "..." : ""),
                    b.coupon.isEmpty() ? "-" : b.coupon,
                    "Rs." + (int) b.total,
                    b.cancelled ? "Cancelled" : "Active",
                    b.cancelled ? "-" : "Cancel"
            }).toArray(Object[][]::new);

            JTable table = UI.styledTable(cols, data);
            table.getColumn("Action").setCellRenderer((t, val, sel, foc, row, col) -> {
                String txt = String.valueOf(val);
                if ("-".equals(txt)) {
                    return UI.lbl(" ", Theme.MUTED, 12, false);
                }
                JButton b = UI.makeBtn("Cancel", new Color(230, 57, 70, 60), Theme.RED);
                b.setFont(new Font("SansSerif", Font.BOLD, 11));
                return b;
            });
            table.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    int col = table.columnAtPoint(e.getPoint());
                    int row = table.rowAtPoint(e.getPoint());
                    if (col < 0 || row < 0) return;
                    if (!table.getColumnName(col).equals("Action")) return;
                    String action = String.valueOf(((DefaultTableModel) table.getModel()).getValueAt(row, col));
                    if (!"Cancel".equals(action)) return;

                    String bookingId = String.valueOf(table.getValueAt(row, 0));
                    int confirm = JOptionPane.showConfirmDialog(MainApp.frame,
                            "Cancel booking " + bookingId + "?", "Confirm Cancellation",
                            JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        if (AppState.cancelBooking(bookingId)) {
                            JOptionPane.showMessageDialog(MainApp.frame,
                                    "Booking " + bookingId + " has been cancelled. Seats released.");
                        } else {
                            JOptionPane.showMessageDialog(MainApp.frame,
                                    "Could not cancel this booking.");
                        }
                        MainApp.navigate("mybookings");
                    }
                }
            });
            card.add(UI.scroll(table), BorderLayout.CENTER);
        }
        root.add(card, BorderLayout.CENTER);
        return root;
    }
}
