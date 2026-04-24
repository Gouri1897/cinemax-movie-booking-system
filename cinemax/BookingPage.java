import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class BookingPage {

    static JLabel sumTickets, sumFood, sumDiscount, sumTotal, couponMsg;
    static JPanel selectedSeatsPanel;
    static JComboBox<String> showCombo;

    public static JPanel build() {
        AppState.resetBookingState();
        JPanel root = new JPanel(new GridLayout(1, 2, 16, 0));
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel left = new JPanel();
        left.setLayout(new BoxLayout(left, BoxLayout.Y_AXIS));
        left.setBackground(Theme.BG);

        JPanel showCard = new JPanel();
        showCard.setLayout(new BoxLayout(showCard, BoxLayout.Y_AXIS));
        showCard.setBackground(Theme.CARD);
        showCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));
        showCard.add(UI.lbl("CHOOSE A SHOW", Theme.MUTED, 10, true));
        showCard.add(Box.createVerticalStrut(8));
        showCombo = new JComboBox<>();
        showCombo.setBackground(Theme.BG);
        showCombo.setForeground(Theme.TEXT);
        showCombo.setFont(new Font("SansSerif", Font.PLAIN, 13));
        showCombo.addItem("-- Select a show --");
        for (Show s : AppState.shows) {
            showCombo.addItem(s.movie + " | " + s.date + " " + UI.fmtTime(s.time) + " | " + s.hall);
        }
        showCard.add(showCombo);
        showCard.setMaximumSize(new Dimension(9999, 80));
        left.add(showCard);
        left.add(Box.createVerticalStrut(12));

        JPanel seatCard = new JPanel(new BorderLayout());
        seatCard.setBackground(Theme.CARD);
        seatCard.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel smHdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        smHdr.setBackground(Theme.CARD);
        smHdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        smHdr.add(UI.lbl("Select Seats", Theme.TEXT, 14, true));
        seatCard.add(smHdr, BorderLayout.NORTH);

        JPanel seatBody = new JPanel();
        seatBody.setLayout(new BoxLayout(seatBody, BoxLayout.Y_AXIS));
        seatBody.setBackground(Theme.CARD);
        seatBody.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        JLabel screenLbl = new JLabel("<   S C R E E N   >");
        screenLbl.setForeground(Theme.MUTED);
        screenLbl.setFont(new Font("SansSerif", Font.PLAIN, 11));
        screenLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
        screenLbl.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Theme.GOLD));
        screenLbl.setHorizontalAlignment(SwingConstants.CENTER);
        screenLbl.setMaximumSize(new Dimension(9999, 26));
        seatBody.add(screenLbl);
        seatBody.add(Box.createVerticalStrut(12));

        JPanel gridHolder = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        gridHolder.setBackground(Theme.CARD);
        gridHolder.setName("gridHolder");
        seatBody.add(gridHolder);
        seatBody.add(Box.createVerticalStrut(12));

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 16, 0));
        legend.setBackground(Theme.CARD);
        legend.add(legendDot("Platinum Rs.500", Theme.PLAT));
        legend.add(legendDot("Gold Rs.300", Theme.GOLD));
        legend.add(legendDot("Silver Rs.150", Theme.MUTED));
        legend.add(legendDot("Booked", Theme.RED));
        legend.add(legendDot("Selected", Theme.GREEN));
        seatBody.add(legend);

        seatCard.add(seatBody, BorderLayout.CENTER);
        left.add(seatCard);

        JPanel right = new JPanel();
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBackground(Theme.BG);

        JPanel seatsCard = new JPanel(new BorderLayout());
        seatsCard.setBackground(Theme.CARD);
        seatsCard.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        seatsCard.setMaximumSize(new Dimension(9999, 160));
        JPanel sh = new JPanel(new FlowLayout(FlowLayout.LEFT));
        sh.setBackground(Theme.CARD);
        sh.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        sh.add(UI.lbl("Selected Seats", Theme.TEXT, 14, true));
        seatsCard.add(sh, BorderLayout.NORTH);
        selectedSeatsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 6));
        selectedSeatsPanel.setBackground(Theme.CARD);
        selectedSeatsPanel.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        selectedSeatsPanel.add(UI.lbl("Click seats on the map to select them", Theme.MUTED, 12, false));
        seatsCard.add(selectedSeatsPanel, BorderLayout.CENTER);
        right.add(seatsCard);
        right.add(Box.createVerticalStrut(10));

        JPanel foodCard = new JPanel(new BorderLayout());
        foodCard.setBackground(Theme.CARD);
        foodCard.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        foodCard.setMaximumSize(new Dimension(9999, 170));
        JPanel fh = new JPanel(new FlowLayout(FlowLayout.LEFT));
        fh.setBackground(Theme.CARD);
        fh.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        fh.add(UI.lbl("Food Pre-Order", Theme.TEXT, 14, true));
        foodCard.add(fh, BorderLayout.NORTH);
        JPanel fb = new JPanel();
        fb.setLayout(new BoxLayout(fb, BoxLayout.Y_AXIS));
        fb.setBackground(Theme.CARD);
        fb.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        fb.add(foodRow("Popcorn (Large)", "Rs.200", "popcorn"));
        fb.add(Box.createVerticalStrut(6));
        fb.add(foodRow("Combo Meal", "Rs.350", "combo"));
        fb.add(Box.createVerticalStrut(6));
        fb.add(foodRow("Cold Drink", "Rs.100", "drink"));
        foodCard.add(fb, BorderLayout.CENTER);
        right.add(foodCard);
        right.add(Box.createVerticalStrut(10));

        JPanel couponCard = new JPanel(new BorderLayout());
        couponCard.setBackground(Theme.CARD);
        couponCard.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        couponCard.setMaximumSize(new Dimension(9999, 110));
        JPanel ch = new JPanel(new FlowLayout(FlowLayout.LEFT));
        ch.setBackground(Theme.CARD);
        ch.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(10, 16, 10, 16)));
        ch.add(UI.lbl("Coupon Code", Theme.TEXT, 14, true));
        couponCard.add(ch, BorderLayout.NORTH);
        JPanel cb = new JPanel();
        cb.setLayout(new BoxLayout(cb, BoxLayout.Y_AXIS));
        cb.setBackground(Theme.CARD);
        cb.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JTextField couponField = UI.input("FIRST50 / DISCOUNT100 / SAVE200");
        couponField.setMaximumSize(new Dimension(9999, 36));
        couponMsg = UI.lbl(" ", Theme.MUTED, 12, false);
        JButton applyBtn = UI.makeBtn("Apply", Theme.SURFACE, Theme.MUTED);
        applyBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(6, 14, 6, 14)));
        JPanel cr = new JPanel(new BorderLayout(8, 0));
        cr.setBackground(Theme.CARD);
        cr.add(couponField, BorderLayout.CENTER);
        cr.add(applyBtn, BorderLayout.EAST);
        cr.setMaximumSize(new Dimension(9999, 36));
        applyBtn.addActionListener(e -> {
            String code = couponField.getText().trim().toUpperCase();
            Double disc = AppState.coupons.get(code);
            if (disc != null) {
                AppState.discountAmount = disc;
                AppState.appliedCoupon = code;
                couponMsg.setForeground(Theme.GREEN);
                couponMsg.setText("Applied! -Rs." + (int) (double) disc);
            } else {
                AppState.discountAmount = 0;
                AppState.appliedCoupon = "";
                couponMsg.setForeground(Theme.RED);
                couponMsg.setText("Invalid coupon");
            }
            updateTotal();
        });
        cb.add(cr);
        cb.add(Box.createVerticalStrut(6));
        cb.add(couponMsg);
        couponCard.add(cb, BorderLayout.CENTER);
        right.add(couponCard);
        right.add(Box.createVerticalStrut(10));

        JPanel priceCard = new JPanel();
        priceCard.setLayout(new BoxLayout(priceCard, BoxLayout.Y_AXIS));
        priceCard.setBackground(Theme.CARD);
        priceCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        priceCard.setMaximumSize(new Dimension(9999, 130));
        sumTickets  = UI.lbl("Tickets   Rs.0", Theme.MUTED, 13, false);
        sumFood     = UI.lbl("Food   Rs.0", Theme.MUTED, 13, false);
        sumDiscount = UI.lbl("Discount   -Rs.0", Theme.GREEN, 13, false);
        sumDiscount.setVisible(false);
        sumTotal    = UI.lbl("TOTAL   Rs.0", Theme.GOLD, 16, true);
        for (JLabel l : new JLabel[]{sumTickets, sumFood, sumDiscount, sumTotal}) {
            l.setAlignmentX(0);
            priceCard.add(l);
            priceCard.add(Box.createVerticalStrut(4));
        }
        right.add(priceCard);
        right.add(Box.createVerticalStrut(10));

        JButton confirmBtn = UI.makeBtn("Confirm Booking", Theme.GOLD, Color.BLACK);
        confirmBtn.setMaximumSize(new Dimension(9999, 44));
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        confirmBtn.addActionListener(e -> doConfirmBooking());
        right.add(confirmBtn);

        showCombo.addActionListener(e -> {
            int idx = showCombo.getSelectedIndex() - 1;
            if (idx < 0) {
                gridHolder.removeAll();
                gridHolder.revalidate();
                gridHolder.repaint();
                return;
            }
            AppState.bookingShow = AppState.shows.get(idx);
            AppState.selectedSeats.clear();
            AppState.seatButtons.clear();
            loadSeatGrid(gridHolder);
            updateTotal();
        });

        root.add(UI.scroll(left));
        root.add(UI.scroll(right));
        return root;
    }

    static JPanel legendDot(String label, Color color) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        p.setBackground(Theme.CARD);
        JLabel dot = new JLabel("\u25A0");
        dot.setForeground(color);
        dot.setFont(new Font("SansSerif", Font.PLAIN, 12));
        p.add(dot);
        p.add(UI.lbl(label, Theme.MUTED, 11, false));
        return p;
    }

    static void loadSeatGrid(JPanel gridHolder) {
        gridHolder.removeAll();
        JPanel grid = new JPanel(new GridBagLayout());
        grid.setBackground(Theme.CARD);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(3, 3, 3, 3);

        String rows = "ABCDEFGHIJ";
        String[] cats = {"PLATINUM","PLATINUM","GOLD","GOLD","GOLD","SILVER","SILVER","SILVER","SILVER","SILVER"};

        gbc.gridy = 0; gbc.gridx = 0;
        grid.add(UI.lbl("", Theme.MUTED, 10, false), gbc);
        for (int c = 1; c <= 10; c++) {
            gbc.gridx = c;
            JLabel cl = UI.lbl(String.valueOf(c), Theme.MUTED, 10, false);
            cl.setPreferredSize(new Dimension(30, 14));
            cl.setHorizontalAlignment(SwingConstants.CENTER);
            grid.add(cl, gbc);
        }

        for (int r = 0; r < 10; r++) {
            gbc.gridy = r + 1;
            gbc.gridx = 0;
            grid.add(UI.lbl(String.valueOf(rows.charAt(r)), Theme.MUTED, 11, true), gbc);
            for (int c = 1; c <= 10; c++) {
                String sid = rows.charAt(r) + "" + c;
                Seat seat = AppState.bookingShow.seats.get(sid);
                JButton btn = makeSeatBtn(sid, cats[r], seat.booked);
                AppState.seatButtons.put(sid, btn);
                gbc.gridx = c;
                grid.add(btn, gbc);
            }
        }
        gridHolder.add(grid);
        gridHolder.revalidate();
        gridHolder.repaint();
    }

    static JButton makeSeatBtn(String id, String cat, boolean booked) {
        JButton b = new JButton(id);
        b.setPreferredSize(new Dimension(32, 28));
        b.setFont(new Font("SansSerif", Font.BOLD, 9));
        b.setFocusPainted(false);
        b.setBorderPainted(true);
        b.setOpaque(true);
        if (booked) {
            b.setBackground(new Color(230, 57, 70, 40));
            b.setForeground(Theme.RED);
            b.setBorder(BorderFactory.createLineBorder(new Color(230, 57, 70, 80)));
            b.setEnabled(false);
        } else {
            Color ac = switch (cat) {
                case "PLATINUM" -> Theme.PLAT;
                case "GOLD" -> Theme.GOLD;
                default -> Theme.SILVER;
            };
            b.setBackground(new Color(ac.getRed(), ac.getGreen(), ac.getBlue(), 30));
            b.setForeground(ac);
            b.setBorder(BorderFactory.createLineBorder(new Color(ac.getRed(), ac.getGreen(), ac.getBlue(), 80)));
            b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            b.addActionListener(e -> toggleSeat(id, cat, b));
        }
        return b;
    }

    static void toggleSeat(String id, String cat, JButton b) {
        if (AppState.selectedSeats.contains(id)) {
            AppState.selectedSeats.remove(id);
            Color ac = switch (cat) {
                case "PLATINUM" -> Theme.PLAT;
                case "GOLD" -> Theme.GOLD;
                default -> Theme.SILVER;
            };
            b.setBackground(new Color(ac.getRed(), ac.getGreen(), ac.getBlue(), 30));
            b.setForeground(ac);
            b.setBorder(BorderFactory.createLineBorder(new Color(ac.getRed(), ac.getGreen(), ac.getBlue(), 80)));
        } else {
            AppState.selectedSeats.add(id);
            b.setBackground(new Color(46, 196, 182, 180));
            b.setForeground(Color.BLACK);
            b.setBorder(BorderFactory.createLineBorder(Theme.GREEN));
        }
        refreshSelectedSeats();
        updateTotal();
    }

    static void refreshSelectedSeats() {
        selectedSeatsPanel.removeAll();
        if (AppState.selectedSeats.isEmpty()) {
            selectedSeatsPanel.add(UI.lbl("Click seats on the map to select them", Theme.MUTED, 12, false));
        } else {
            for (String sid : AppState.selectedSeats) {
                Seat s = AppState.bookingShow.seats.get(sid);
                JLabel tag = UI.lbl(sid + " " + s.cat, Theme.GOLD, 11, true);
                tag.setOpaque(true);
                tag.setBackground(new Color(245, 197, 24, 30));
                tag.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(245, 197, 24, 80)),
                        BorderFactory.createEmptyBorder(3, 8, 3, 8)));
                selectedSeatsPanel.add(tag);
            }
        }
        selectedSeatsPanel.revalidate();
        selectedSeatsPanel.repaint();
    }

    static JPanel foodRow(String name, String price, String key) {
        JPanel row = new JPanel(new BorderLayout(8, 0));
        row.setBackground(Theme.BG);
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        JPanel info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.setBackground(Theme.BG);
        info.add(UI.lbl(name, Theme.TEXT, 13, true));
        info.add(UI.lbl(price, Theme.MUTED, 11, false));
        JLabel qty = UI.lbl("0", Theme.TEXT, 13, true);
        qty.setHorizontalAlignment(SwingConstants.CENTER);
        qty.setPreferredSize(new Dimension(20, 20));
        JButton minus = UI.qtyBtn("-");
        JButton plus  = UI.qtyBtn("+");
        minus.addActionListener(e -> {
            AppState.foodQty.merge(key, -1, (a, b) -> Math.max(0, a + b));
            qty.setText("" + AppState.foodQty.get(key));
            updateTotal();
        });
        plus.addActionListener(e -> {
            AppState.foodQty.merge(key, 1, Integer::sum);
            qty.setText("" + AppState.foodQty.get(key));
            updateTotal();
        });
        JPanel qtyPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        qtyPanel.setBackground(Theme.BG);
        qtyPanel.add(minus); qtyPanel.add(qty); qtyPanel.add(plus);
        row.add(info, BorderLayout.WEST);
        row.add(qtyPanel, BorderLayout.EAST);
        row.setMaximumSize(new Dimension(9999, 52));
        return row;
    }

    static void updateTotal() {
        if (AppState.bookingShow == null || sumTickets == null) return;
        double ticketTotal = AppState.selectedSeats.stream()
                .mapToDouble(sid -> AppState.bookingShow.effectivePrice(AppState.bookingShow.seats.get(sid)))
                .sum();
        int foodTotal = AppState.foodQty.get("popcorn") * 200
                + AppState.foodQty.get("combo") * 350
                + AppState.foodQty.get("drink") * 100;
        double net = Math.max(0, ticketTotal + foodTotal - AppState.discountAmount);
        sumTickets.setText("Tickets   Rs." + (int) ticketTotal);
        sumFood.setText("Food   Rs." + foodTotal);
        sumDiscount.setText("Discount   -Rs." + (int) AppState.discountAmount);
        sumDiscount.setVisible(AppState.discountAmount > 0);
        sumTotal.setText("TOTAL   Rs." + (int) net);
    }

    static void doConfirmBooking() {
        if (AppState.isAdmin || AppState.currentUser == null) {
            JOptionPane.showMessageDialog(MainApp.frame, "Log in as a customer to book.");
            return;
        }
        if (AppState.selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(MainApp.frame, "Please select at least one seat.");
            return;
        }
        if (AppState.bookingShow == null) {
            JOptionPane.showMessageDialog(MainApp.frame, "Please select a show.");
            return;
        }

        List<String> seatsCopy = new ArrayList<>(AppState.selectedSeats);
        for (String sid : seatsCopy) AppState.bookingShow.seats.get(sid).booked = true;

        String food = buildFoodStr();
        Booking bk = new Booking(AppState.currentUser.id, AppState.bookingShow,
                seatsCopy, AppState.appliedCoupon, AppState.discountAmount, food);
        AppState.bookings.add(bk);
        AppState.currentUser.bookingIds.add(bk.id);
        TicketDialog.show(bk);
        AppState.resetBookingState();
        MainApp.navigate("booking");
    }

    static String buildFoodStr() {
        List<String> p = new ArrayList<>();
        if (AppState.foodQty.get("popcorn") > 0) p.add("Popcorn x" + AppState.foodQty.get("popcorn"));
        if (AppState.foodQty.get("combo") > 0)   p.add("Combo x"   + AppState.foodQty.get("combo"));
        if (AppState.foodQty.get("drink") > 0)   p.add("Drink x"   + AppState.foodQty.get("drink"));
        return String.join(", ", p);
    }
}
