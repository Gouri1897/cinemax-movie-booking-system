import java.util.*;

public class Show {
    public int id;
    public String movie, date, time, hall;
    public boolean weekend;
    public Map<String, Seat> seats = new LinkedHashMap<>();

    public Show(int id, String movie, String date, String time, String hall, boolean weekend) {
        this.id = id; this.movie = movie; this.date = date;
        this.time = time; this.hall = hall; this.weekend = weekend;
        String rows = "ABCDEFGHIJ";
        String[] cats = {"PLATINUM","PLATINUM","GOLD","GOLD","GOLD","SILVER","SILVER","SILVER","SILVER","SILVER"};
        Random rnd = new Random(id * 7L);
        for (int r = 0; r < 10; r++)
            for (int c = 1; c <= 10; c++) {
                String sid = rows.charAt(r) + "" + c;
                Seat s = new Seat(sid, cats[r]);
                if (rnd.nextDouble() < 0.22) s.booked = true;
                seats.put(sid, s);
            }
    }

    public int effectivePrice(Seat s) {
        return (int)(s.basePrice() * (weekend ? 1.2 : 1.0));
    }

    public long available() {
        return seats.values().stream().filter(s -> !s.booked).count();
    }
}
