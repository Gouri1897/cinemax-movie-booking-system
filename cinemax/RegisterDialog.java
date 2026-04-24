import javax.swing.*;
import java.awt.*;

public class RegisterDialog {

    public static void show(JFrame parent, JTextField idOut, JPasswordField pwOut) {
        JDialog dlg = new JDialog(parent, "Create Account", true);
        dlg.setSize(360, 340);
        dlg.setLocationRelativeTo(parent);

        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(Theme.CARD);
        p.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JTextField nameF  = UI.input("Full Name");  nameF.setMaximumSize(new Dimension(9999, 36));
        JTextField phoneF = UI.input("Phone");      phoneF.setMaximumSize(new Dimension(9999, 36));
        JTextField emailF = UI.input("Email");      emailF.setMaximumSize(new Dimension(9999, 36));
        JPasswordField pw2 = UI.pwInput();          pw2.setMaximumSize(new Dimension(9999, 36));
        JButton create = UI.makeBtn("Create Account", Theme.GOLD, Color.BLACK);
        create.setMaximumSize(new Dimension(9999, 38));

        p.add(UI.lbl("CREATE ACCOUNT", Theme.TEXT, 16, true));
        p.add(Box.createVerticalStrut(16));

        for (Object[] row : new Object[][]{
                {"NAME", nameF}, {"PHONE", phoneF}, {"EMAIL", emailF}, {"PASSWORD", pw2}
        }) {
            p.add(UI.lbl((String) row[0], Theme.MUTED, 10, true));
            p.add(Box.createVerticalStrut(4));
            p.add((Component) row[1]);
            p.add(Box.createVerticalStrut(10));
        }
        p.add(create);

        create.addActionListener(e -> {
            if (nameF.getText().isBlank() || phoneF.getText().isBlank()
                    || emailF.getText().isBlank() || new String(pw2.getPassword()).isBlank()) {
                JOptionPane.showMessageDialog(dlg, "Please fill all fields.");
                return;
            }
            String newId = "C" + String.format("%03d", AppState.customers.size() + 1);
            String newPw = new String(pw2.getPassword());
            AppState.customers.add(new Customer(newId, nameF.getText().trim(),
                    phoneF.getText().trim(), emailF.getText().trim(), newPw));
            JOptionPane.showMessageDialog(dlg, "Account created! Your ID: " + newId);
            idOut.setText(newId);
            pwOut.setText(newPw);
            dlg.dispose();
        });

        dlg.getContentPane().add(p);
        dlg.setVisible(true);
    }
}
