import javax.swing.*;
import java.awt.*;

public class CustomersPage {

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
        hdr.add(UI.lbl("Customers", Theme.TEXT, 14, true), BorderLayout.WEST);
        hdr.add(UI.lbl(AppState.customers.size() + " customers", Theme.GOLD, 12, true), BorderLayout.EAST);
        card.add(hdr, BorderLayout.NORTH);

        String[] cols = {"ID", "Name", "Phone", "Email"};
        Object[][] data = AppState.customers.stream()
                .map(c -> new Object[]{c.id, c.name, c.phone, c.email})
                .toArray(Object[][]::new);
        card.add(UI.scroll(UI.styledTable(cols, data)), BorderLayout.CENTER);
        root.add(card, BorderLayout.CENTER);
        return root;
    }
}
