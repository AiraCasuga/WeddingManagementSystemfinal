
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class DashboardFrame extends JFrame {

    private DataStore data;
    private JPanel mainContent;
    private CardLayout cardLayout;
    private SidebarPanel sidebar;
    private CustomerPanel customerPanel;
    private BookingPanel bookingPanel;

    private JLabel packageCountLabel;
    private JLabel customerCountLabel;
    private JLabel bookingCountLabel;

    public DashboardFrame(DataStore data) {

        this.data = data;

        setTitle("Wedding Management System");
        setSize(1200, 750);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(UITheme.BACKGROUND);

        sidebar = new SidebarPanel(this::showPage);
        customerPanel = new CustomerPanel(data);
        bookingPanel = new BookingPanel(data);

        mainContent.add(createDashboardPanel(), "Dashboard");
        mainContent.add(new PackagePanel(data), "Packages");
        mainContent.add(customerPanel, "Customers");
        mainContent.add(bookingPanel, "Bookings");

        add(sidebar, BorderLayout.WEST);
        add(mainContent, BorderLayout.CENTER);

        showPage("Dashboard");
    }

    private JPanel createDashboardPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 30));
        panel.setBackground(UITheme.BACKGROUND);
        panel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER, 1),
                BorderFactory.createEmptyBorder(40, 40, 40, 40)
            )
        );

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(UITheme.TITLE_FONT);
        title.setForeground(UITheme.DEEP_PLUM);

        JLabel subtitle = new JLabel(
            "Welcome to your Wedding Management System.");
        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);

        JPanel headingText = new JPanel(new GridLayout(2, 1, 0, 9));
        headingText.setOpaque(false);
        headingText.add(title);
        headingText.add(subtitle);

        headingPanel.add(headingText, BorderLayout.WEST);

        JPanel cardsPanel = new JPanel(new GridLayout(1, 3, 20, 0));
        cardsPanel.setOpaque(false);

        packageCountLabel = new JLabel();
        customerCountLabel = new JLabel();
        bookingCountLabel = new JLabel();

        cardsPanel.add(createSummaryCard(
            "Total Packages",
            packageCountLabel,
            "Available wedding packages"));

        cardsPanel.add(createSummaryCard(
            "Total Customers",
            customerCountLabel,
            "Registered customers"));

        cardsPanel.add(createSummaryCard(
            "Total Bookings",
            bookingCountLabel,
            "Recorded wedding bookings"));

        JPanel welcomePanel = new JPanel(new BorderLayout());
        welcomePanel.setBackground(UITheme.LIGHT_LAVENDER);
        welcomePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.MUTED_PURPLE, 2),
                BorderFactory.createEmptyBorder(35, 35, 35, 35)
            )
        );

        JLabel welcomeTitle = new JLabel(
            "Making Every Wedding a Beautiful Beginning.");

        welcomeTitle.setFont(new Font("SansSerif", Font.BOLD, 24));
        welcomeTitle.setForeground(UITheme.DEEP_PLUM);

        JLabel welcomeDescription = new JLabel(
            "<html><div style='line-height: 1.6;'>"
            + "Turn wedding planning into a seamless experience. "
            + "Explore wedding packages, manage customer information, "
            + "organize bookings, and keep every important detail "
            + "in one place as you bring each couple's dream "
            + "celebration to life."
            + "</div></html>");

        welcomeDescription.setFont(new Font("SansSerif", Font.PLAIN, 14));
        welcomeDescription.setForeground(UITheme.DEEP_PLUM);

        JPanel welcomeText = new JPanel(new GridLayout(2, 1, 0, 15));
        welcomeText.setOpaque(false);
        welcomeText.add(welcomeTitle);
        welcomeText.add(welcomeDescription);

        welcomePanel.add(welcomeText, BorderLayout.CENTER);

        JPanel centerPanel = new JPanel(new BorderLayout(0, 30));
        centerPanel.setOpaque(false);
        centerPanel.add(cardsPanel, BorderLayout.NORTH);
        centerPanel.add(welcomePanel, BorderLayout.CENTER);

        panel.add(headingPanel, BorderLayout.NORTH);
        panel.add(centerPanel, BorderLayout.CENTER);

        refreshDashboardCounts();

        return panel;
    }

    private JPanel createSummaryCard(
            String title,
            JLabel valueLabel,
            String description) {

        JPanel card = new JPanel(new GridLayout(3, 1, 0, 12));

        card.setBackground(UITheme.WHITE);
        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.MUTED_PURPLE, 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
            )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.SUBHEADING_FONT);
        titleLabel.setForeground(UITheme.TEXT_SECONDARY);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 34));
        valueLabel.setForeground(UITheme.DEEP_PLUM);

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(UITheme.SMALL_FONT);
        descriptionLabel.setForeground(UITheme.TEXT_SECONDARY);

        card.add(titleLabel);
        card.add(valueLabel);
        card.add(descriptionLabel);

        return card;
    }

    private void refreshDashboardCounts() {
        if (packageCountLabel == null ||
            customerCountLabel == null ||
            bookingCountLabel == null) {
            return;
        }

        packageCountLabel.setText(
            String.valueOf(data.getPackages().size()));

        customerCountLabel.setText(
            String.valueOf(data.getCustomers().size()));

        bookingCountLabel.setText(
            String.valueOf(data.getBookings().size()));
    }

    private JPanel createPlaceholderPanel(String pageName) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(UITheme.BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(35, 35, 35, 35));

        JLabel label = new JLabel(
            pageName + " section will be added soon.",
            SwingConstants.CENTER);

        label.setFont(UITheme.HEADING_FONT);
        label.setForeground(UITheme.DEEP_PLUM);
        panel.add(label, BorderLayout.CENTER);

        return panel;
    }

    private void showPage(String pageName) {
        if (pageName.equals("Customers")) {
            customerPanel.refreshTable();
        }

        if (pageName.equals("Dashboard")) {
            refreshDashboardCounts();
        }
        cardLayout.show(mainContent, pageName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataStore data = FileHandler.loadData();
            new DashboardFrame(data).setVisible(true);
        });
    }
}