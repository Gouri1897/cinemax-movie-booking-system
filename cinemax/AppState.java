import java.util.*;
import javax.swing.*;

public class AppState {
    public static List<Show> shows = new ArrayList<>();
    public static List<Customer> customers = new ArrayList<>();
    public static List<Booking> bookings = new ArrayList<>();
    public static Map<String, Double> coupons = new HashMap<>();
    public static Customer currentUser = null;
    public static boolean isAdmin = false;

    public static Show bookingShow = null;
    public static List<String> selectedSeats = new ArrayList<>();
    public static Map<String, Integer> foodQty = new HashMap<>();
    public static double discountAmount = 0;
    public static String appliedCoupon = "";
    public static Map<String, JButton> seatButtons = new LinkedHashMap<>();

    public static int showIdCtr = 10;

    public static void seedData() {
        shows.add(new Show(1, "Avengers: Endgame", "22-Mar-2026", "10:00", "Hall A", false));
        shows.add(new Show(2, "Interstellar",      "22-Mar-2026", "14:00", "Hall B", false));
        shows.add(new Show(3, "KGF Chapter 2",     "22-Mar-2026", "18:00", "Hall A", false));
        shows.add(new Show(4, "Pushpa 2",          "22-Mar-2026", "21:00", "Hall C", false));
        shows.add(new Show(5, "RRR",               "23-Mar-2026", "11:00", "Hall B", true));
        shows.add(new Show(6, "Dune: Part Two",    "23-Mar-2026", "15:00", "Hall A", true));

        customers.add(new Customer("C001", "Rahul Sharma", "9876543210", "rahul@mail.com", "pass123"));
        customers.add(new Customer("C002", "Priya Patel",  "9123456789", "priya@mail.com", "pass456"));
        customers.add(new Customer("C003", "Arjun Singh",  "9988776655", "arjun@mail.com", "pass789"));

        coupons.put("FIRST50",     50.0);
        coupons.put("DISCOUNT100", 100.0);
        coupons.put("SAVE200",     200.0);

        foodQty.put("popcorn", 0);
        foodQty.put("combo",   0);
        foodQty.put("drink",   0);
    }

    public static Customer login(String id, String pw) {
        return customers.stream()
                .filter(c -> c.id.equalsIgnoreCase(id) && c.pw.equals(pw))
                .findFirst().orElse(null);
    }

    public static void resetBookingState() {
        bookingShow = null;
        selectedSeats.clear();
        seatButtons.clear();
        foodQty.put("popcorn", 0);
        foodQty.put("combo",   0);
        foodQty.put("drink",   0);
        discountAmount = 0;
        appliedCoupon = "";
    }

    /** Active (non-cancelled) bookings. */
    public static List<Booking> activeBookings() {
        return bookings.stream().filter(b -> !b.cancelled).toList();
    }

    /** Total revenue from active (non-cancelled) bookings. */
    public static double totalRevenue() {
        return activeBookings().stream().mapToDouble(b -> b.total).sum();
    }

    /**
     * Cancel a customer's booking: marks it cancelled and frees the seats
     * back into the show so they can be booked again.
     */
    public static boolean cancelBooking(String bookingId) {
        Booking target = null;
        for (Booking b : bookings) {
            if (b.id.equals(bookingId)) { target = b; break; }
        }
        if (target == null || target.cancelled) return false;

        Show show = null;
        for (Show s : shows) {
            if (s.movie.equals(target.movie) && s.date.equals(target.date)
                    && s.time.equals(target.time) && s.hall.equals(target.hall)) {
                show = s; break;
            }
        }
        if (show != null) {
            for (String sid : target.seats) {
                Seat seat = show.seats.get(sid);
                if (seat != null) seat.booked = false;
            }
        }
        target.cancelled = true;
        if (currentUser != null) currentUser.bookingIds.remove(target.id);
        return true;
    }
}
