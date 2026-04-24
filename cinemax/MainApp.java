import javax.swing.*;
import java.awt.*;
import java.util.LinkedHashMap;
import java.util.Map;

public class MainApp {

    public static JFrame frame;
    public static JPanel contentArea;
    public static CardLayout cardLayout;
    public static JLabel topTitleLabel;
    public static Map<String, JButton> navButtons = new LinkedHashMap<>();

    public static void launch() {
        navButtons.clear();
        frame = new JFrame("CineMax Theatre Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1180, 760);
        frame.setLocationRelativeTo(null);
        frame.getContentPane().setBackground(Theme.BG);
        frame.setLayout(new BorderLayout());

        frame.add(buildSidebar(), BorderLayout.WEST);
        frame.add(buildMainArea(), BorderLayout.CENTER);
        frame.setVisible(true);
        navigate("dashboard");
    }

    static JPanel buildSidebar() {
        JPanel sb = new JPanel();
        sb.setLayout(new BoxLayout(sb, BoxLayout.Y_AXIS));
        sb.setBackground(Theme.SURFACE);
        sb.setPreferredSize(new Dimension(220, 0));
        sb.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER));

        JPanel logoBox = new JPanel();
        logoBox.setLayout(new BoxLayout(logoBox, BoxLayout.Y_AXIS));
        logoBox.setBackground(Theme.SURFACE);
        logoBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(20, 20, 16, 20)));
        JLabel logoLbl = new JLabel("CINEMAX");
        logoLbl.setForeground(Theme.GOLD);
        logoLbl.setFont(new Font("Monospaced", Font.BOLD, 26));
        JLabel logoSub = UI.lbl("THEATRE SYSTEM", Theme.MUTED, 10, false);
        logoBox.add(logoLbl); logoBox.add(Box.createVerticalStrut(3)); logoBox.add(logoSub);
        sb.add(logoBox);

        JPanel nav = new JPanel();
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBackground(Theme.SURFACE);
        nav.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        nav.add(navSection("MAIN"));
        nav.add(navBtn("Dashboard", "dashboard"));
        nav.add(navBtn("Shows",     "shows"));

        if (AppState.isAdmin) {
            // Admin does NOT see booking-related pages.
            nav.add(navSection("ADMIN"));
            nav.add(navBtn("Customers",    "customers"));
            nav.add(navBtn("Revenue",      "revenue"));
            nav.add(navBtn("Manage Shows", "manage"));
        } else {
            // Customer-only booking actions.
            nav.add(navBtn("Book Tickets", "booking"));
            nav.add(navBtn("My Bookings",  "mybookings"));
        }

        nav.add(Box.createVerticalGlue());
        sb.add(nav);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(Theme.SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));
        JPanel userBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        userBox.setBackground(Theme.CARD);
        userBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));
        JLabel av = new JLabel(AppState.isAdmin ? "A"
                : (AppState.currentUser != null ? AppState.currentUser.name.substring(0, 1) : "?"));
        av.setPreferredSize(new Dimension(32, 32));
        av.setHorizontalAlignment(SwingConstants.CENTER);
        av.setOpaque(true);
        av.setBackground(Theme.GOLD);
        av.setForeground(Color.BLACK);
        av.setFont(new Font("SansSerif", Font.BOLD, 14));
        JPanel ui = new JPanel();
        ui.setLayout(new BoxLayout(ui, BoxLayout.Y_AXIS));
        ui.setBackground(Theme.CARD);
        JLabel un = UI.lbl(AppState.isAdmin ? "Administrator"
                : (AppState.currentUser != null ? AppState.currentUser.name : "Guest"), Theme.TEXT, 13, true);
        JLabel ur = UI.lbl(AppState.isAdmin ? "Admin"
                : (AppState.currentUser != null ? AppState.currentUser.id : ""), Theme.MUTED, 11, false);
        ui.add(un); ui.add(ur);
        JButton logoutBtn = new JButton("Logout");
        logoutBtn.setBackground(Theme.CARD);
        logoutBtn.setForeground(Theme.MUTED);
        logoutBtn.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        logoutBtn.setFocusPainted(false);
        logoutBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        logoutBtn.addActionListener(e -> {
            AppState.currentUser = null;
            AppState.isAdmin = false;
            AppState.resetBookingState();
            frame.dispose();
            LoginScreen.show();
        });
        userBox.add(av); userBox.add(ui); userBox.add(logoutBtn);
        footer.add(userBox);
        sb.add(footer);

        return sb;
    }

    static JLabel navSection(String t) {
        JLabel l = UI.lbl(t, Theme.MUTED, 10, true);
        l.setBorder(BorderFactory.createEmptyBorder(10, 20, 4, 20));
        l.setMaximumSize(new Dimension(9999, 30));
        return l;
    }

    static JButton navBtn(String text, String page) {
        JButton b = new JButton(text);
        b.setBackground(Theme.SURFACE);
        b.setForeground(Theme.MUTED);
        b.setFont(new Font("SansSerif", Font.PLAIN, 13));
        b.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 3, 0, 0, Theme.SURFACE),
                BorderFactory.createEmptyBorder(10, 17, 10, 17)));
        b.setFocusPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setHorizontalAlignment(SwingConstants.LEFT);
        b.setMaximumSize(new Dimension(9999, 42));
        b.setOpaque(true);
        b.addActionListener(e -> navigate(page));
        navButtons.put(page, b);
        return b;
    }

    static JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BG);

        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(Theme.SURFACE);
        topbar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(0, 24, 0, 24)));
        topbar.setPreferredSize(new Dimension(0, 56));
        topTitleLabel = UI.lbl("Dashboard", Theme.TEXT, 18, true);
        JLabel badge = UI.lbl(AppState.isAdmin ? "Admin Mode"
                : (AppState.currentUser != null ? AppState.currentUser.name : ""), Theme.GOLD, 12, true);
        badge.setOpaque(true);
        badge.setBackground(new Color(245, 197, 24, 30));
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(245, 197, 24, 80)),
                BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        topbar.add(topTitleLabel, BorderLayout.WEST);
        topbar.add(badge, BorderLayout.EAST);
        main.add(topbar, BorderLayout.NORTH);

        cardLayout = new CardLayout();
        contentArea = new JPanel(cardLayout);
        contentArea.setBackground(Theme.BG);
        main.add(contentArea, BorderLayout.CENTER);
        return main;
    }

    public static void navigate(String page) {
        // Guard: customers cannot land on admin pages, admins cannot land on booking pages.
        if (AppState.isAdmin && (page.equals("booking") || page.equals("mybookings"))) {
            page = "dashboard";
        }
        if (!AppState.isAdmin && (page.equals("customers") || page.equals("revenue") || page.equals("manage"))) {
            page = "dashboard";
        }

        String title = switch (page) {
            case "dashboard"  -> "Dashboard";
            case "shows"      -> "All Shows";
            case "booking"    -> "Book Tickets";
            case "mybookings" -> "My Bookings";
            case "customers"  -> "Customers";
            case "revenue"    -> "Revenue";
            case "manage"     -> "Manage Shows";
            default           -> page;
        };
        if (topTitleLabel != null) topTitleLabel.setText(title);

        final String activeKey = page;
        navButtons.forEach((k, b) -> {
            boolean active = k.equals(activeKey);
            b.setForeground(active ? Theme.GOLD : Theme.MUTED);
            b.setBackground(active ? new Color(245, 197, 24, 15) : Theme.SURFACE);
            b.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 3, 0, 0, active ? Theme.GOLD : Theme.SURFACE),
                    BorderFactory.createEmptyBorder(10, 17, 10, 17)));
        });

        String key = page + "_" + System.currentTimeMillis();
        JPanel pagePanel = switch (page) {
            case "dashboard"  -> DashboardPage.build();
            case "shows"      -> ShowsPage.build();
            case "booking"    -> BookingPage.build();
            case "mybookings" -> MyBookingsPage.build();
            case "customers"  -> CustomersPage.build();
            case "revenue"    -> RevenuePage.build();
            case "manage"     -> ManageShowsPage.build();
            default           -> new JPanel();
        };
        pagePanel.setBackground(Theme.BG);
        contentArea.add(pagePanel, key);
        cardLayout.show(contentArea, key);
    }
}
