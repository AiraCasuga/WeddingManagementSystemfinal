import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class ManagerLoginFrame extends JFrame {
    private final DataStore data;
    private final JTextField usernameField = new JTextField(18);
    private final JPasswordField passwordField = new JPasswordField(18);
    private final JLabel messageLabel = new JLabel(" ", SwingConstants.CENTER);

    public ManagerLoginFrame(DataStore data) {
        this.data = data;

        setTitle("Manager Login - Wedding Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(440, 340);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel content = new JPanel(new GridBagLayout());
        content.setBackground(UITheme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(30, 42, 30, 42));

        JLabel heading = new JLabel("Manager Login", SwingConstants.CENTER);
        heading.setFont(UITheme.TITLE_FONT);
        heading.setForeground(UITheme.DEEP_PLUM);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(6, 4, 6, 4);
        constraints.anchor = GridBagConstraints.WEST;

        addFormRow(form, constraints, 0, "Username", usernameField);
        addFormRow(form, constraints, 1, "Password", passwordField);
        UITheme.styleTextField(usernameField);
        UITheme.styleTextField(passwordField);

        JButton loginButton = UITheme.primaryButton("Log In");
        Dimension buttonSize = new Dimension(
                usernameField.getPreferredSize().width,
                loginButton.getPreferredSize().height);
        loginButton.setMinimumSize(buttonSize);
        loginButton.setPreferredSize(buttonSize);
        loginButton.setMaximumSize(buttonSize);
        loginButton.addActionListener(event -> authenticate());
        passwordField.addActionListener(event -> authenticate());

        JPanel actions = new JPanel(new BorderLayout(0, 8));
        actions.setOpaque(false);
        actions.add(messageLabel, BorderLayout.NORTH);
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        buttonRow.setOpaque(false);
        buttonRow.add(loginButton);
        actions.add(buttonRow, BorderLayout.SOUTH);
        constraints.gridx = 1;
        constraints.gridy = 2;
        constraints.gridwidth = 1;
        constraints.anchor = GridBagConstraints.CENTER;
        form.add(actions, constraints);

        JPanel loginPanel = new JPanel(new BorderLayout(0, 24));
        loginPanel.setOpaque(false);
        loginPanel.add(heading, BorderLayout.NORTH);
        loginPanel.add(form, BorderLayout.CENTER);
        content.add(loginPanel);
        setContentPane(content);
        getRootPane().setDefaultButton(loginButton);
    }

    private void addFormRow(JPanel form, GridBagConstraints constraints,
            int row, String labelText, JTextField field) {
        JLabel label = new JLabel(labelText);
        label.setFont(UITheme.BODY_FONT);
        label.setForeground(UITheme.TEXT_PRIMARY);

        constraints.gridwidth = 1;
        constraints.gridx = 0;
        constraints.gridy = row;
        form.add(label, constraints);

        constraints.gridx = 1;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        form.add(field, constraints);
        constraints.fill = GridBagConstraints.NONE;
    }

    private void authenticate() {
        char[] password = passwordField.getPassword();
        boolean authenticated = ManagerAuthenticator.authenticate(
                usernameField.getText().trim(), password);
        java.util.Arrays.fill(password, '\0');
        passwordField.setText("");

        if (!authenticated) {
            messageLabel.setText("Invalid username or password.");
            messageLabel.setForeground(UITheme.DANGER);
            return;
        }

        new DashboardFrame(data).setVisible(true);
        dispose();
    }
}
