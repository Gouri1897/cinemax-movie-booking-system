import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ManageShowsPage {

    public static JPanel build() {
        JPanel root = new JPanel(new GridLayout(1, 2, 16, 0));
        root.setBackground(Theme.BG);
        root.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JPanel addCard = new JPanel();
        addCard.setLayout(new BoxLayout(addCard, BoxLayout.Y_AXIS));
        addCard.setBackground(Theme.CARD);
        addCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(16, 16, 16, 16)));
        addCard.add(UI.lbl("Add New Show", Theme.TEXT, 14, true));
        addCard.add(Box.createVerticalStrut(16));

        JTextField movieF = UI.input("Movie name");          movieF.setMaximumSize(new Dimension(9999, 36));
        JTextField dateF  = UI.input("Date (e.g. 24-Mar-2026)"); dateF.setMaximumSize(new Dimension(9999, 36));
        JTextField timeF  = UI.input("Time (e.g. 18:00)");   timeF.setMaximumSize(new Dimension(9999, 36));
        String[] halls = {"Hall A", "Hall B", "Hall C"};
        JComboBox<String> hallCb = new JComboBox<>(halls);
        hallCb.setBackground(Theme.BG); hallCb.setForeground(Theme.TEXT);
        hallCb.setMaximumSize(new Dimension(9999, 36));
        String[] types = {"Weekday", "Weekend (+20%)"};
        JComboBox<String> typeCb = new JComboBox<>(types);
        typeCb.setBackground(Theme.BG); typeCb.setForeground(Theme.TEXT);
        typeCb.setMaximumSize(new Dimension(9999, 36));
        JLabel errL = UI.lbl(" ", Theme.RED, 12, false);
        errL.setAlignmentX(0);
        JButton addBtn = UI.makeBtn("Add Show", Theme.GOLD, Color.BLACK);
        addBtn.setMaximumSize(new Dimension(9999, 38));

        for (Object[] row : new Object[][]{
                {"MOVIE", movieF}, {"DATE", dateF}, {"TIME", timeF},
                {"HALL", hallCb}, {"TYPE", typeCb}}) {
            addCard.add(UI.lbl((String) row[0], Theme.MUTED, 10, true));
            addCard.add(Box.createVerticalStrut(4));
            addCard.add((Component) row[1]);
            addCard.add(Box.createVerticalStrut(10));
        }
        addCard.add(addBtn);
        addCard.add(Box.createVerticalStrut(6));
        addCard.add(errL);

        addBtn.addActionListener(e -> {
            if (movieF.getText().isBlank() || dateF.getText().isBlank() || timeF.getText().isBlank()) {
                errL.setText("Fill all fields.");
                return;
            }
            AppState.shows.add(new Show(++AppState.showIdCtr, movieF.getText().trim(),
                    dateF.getText().trim(), timeF.getText().trim(),
                    (String) hallCb.getSelectedItem(), typeCb.getSelectedIndex() == 1));
            movieF.setText(""); dateF.setText(""); timeF.setText(""); errL.setText(" ");
            JOptionPane.showMessageDialog(MainApp.frame, "Show added!");
            MainApp.navigate("manage");
        });

        JPanel listCard = new JPanel(new BorderLayout());
        listCard.setBackground(Theme.CARD);
        listCard.setBorder(BorderFactory.createLineBorder(Theme.BORDER));
        JPanel lhdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lhdr.setBackground(Theme.CARD);
        lhdr.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        lhdr.add(UI.lbl("Manage Existing Shows", Theme.TEXT, 14, true));
        listCard.add(lhdr, BorderLayout.NORTH);

        String[] cols = {"ID", "Movie", "Date", "Time", "Hall", "Remove"};
        Object[][] data = AppState.shows.stream()
                .map(s -> new Object[]{"#" + s.id, s.movie, s.date, UI.fmtTime(s.time), s.hall, "Remove"})
                .toArray(Object[][]::new);
        JTable table = UI.styledTable(cols, data);
        table.getColumn("Remove").setCellRenderer((t, val, sel, foc, row, col) ->
                UI.makeBtn("Remove", new Color(230, 57, 70, 40), Theme.RED));
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int col = table.columnAtPoint(e.getPoint());
                if (col >= 0 && table.getColumnName(col).equals("Remove")) {
                    int row = table.rowAtPoint(e.getPoint());
                    int sid = Integer.parseInt(((String) table.getValueAt(row, 0)).substring(1));
                    AppState.shows.removeIf(s -> s.id == sid);
                    JOptionPane.showMessageDialog(MainApp.frame, "Show removed.");
                    MainApp.navigate("manage");
                }
            }
        });
        listCard.add(UI.scroll(table), BorderLayout.CENTER);

        root.add(addCard);
        root.add(listCard);
        return root;
    }
}
