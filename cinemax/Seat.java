public class Seat {
    public String id;
    public String cat;
    public boolean booked;

    public Seat(String id, String cat) {
        this.id = id;
        this.cat = cat;
        this.booked = false;
    }

    public int basePrice() {
        return switch (cat) {
            case "PLATINUM" -> 500;
            case "GOLD" -> 300;
            default -> 150;
        };
    }
}
