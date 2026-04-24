import javax.swing.*;
import java.awt.*;

public class LoginScreen {

    public static void show() {
        JFrame loginFrame = new JFrame("CineMax \u2014 Login");
        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setSize(460, 580);
        loginFrame.setLocationRelativeTo(null);
        loginFrame.getContentPane().setBackground(Theme.BG);

        JPanel outer = new JPanel(new GridBagLayout());
        outer.setBackground(Theme.BG);

        JPanel box = new JPanel();
        box.setLayout(new BoxLayout(box, BoxLayout.Y_AXIS));
        box.setBackground(Theme.CARD);
        box.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(36, 36, 36, 36)));
        box.setMaximumSize(new Dimension(360, 9999));

        JLabel logo = new JLabel("CINEMAX");
        logo.setForeground(Theme.GOLD);
        logo.setFont(new Font("Monospaced", Font.BOLD, 38));
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = UI.lbl("THEATRE MANAGEMENT SYSTEM", Theme.MUTED, 10, false);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        box.add(logo); box.add(Box.createVerticalStrut(4)); box.add(sub);
        box.add(Box.createVerticalStrut(28));

        JPanel tabRow = new JPanel(new GridLayout(1, 2, 3, 0));
        tabRow.setBackground(Theme.BG);
        tabRow.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        tabRow.setMaximumSize(new Dimension(9999, 42));
        JButton custTab  = UI.makeBtn("Customer", Theme.CARD, Theme.TEXT);
        JButton adminTab = UI.makeBtn("Admin", Theme.BG, Theme.MUTED);
        tabRow.add(custTab); tabRow.add(adminTab);
        box.add(tabRow); box.add(Box.createVerticalStrut(20));

        JPanel custForm = new JPanel();
        custForm.setLayout(new BoxLayout(custForm, BoxLayout.Y_AXIS));
        custForm.setBackground(Theme.CARD);
        JTextField idField = UI.input("Customer ID");
        idField.setText("C001");
        JPasswordField pwField = UI.pwInput();
        pwField.setText("pass123");
        JLabel errLbl = UI.lbl(" ", Theme.RED, 12, false);
        errLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        idField.setMaximumSize(new Dimension(9999, 38));
        pwField.setMaximumSize(new Dimension(9999, 38));
        JButton loginBtn = UI.makeBtn("Sign In  \u2192", Theme.GOLD, Color.BLACK);
        loginBtn.setMaximumSize(new Dimension(9999, 40));
        loginBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton regBtn = UI.makeBtn("New user? Create Account", Theme.SURFACE, Theme.MUTED);
        regBtn.setMaximumSize(new Dimension(9999, 38));
        regBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        regBtn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Theme.BORDER),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)));
        JLabel hint = UI.lbl("Demo: C001 / pass123  |  C002 / pass456", Theme.MUTED, 11, false);
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);

        custForm.add(UI.lbl("CUSTOMER ID", Theme.MUTED, 10, true));
        custForm.add(Box.createVerticalStrut(5)); custForm.add(idField);
        custForm.add(Box.createVerticalStrut(12));
        custForm.add(UI.lbl("PASSWORD", Theme.MUTED, 10, true));
        custForm.add(Box.createVerticalStrut(5)); custForm.add(pwField);
        custForm.add(Box.createVerticalStrut(14)); custForm.add(loginBtn);
        custForm.add(Box.createVerticalStrut(4)); custForm.add(errLbl);
        custForm.add(Box.createVerticalStrut(10)); custForm.add(hint);
        custForm.add(Box.createVerticalStrut(10)); custForm.add(regBtn);

        JPanel adminForm = new JPanel();
        adminForm.setLayout(new BoxLayout(adminForm, BoxLayout.Y_AXIS));
        adminForm.setBackground(Theme.CARD);
        adminForm.setVisible(false);
        JPasswordField adminPw = UI.pwInput();
        adminPw.setText("admin123");
        adminPw.setMaximumSize(new Dimension(9999, 38));
        JLabel adminErr = UI.lbl(" ", Theme.RED, 12, false);
        adminErr.setAlignmentX(Component.LEFT_ALIGNMENT);
        JButton adminBtn = UI.makeBtn("Admin Access  \u2192", Theme.GOLD, Color.BLACK);
        adminBtn.setMaximumSize(new Dimension(9999, 40));
        adminBtn.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel adminHint = UI.lbl("Demo password: admin123", Theme.MUTED, 11, false);
        adminHint.setAlignmentX(Component.LEFT_ALIGNMENT);
        adminForm.add(UI.lbl("ADMIN PASSWORD", Theme.MUTED, 10, true));
        adminForm.add(Box.createVerticalStrut(5)); adminForm.add(adminPw);
        adminForm.add(Box.createVerticalStrut(14)); adminForm.add(adminBtn);
        adminForm.add(Box.createVerticalStrut(4)); adminForm.add(adminErr);
        adminForm.add(Box.createVerticalStrut(10)); adminForm.add(adminHint);

        box.add(custForm); box.add(adminForm);
        outer.add(box);

        custTab.addActionListener(e -> {
            custTab.setBackground(Theme.CARD); custTab.setForeground(Theme.TEXT);
            adminTab.setBackground(Theme.BG); adminTab.setForeground(Theme.MUTED);
            custForm.setVisible(true); adminForm.setVisible(false);
        });
        adminTab.addActionListener(e -> {
            adminTab.setBackground(Theme.CARD); adminTab.setForeground(Theme.TEXT);
            custTab.setBackground(Theme.BG); custTab.setForeground(Theme.MUTED);
            adminForm.setVisible(true); custForm.setVisible(false);
        });

        loginBtn.addActionListener(e -> {
            Customer c = AppState.login(idField.getText().trim(), new String(pwField.getPassword()));
            if (c == null) { errLbl.setText("\u2716 Invalid credentials"); return; }
            AppState.currentUser = c;
            AppState.isAdmin = false;
            loginFrame.dispose();
            MainApp.launch();
        });
        adminBtn.addActionListener(e -> {
            if (!new String(adminPw.getPassword()).equals("admin123")) {
                adminErr.setText("\u2716 Wrong password"); return;
            }
            AppState.isAdmin = true;
            AppState.currentUser = null;
            loginFrame.dispose();
            MainApp.launch();
        });
        regBtn.addActionListener(e -> RegisterDialog.show(loginFrame, idField, pwField));
        pwField.addActionListener(e -> loginBtn.doClick());

        loginFrame.setContentPane(outer);
        loginFrame.setVisible(true);
    }
}
