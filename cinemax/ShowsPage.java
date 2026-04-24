import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ShowsPage {

    public static JPanel build() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));

        JPanel hdr = new JPanel(new BorderLayout());
        hdr.setBackground(Theme.CARD);
        hdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        hdr.add(UI.lbl("All Shows", Theme.TEXT, 14, true), BorderLayout.WEST);

        // Only customers see "Book Tickets" — admins do not handle bookings.
        if (!AppState.isAdmin) {
            JButton bkBtn = UI.makeBtn("Book Tickets", Theme.GOLD, Color.BLACK);
            bkBtn.addActionListener(e -> MainApp.navigate("booking"));
            hdr.add(bkBtn, BorderLayout.EAST);
        }
        card.add(hdr, BorderLayout.NORTH);

        boolean withAction = !AppState.isAdmin;
        String[] cols = withAction
                ? new String[]{"Movie", "Date", "Time", "Hall", "Type", "Available", "Price", "Action"}
                : new String[]{"Movie", "Date", "Time", "Hall", "Type", "Available", "Price"};
        Object[][] data = new Object[AppState.shows.size()][cols.length];
        for (int i = 0; i < AppState.shows.size(); i++) {
            Show s = AppState.shows.get(i);
            Object[] row = new Object[cols.length];
            row[0] = s.movie;
            row[1] = s.date;
            row[2] = UI.fmtTime(s.time);
            row[3] = s.hall;
            row[4] = s.weekend ? "Weekend (+20%)" : "Weekday";
            row[5] = s.available() + "/100";
            row[6] = "Rs." + (s.weekend ? 180 : 150) + "+";
            if (withAction) row[7] = "Book";
            data[i] = row;
        }
        JTable table = UI.styledTable(cols, data);
        if (withAction) {
            table.getColumn("Action").setCellRenderer((t, val, sel, foc, row, col) -> {
                JButton b = UI.makeBtn("Book", Theme.GOLD, Color.BLACK);
                b.setFont(new Font("SansSerif", Font.BOLD, 11));
                return b;
            });
            table.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    int col = table.columnAtPoint(e.getPoint());
                    if (col >= 0 && table.getColumnName(col).equals("Action")) {
                        MainApp.navigate("booking");
                    }
                }
            });
        }
        card.add(UI.scroll(table), BorderLayout.CENTER);
        root.add(card, BorderLayout.CENTER);
        return root;
    }
}
