import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class RevenuePage {

    public static JPanel build() {
        JPanel root = new JPanel(new BorderLayout(0, 16));
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        var active = AppState.activeBookings();
        double total = AppState.totalRevenue();
        long tickets = active.stream().mapToLong(b -> b.seats.size()).sum();
        double avg = active.isEmpty() ? 0 : total / active.size();

        JPanel stats = new JPanel(new GridLayout(1, 3, 14, 0));
        stats.setBackground(Theme.BG);
        stats.add(UI.statCard("Total Revenue",   "Rs." + (int) total,    Theme.GOLD));
        stats.add(UI.statCard("Tickets Sold",    String.valueOf(tickets), Theme.RED));
        stats.add(UI.statCard("Avg per Booking", "Rs." + (int) avg,      Theme.GREEN));
        root.add(stats, BorderLayout.NORTH);

        JPanel charts = new JPanel(new GridLayout(1, 2, 16, 0));
        charts.setBackground(Theme.BG);

        Map<String, Double> movieRev = new LinkedHashMap<>();
        active.forEach(b -> movieRev.merge(b.movie, b.total, Double::sum));
        double maxRev = movieRev.values().stream().mapToDouble(Double::doubleValue).max().orElse(1);
        JPanel revCard = chartCard("Revenue by Movie");
        JPanel revBody = (JPanel) ((JScrollPane) revCard.getComponent(1)).getViewport().getView();
        if (movieRev.isEmpty()) {
            revBody.add(UI.lbl("No revenue data yet.", Theme.MUTED, 12, false));
        } else {
            movieRev.entrySet().stream()
                    .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                    .forEach(e -> revBody.add(barRow(e.getKey(),
                            "Rs." + (int) (double) e.getValue(),
                            e.getValue() / maxRev, Theme.GOLD)));
        }

        JPanel occCard = chartCard("Show Occupancy");
        JPanel occBody = (JPanel) ((JScrollPane) occCard.getComponent(1)).getViewport().getView();
        AppState.shows.forEach(s -> {
            long bk = s.seats.values().stream().filter(se -> se.booked).count();
            Color c = bk > 80 ? Theme.RED : bk > 50 ? Theme.GOLD : Theme.GREEN;
            occBody.add(barRow(s.movie, bk + "%", bk / 100.0, c));
        });

        charts.add(revCard);
        charts.add(occCard);
        root.add(charts, BorderLayout.CENTER);
        return root;
    }

    static JPanel chartCard(String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Theme.CARD);
        card.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        hdr.setBackground(Theme.CARD);
        hdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        hdr.add(UI.lbl(title, Theme.TEXT, 14, true));
        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBackground(Theme.CARD);
        body.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.add(hdr, BorderLayout.NORTH);
        card.add(UI.scroll(body), BorderLayout.CENTER);
        return card;
    }

    static JPanel barRow(String label, String val, double pct, Color color) {
        JPanel v = new JPanel();
        v.setLayout(new BoxLayout(v, BoxLayout.Y_AXIS));
        v.setBackground(Theme.CARD);
        v.setMaximumSize(new Dimension(9999, 46));
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Theme.CARD);
        top.add(UI.lbl(label, Theme.MUTED, 12, false), BorderLayout.WEST);
        top.add(UI.lbl(val, color, 12, true), BorderLayout.EAST);
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(Theme.BORDER);
        bar.setPreferredSize(new Dimension(0, 6));
        bar.setMaximumSize(new Dimension(9999, 6));
        JPanel fill = new JPanel();
        fill.setBackground(color);
        fill.setPreferredSize(new Dimension((int) (pct * 300), 6));
        bar.add(fill, BorderLayout.WEST);
        v.add(top);
        v.add(Box.createVerticalStrut(4));
        v.add(bar);
        v.add(Box.createVerticalStrut(10));
        return v;
    }
}
