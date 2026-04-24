import java.util.ArrayList;
import java.util.List;

public class Booking {
    public String id, custId, movie, hall, date, time, coupon, food;
    public List<String> seats;
    public double discount, total;
    public boolean cancelled = false;

    public static int ctr = 1000;

    public Booking(String custId, Show show, List<String> seats, String coupon, double discount, String food) {
        this.id = "BK" + (ctr++);
        this.custId = custId;
        this.movie = show.movie;
        this.hall = show.hall;
        this.date = show.date;
        this.time = show.time;
        this.seats = new ArrayList<>(seats);
        this.coupon = coupon;
        this.discount = discount;
        this.food = food;
        double t = seats.stream()
                .mapToDouble(sid -> show.effectivePrice(show.seats.get(sid)))
                .sum() - discount;
        this.total = Math.max(0, t);
    }
}
