import java.util.ArrayList;
import java.util.List;

public class Customer {
    public String id, name, phone, email, pw;
    public List<String> bookingIds = new ArrayList<>();

    public Customer(String id, String name, String phone, String email, String pw) {
        this.id = id; this.name = name; this.phone = phone;
        this.email = email; this.pw = pw;
    }
}
