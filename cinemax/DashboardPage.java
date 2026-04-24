import javax.swing.*;
import java.awt.*;
import java.util.List;

public class DashboardPage {

    public static JPanel build() {
        JPanel root = new JPanel(new BorderLayout(0, 16));
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        if (AppState.isAdmin) {
            // Admin sees revenue + shows + customers. NO bookings stats.
            JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
            stats.setBackground(Theme.BG);
            stats.add(UI.statCard("Total Revenue", "Rs." + (int) AppState.totalRevenue(), Theme.GOLD));
            stats.add(UI.statCard("Shows",         String.valueOf(AppState.shows.size()),    Theme.GREEN));
            stats.add(UI.statCard("Customers",     String.valueOf(AppState.customers.size()), Theme.BLUE));
            root.add(stats, BorderLayout.NORTH);

            // Only the upcoming-shows panel for admin (no recent bookings).
            root.add(buildShowsListCard(), BorderLayout.CENTER);
        } else {
            // Customer view: NO revenue. Show what's relevant to a customer.
            long myBookings = AppState.bookings.stream()
                    .filter(b -> !b.cancelled && AppState.currentUser != null
                            && b.custId.equals(AppState.currentUser.id))
                    .count();
            JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
            stats.setBackground(Theme.BG);
            stats.add(UI.statCard("My Bookings",      String.valueOf(myBookings),                Theme.GOLD));
            stats.add(UI.statCard("Shows Available",  String.valueOf(AppState.shows.size()),     Theme.GREEN));
            stats.add(UI.statCard("Movies",           String.valueOf(distinctMovies()),          Theme.BLUE));
            root.add(stats, BorderLayout.NORTH);

            JPanel row = new JPanel(new GridLayout(1, 2, 16, 0));
            row.setBackground(Theme.BG);
            row.add(buildShowsListCard());
            row.add(buildMyRecentBookingsCard());
            root.add(row, BorderLayout.CENTER);
        }
        return root;
    }

    private static long distinctMovies() {
        return AppState.shows.stream().map(s -> s.movie).distinct().count();
    }

    private static JPanel buildShowsListCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hdr.setBackground(Theme.CARD);
        hdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        hdr.add(UI.lbl("Upcoming Shows", Theme.TEXT, 14, true));
        card.add(hdr, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.CARD);
        body.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        for (Show s : AppState.shows) {
            JPanel row = new JPanel(new BorderLayout());
            row.setBackground(new Color(0x0a, 0x0a, 0x0f));
            row.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(Theme.BORDER),
                    BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            JPanel left = new JPanel();
            left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
            left.setBackground(row.getBackground());
            left.add(UI.lbl(s.movie, Theme.TEXT, 13, true));
            left.add(UI.lbl(s.date + "  " + UI.fmtTime(s.time) + "  " + s.hall, Theme.MUTED, 11, false));
            JLabel tag = UI.lbl(s.weekend ? "Weekend" : "Weekday",
                    s.weekend ? Theme.GOLD : Theme.GREEN, 11, true);
            tag.setOpaque(true);
            tag.setBackground(new Color(s.weekend ? 0xf5c518 : 0x2ec4b6).darker().darker());
            tag.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
            row.add(left, BorderLayout.CENTER);
            row.add(tag, BorderLayout.EAST);
            body.add(row);
            body.add(Box.createVerticalStrut(8));
        }
        card.add(UI.scroll(body), BorderLayout.CENTER);
        return card;
    }

    private static JPanel buildMyRecentBookingsCard() {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hdr.setBackground(Theme.CARD);
        hdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        hdr.add(UI.lbl("My Recent Bookings", Theme.TEXT, 14, true));
        card.add(hdr, BorderLayout.NORTH);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.CARD);
        body.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        List<Booking> list = AppState.bookings.stream()
                .filter(b -> AppState.currentUser != null && b.custId.equals(AppState.currentUser.id))
                .toList();

        if (list.isEmpty()) {
            body.add(UI.lbl("No bookings yet.", Theme.MUTED, 13, false));
        } else {
            for (int i = list.size() - 1; i >= Math.max(0, list.size() - 6); i--) {
                Booking b = list.get(i);
                JPanel row = new JPanel(new BorderLayout());
                row.setBackground(Theme.BG);
                row.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Theme.BORDER),
                        BorderFactory.createEmptyBorder(9, 12, 9, 12)));
                JPanel left2 = new JPanel();
                left2.setLayout(new BoxLayout(left2, BoxLayout.Y_AXIS));
                left2.setBackground(Theme.BG);
                String title = b.movie + (b.cancelled ? "  (CANCELLED)" : "");
                left2.add(UI.lbl(title, b.cancelled ? Theme.MUTED : Theme.TEXT, 13, true));
                left2.add(UI.lbl(b.id + "  " + String.join(", ",
                        b.seats.subList(0, Math.min(4, b.seats.size()))), Theme.MUTED, 11, false));
                JLabel tot = UI.lbl("Rs." + (int) b.total,
                        b.cancelled ? Theme.MUTED : Theme.GREEN, 12, true);
                tot.setOpaque(true);
                tot.setBorder(BorderFactory.createEmptyBorder(2, 8, 2, 8));
                row.add(left2, BorderLayout.CENTER);
                row.add(tot, BorderLayout.EAST);
                body.add(row);
                body.add(Box.createVerticalStrut(8));
            }
        }
        card.add(UI.scroll(body), BorderLayout.CENTER);
        return card;
    }
}
