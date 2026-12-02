import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Component;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Rectangle;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class DashboardFrame extends JFrame {

    private final DataStore data;
    private JPanel mainContent;
    private CardLayout cardLayout;
    private CustomerPanel customerPanel;
    private BookingPanel bookingPanel;

    private JLabel packageCountLabel;
    private JLabel customerCountLabel;
    private JLabel bookingCountLabel;
    private JLabel upcomingCountLabel;
    private JLabel bookingStatusLabel;
    private JLabel packageInsightLabel;
    private JPanel upcomingList;
    private JPanel activityList;
    private JPanel packageList;
    private JPanel availableDatesList;

    private static final DateTimeFormatter DATE_FORMAT =
        DateTimeFormatter.ofPattern("EEE, MMM d, yyyy", Locale.ENGLISH);
    private static final DateTimeFormatter ACTIVITY_TIME_FORMAT =
        DateTimeFormatter.ofPattern("MMM d, yyyy | h:mm a", Locale.ENGLISH);

    public DashboardFrame(DataStore data) {
        this.data = data;

        setTitle("Wedding Management System");
        setSize(1280, 800);
        setMinimumSize(new Dimension(1000, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        cardLayout = new CardLayout();
        mainContent = new JPanel(cardLayout);
        mainContent.setBackground(UITheme.BACKGROUND);

        SidebarPanel sidebar = new SidebarPanel(this::showPage);
        bookingPanel = new BookingPanel(data);
        customerPanel = new CustomerPanel(data, () -> {
            showPage("Bookings");
            bookingPanel.openNewBooking();
        });

        mainContent.add(createDashboardPanel(), "Dashboard");
        mainContent.add(new PackagePanel(data), "Packages");
        mainContent.add(customerPanel, "Customers");
        mainContent.add(bookingPanel, "Bookings");

        add(sidebar, BorderLayout.WEST);
        add(mainContent, BorderLayout.CENTER);

        showPage("Dashboard");
    }

    private JPanel createDashboardPanel() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(UITheme.BACKGROUND);

        JPanel content = new DashboardContentPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(UITheme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(32, 34, 32, 34));

        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.setBorder(BorderFactory.createEmptyBorder(0, 0, 22, 0));

        JPanel headingText = new JPanel(new GridLayout(2, 1, 0, 7));
        headingText.setOpaque(false);

        JLabel title = new JLabel("Dashboard");
        title.setFont(UITheme.TITLE_FONT);
        title.setForeground(UITheme.DEEP_PLUM);

        JLabel subtitle = new JLabel(
            "Your wedding business at a glance");
        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);

        headingText.add(title);
        headingText.add(subtitle);
        heading.add(headingText, BorderLayout.WEST);

        JLabel today = new JLabel(
            LocalDate.now().format(DATE_FORMAT).toUpperCase(Locale.ENGLISH));
        today.setFont(UITheme.SUBHEADING_FONT);
        today.setForeground(UITheme.DEEP_PLUM);
        heading.add(today, BorderLayout.EAST);
        expandToViewportWidth(heading);

        JPanel cards = new JPanel(new GridLayout(0, 2, 14, 12));
        cards.setOpaque(false);

        packageCountLabel = new JLabel();
        customerCountLabel = new JLabel();
        bookingCountLabel = new JLabel();
        upcomingCountLabel = new JLabel();
        bookingStatusLabel = new JLabel();

        cards.add(createSummaryCard(
            "Wedding Packages", packageCountLabel, "Ready to recommend"));
        cards.add(createSummaryCard(
            "Customers", customerCountLabel, "Couples in your records"));
        cards.add(createSummaryCard(
            "Confirmed Bookings", bookingCountLabel, "Active reservations"));
        cards.add(createSummaryCard(
            "Upcoming Weddings", upcomingCountLabel, "On or after today"));
        expandToViewportWidth(cards);

        JPanel overview = new JPanel(new BorderLayout(0, 8));
        overview.setOpaque(false);
        overview.setBorder(BorderFactory.createEmptyBorder(12, 2, 20, 2));
        overview.setAlignmentX(Component.LEFT_ALIGNMENT);
        bookingStatusLabel.setFont(UITheme.SMALL_FONT);
        bookingStatusLabel.setForeground(UITheme.TEXT_SECONDARY);
        packageInsightLabel = new JLabel();
        packageInsightLabel.setFont(UITheme.SMALL_FONT);
        packageInsightLabel.setForeground(UITheme.TEXT_SECONDARY);
        JPanel overviewText = new JPanel(new GridLayout(2, 1, 0, 6));
        overviewText.setOpaque(false);
        overviewText.add(bookingStatusLabel);
        overviewText.add(packageInsightLabel);
        overview.add(overviewText, BorderLayout.WEST);
        expandToViewportWidth(overview);

        JPanel quickActions = createQuickActionsPanel();

        JPanel sections = new JPanel(new GridLayout(0, 1, 0, 14));
        sections.setOpaque(false);

        upcomingList = new JPanel();
        upcomingList.setLayout(new BoxLayout(upcomingList, BoxLayout.Y_AXIS));
        upcomingList.setOpaque(false);
        activityList = new JPanel();
        activityList.setLayout(new BoxLayout(activityList, BoxLayout.Y_AXIS));
        activityList.setOpaque(false);
        packageList = new JPanel();
        packageList.setLayout(new BoxLayout(packageList, BoxLayout.Y_AXIS));
        packageList.setOpaque(false);
        availableDatesList = new JPanel();
        availableDatesList.setLayout(
            new BoxLayout(availableDatesList, BoxLayout.Y_AXIS));
        availableDatesList.setOpaque(false);
        sections.add(createSectionPanel(
            "Wedding Packages", "Pricing and guest capacity at a glance",
            packageList, "View packages", "Packages"));
        sections.add(createSectionPanel(
            "Available Dates", "The next open dates in the coming 30 days",
            availableDatesList, "Manage bookings", "Bookings"));
        sections.add(createSectionPanel(
            "Upcoming Weddings", "Confirmed events that still need your attention",
            upcomingList, "View bookings", "Bookings"));
        sections.add(createSectionPanel(
            "Recent Activity", "A live record of changes to your workspace",
            activityList, null, null));
        expandToViewportWidth(quickActions);
        expandToViewportWidth(sections);

        content.add(heading);
        content.add(cards);
        content.add(overview);
        content.add(quickActions);
        content.add(sections);

        JScrollPane scrollPane = new JScrollPane(content);
        scrollPane.setBorder(null);
        scrollPane.setHorizontalScrollBarPolicy(
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getViewport().setBackground(UITheme.BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        page.add(scrollPane, BorderLayout.CENTER);

        refreshDashboard();
        return page;
    }

    private void expandToViewportWidth(JPanel panel) {
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(
            Integer.MAX_VALUE, Integer.MAX_VALUE));
    }

    private JPanel createSummaryCard(
            String title,
            JLabel valueLabel,
            String description) {
        JPanel card = new JPanel(new GridLayout(3, 1, 0, 9));
        card.setBackground(UITheme.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(18, 18, 16, 18)));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.SUBHEADING_FONT);
        titleLabel.setForeground(UITheme.TEXT_SECONDARY);

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 32));
        valueLabel.setForeground(UITheme.DEEP_PLUM);

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(UITheme.SMALL_FONT);
        descriptionLabel.setForeground(UITheme.TEXT_SECONDARY);

        card.add(titleLabel);
        card.add(valueLabel);
        card.add(descriptionLabel);
        card.setMinimumSize(new Dimension(0, 130));
        card.setPreferredSize(new Dimension(250, 140));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        return card;
    }

    private JPanel createQuickActionsPanel() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(0, 0, 18, 0));

        JLabel title = new JLabel("Quick actions");
        title.setFont(UITheme.SUBHEADING_FONT);
        title.setForeground(UITheme.DEEP_PLUM);
        panel.add(title, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(1, 3, 10, 0));
        buttons.setOpaque(false);
        buttons.add(createQuickActionButton(
            "Manage bookings", "Bookings"));
        buttons.add(createQuickActionButton(
            "Browse packages", "Packages"));
        buttons.add(createQuickActionButton(
            "View customers", "Customers"));
        panel.add(buttons, BorderLayout.CENTER);
        return panel;
    }

    private JButton createQuickActionButton(String label, String pageName) {
        JButton button = new JButton(label);
        button.setFont(UITheme.SUBHEADING_FONT);
        button.setForeground(UITheme.DEEP_PLUM);
        button.setBackground(UITheme.LIGHT_LAVENDER);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(12, 10, 12, 10)));
        button.addActionListener(event -> showPage(pageName));
        return button;
    }

    private JPanel createSectionPanel(
            String title,
            String subtitle,
            JPanel list,
            String actionLabel,
            String actionPage) {
        JPanel section = new JPanel(new BorderLayout(0, 14));
        section.setBackground(UITheme.WHITE);
        section.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER, 1),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)));

        JPanel header = new JPanel(new BorderLayout(8, 0));
        header.setOpaque(false);
        JPanel labels = new JPanel(new GridLayout(2, 1, 0, 5));
        labels.setOpaque(false);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(UITheme.HEADING_FONT);
        titleLabel.setForeground(UITheme.DEEP_PLUM);
        JLabel subtitleLabel = new JLabel(subtitle);
        subtitleLabel.setFont(UITheme.SMALL_FONT);
        subtitleLabel.setForeground(UITheme.TEXT_SECONDARY);
        labels.add(titleLabel);
        labels.add(subtitleLabel);
        header.add(labels, BorderLayout.CENTER);

        if (actionLabel != null) {
            JButton action = new JButton(actionLabel);
            action.setFont(UITheme.SMALL_FONT);
            action.setForeground(UITheme.DEEP_PLUM);
            action.setBackground(UITheme.LIGHT_LAVENDER);
            action.setFocusPainted(false);
            action.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(7, 10, 7, 10)));
            action.addActionListener(event -> showPage(actionPage));
            header.add(action, BorderLayout.EAST);
        }

        section.add(header, BorderLayout.NORTH);
        section.add(list, BorderLayout.CENTER);
        return section;
    }

    private void refreshDashboard() {
        if (packageCountLabel == null) {
            return;
        }

        int confirmedBookings = 0;
        int cancelledBookings = 0;
        int upcomingBookings = 0;
        LocalDate today = LocalDate.now();

        List<Booking> upcoming = new ArrayList<Booking>();
        for (Booking booking : data.getBookings().values()) {
            if ("CANCELLED".equalsIgnoreCase(booking.getStatus())) {
                cancelledBookings++;
            } else {
                confirmedBookings++;
                if (!booking.getWeddingDate().isBefore(today)) {
                    upcoming.add(booking);
                    upcomingBookings++;
                }
            }
        }

        upcoming.sort(Comparator.comparing(Booking::getWeddingDate));
        packageCountLabel.setText(String.valueOf(data.getPackages().size()));
        customerCountLabel.setText(String.valueOf(data.getCustomers().size()));
        bookingCountLabel.setText(String.valueOf(confirmedBookings));
        upcomingCountLabel.setText(String.valueOf(upcomingBookings));
        bookingStatusLabel.setText(
            confirmedBookings + " confirmed booking"
            + (confirmedBookings == 1 ? "" : "s")
            + " | " + cancelledBookings + " cancelled");
        String averagePriceText = "No package pricing yet";
        if (!data.getPackages().isEmpty()) {
            double totalPrice = 0;
            for (WeddingPackage weddingPackage : data.getPackages()) {
                totalPrice += weddingPackage.getPrice();
            }
            averagePriceText = "Average package price: PHP "
                + String.format(
                    "%,.2f", totalPrice / data.getPackages().size());
        }
        packageInsightLabel.setText(averagePriceText);

        refreshPackageList();
        refreshAvailableDates();
        refreshUpcomingList(upcoming);
        refreshActivityList();
    }

    private void refreshAvailableDates() {
        availableDatesList.removeAll();
        List<LocalDate> openDates = new ArrayList<LocalDate>();
        LocalDate date = LocalDate.now();

        for (int day = 0; day < 30 && openDates.size() < 5; day++) {
            LocalDate candidate = date.plusDays(day);
            if (isDateAvailable(candidate)) {
                openDates.add(candidate);
            }
        }

        for (int i = 0; i < openDates.size(); i++) {
            availableDatesList.add(createAvailableDateRow(openDates.get(i)));
            if (i < openDates.size() - 1) {
                availableDatesList.add(createDivider());
            }
        }

        if (openDates.isEmpty()) {
            availableDatesList.add(createEmptyState(
                "No open dates in the next 30 days."));
        }
        availableDatesList.revalidate();
        availableDatesList.repaint();
    }

    private boolean isDateAvailable(LocalDate date) {
        for (Booking booking : data.getBookings().values()) {
            if (!"CANCELLED".equalsIgnoreCase(booking.getStatus()) &&
                booking.getWeddingDate().equals(date)) {
                return false;
            }
        }
        return true;
    }

    private JPanel createAvailableDateRow(LocalDate date) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(9, 2, 9, 2));

        JLabel dateLabel = new JLabel(date.format(DATE_FORMAT));
        dateLabel.setFont(UITheme.SUBHEADING_FONT);
        dateLabel.setForeground(UITheme.TEXT_PRIMARY);
        row.add(dateLabel, BorderLayout.CENTER);

        JLabel status = new JLabel("AVAILABLE", SwingConstants.CENTER);
        status.setFont(UITheme.SMALL_FONT);
        status.setForeground(UITheme.SUCCESS);
        status.setOpaque(true);
        status.setBackground(new Color(239, 247, 241));
        status.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.SUCCESS),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        row.add(status, BorderLayout.EAST);
        return row;
    }

    private void refreshPackageList() {
        packageList.removeAll();
        int displayed = Math.min(5, data.getPackages().size());

        for (int i = 0; i < displayed; i++) {
            WeddingPackage weddingPackage = data.getPackages().get(i);
            packageList.add(createPackageRow(weddingPackage));
            if (i < displayed - 1) {
                packageList.add(createDivider());
            }
        }

        if (displayed == 0) {
            packageList.add(createEmptyState(
                "No packages have been added yet."));
        }
        packageList.revalidate();
        packageList.repaint();
    }

    private JPanel createPackageRow(WeddingPackage weddingPackage) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(10, 2, 10, 2));

        JPanel description = new JPanel(new GridLayout(2, 1, 0, 5));
        description.setOpaque(false);
        JLabel name = new JLabel(escapeHtml(weddingPackage.getPackageName()));
        name.setFont(UITheme.SUBHEADING_FONT);
        name.setForeground(UITheme.TEXT_PRIMARY);
        JLabel details = new JLabel(
            "<html><div style='width:420px;'>"
            + escapeHtml(weddingPackage.getLocation())
            + " | " + weddingPackage.getMinGuests()
            + "-" + weddingPackage.getMaxGuests() + " guests"
            + "</div></html>");
        details.setFont(UITheme.SMALL_FONT);
        details.setForeground(UITheme.TEXT_SECONDARY);
        description.add(name);
        description.add(details);
        row.add(description, BorderLayout.CENTER);

        JLabel price = new JLabel(
            "PHP " + String.format("%,.2f", weddingPackage.getPrice()));
        price.setFont(UITheme.SUBHEADING_FONT);
        price.setForeground(UITheme.DEEP_PLUM);
        row.add(price, BorderLayout.EAST);
        return row;
    }

    private void refreshUpcomingList(List<Booking> bookings) {
        upcomingList.removeAll();
        int displayed = 0;

        for (Booking booking : bookings) {
            if (displayed == 5) {
                break;
            }

            Customer customer = data.getCustomers().get(booking.getBookingId());
            WeddingPackage weddingPackage = findPackage(booking.getPackageId());
            String couple = customer == null
                ? "Customer details unavailable"
                : customer.getBride() + " & " + customer.getGroom();
            String packageName = weddingPackage == null
                ? booking.getPackageId()
                : weddingPackage.getPackageName();
            String location = weddingPackage == null
                ? "Location not available"
                : weddingPackage.getLocation();
            String details = packageName + " | " + location;
            if (customer != null) {
                details += " | " + customer.getGuestCount() + " guests";
            }

            upcomingList.add(createUpcomingRow(
                booking.getWeddingDate().format(DATE_FORMAT),
                couple,
                details));
            upcomingList.add(createDivider());
            displayed++;
        }

        if (displayed == 0) {
            upcomingList.add(createEmptyState(
                "No upcoming confirmed weddings."));
        }
        upcomingList.revalidate();
        upcomingList.repaint();
    }

    private JPanel createUpcomingRow(
            String date,
            String couple,
            String details) {
        JPanel row = new JPanel(new BorderLayout(12, 0));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(10, 2, 10, 2));

        JLabel dateLabel = new JLabel(
            "<html><div style='text-align:center; width:84px;'>"
            + date.replace(", ", "<br>")
            + "</div></html>",
            SwingConstants.CENTER);
        dateLabel.setFont(UITheme.SMALL_FONT);
        dateLabel.setForeground(UITheme.DEEP_PLUM);
        dateLabel.setOpaque(true);
        dateLabel.setBackground(UITheme.LIGHT_LAVENDER);
        dateLabel.setBorder(BorderFactory.createEmptyBorder(8, 6, 8, 6));
        row.add(dateLabel, BorderLayout.WEST);

        JPanel text = new JPanel(new GridLayout(2, 1, 0, 5));
        text.setOpaque(false);
        JLabel coupleLabel = new JLabel(
            "<html><div style='width:420px;'>"
            + escapeHtml(couple) + "</div></html>");
        coupleLabel.setFont(UITheme.SUBHEADING_FONT);
        coupleLabel.setForeground(UITheme.TEXT_PRIMARY);
        JLabel detailsLabel = new JLabel(
            "<html><div style='width:420px;'>"
            + escapeHtml(details) + "</div></html>");
        detailsLabel.setFont(UITheme.SMALL_FONT);
        detailsLabel.setForeground(UITheme.TEXT_SECONDARY);
        text.add(coupleLabel);
        text.add(detailsLabel);
        row.add(text, BorderLayout.CENTER);
        return row;
    }

    private void refreshActivityList() {
        activityList.removeAll();
        List<ActivityLog> logs = data.getActivityLogs();
        int displayed = Math.min(6, logs.size());

        for (int i = 0; i < displayed; i++) {
            ActivityLog log = logs.get(i);
            activityList.add(createActivityRow(log));
            if (i < displayed - 1) {
                activityList.add(createDivider());
            }
        }

        if (displayed == 0) {
            activityList.add(createEmptyState(
                "No activity yet. New bookings and updates will appear here."));
        }
        activityList.revalidate();
        activityList.repaint();
    }

    private JPanel createActivityRow(ActivityLog log) {
        JPanel row = new JPanel(new BorderLayout(0, 6));
        row.setOpaque(false);
        row.setBorder(BorderFactory.createEmptyBorder(10, 2, 10, 2));

        JLabel message = new JLabel(
            "<html><div style='width:320px;'>"
            + escapeHtml(log.getMessage())
            + "</div></html>");
        message.setFont(UITheme.BODY_FONT);
        message.setForeground(UITheme.TEXT_PRIMARY);

        JLabel timestamp = new JLabel(
            log.getTimestamp().format(ACTIVITY_TIME_FORMAT));
        timestamp.setFont(UITheme.SMALL_FONT);
        timestamp.setForeground(UITheme.TEXT_SECONDARY);

        row.add(message, BorderLayout.CENTER);
        row.add(timestamp, BorderLayout.SOUTH);
        return row;
    }

    private JPanel createDivider() {
        JPanel divider = new JPanel();
        divider.setBackground(UITheme.BACKGROUND);
        divider.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        divider.setPreferredSize(new Dimension(1, 1));
        return divider;
    }

    private JLabel createEmptyState(String text) {
        JLabel label = new JLabel(
            "<html><div style='width:340px; padding:16px 0;'>"
            + escapeHtml(text)
            + "</div></html>");
        label.setFont(UITheme.BODY_FONT);
        label.setForeground(UITheme.TEXT_SECONDARY);
        return label;
    }

    private WeddingPackage findPackage(String packageId) {
        for (WeddingPackage weddingPackage : data.getPackages()) {
            if (weddingPackage.getPackageId().equalsIgnoreCase(packageId)) {
                return weddingPackage;
            }
        }
        return null;
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;");
    }

    private void showPage(String pageName) {
        if ("Customers".equals(pageName)) {
            customerPanel.refreshTable();
        }
        if ("Dashboard".equals(pageName)) {
            refreshDashboard();
        }
        cardLayout.show(mainContent, pageName);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            DataStore data = FileHandler.loadData();
            new DashboardFrame(data).setVisible(true);
        });
    }

    private static class DashboardContentPanel extends JPanel
            implements Scrollable {
        private static final long serialVersionUID = 1L;

        @Override
        public Dimension getPreferredScrollableViewportSize() {
            return getPreferredSize();
        }

        @Override
        public int getScrollableUnitIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return 24;
        }

        @Override
        public int getScrollableBlockIncrement(
                Rectangle visibleRect, int orientation, int direction) {
            return Math.max(24, visibleRect.height - 24);
        }

        @Override
        public boolean getScrollableTracksViewportWidth() {
            return true;
        }

        @Override
        public boolean getScrollableTracksViewportHeight() {
            return false;
        }
    }
}
