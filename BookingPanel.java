
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.Window;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.border.EmptyBorder;

import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.DefaultListCellRenderer;

public class BookingPanel extends JPanel {

    private DataStore data;
    private BookingManager bookingManager;

    private JTable bookingTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    private JButton rescheduleButton;
    private JButton cancelButton;
    private JButton deleteButton;

    public BookingPanel(DataStore data) {

        this.data = data;

        PackageManager packageManager =
            new PackageManager(data, new Scanner(System.in));

        bookingManager = new BookingManager(data, packageManager);

        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(
                30, 30, 30, 30
            )
        );

        // ==========================================
        // HEADING
        // ==========================================

        JPanel headingText = new JPanel(
            new GridLayout(2, 1, 0, 7)
        );

        headingText.setOpaque(false);

        JLabel title = new JLabel("Bookings");

        title.setFont(UITheme.TITLE_FONT);
        title.setForeground(UITheme.DEEP_PLUM);

        JLabel subtitle = new JLabel(
            "View and manage wedding reservations."
        );

        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);

        headingText.add(title);
        headingText.add(subtitle);

        // ==========================================
        // ADD BOOKING BUTTON
        // ==========================================

        JButton addButton = createStyledButton(
            "+ Add Booking",
            UITheme.DEEP_PLUM,
            UITheme.WHITE,
            UITheme.CHAMPAGNE
        );

        addButton.addActionListener(
            e -> addBooking()
        );

        JPanel headingPanel = new JPanel(
            new BorderLayout()
        );

        headingPanel.setOpaque(false);

        headingPanel.add(
            headingText,
            BorderLayout.WEST
        );

        headingPanel.add(
            addButton,
            BorderLayout.EAST
        );

        // ==========================================
        // SEARCH PANEL
        // ==========================================

        JPanel searchPanel = new JPanel(
            new FlowLayout(
                FlowLayout.LEFT,
                12,
                5
            )
        );

        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel(
            "Search Booking ID:"
        );

        searchLabel.setFont(
            UITheme.SUBHEADING_FONT
        );

        searchLabel.setForeground(
            UITheme.TEXT_PRIMARY
        );

        searchField = new JTextField(22);

        UITheme.styleTextField(searchField);

        searchField.setPreferredSize(
            new Dimension(300, 43)
        );

        // SEARCH BUTTON
        JButton searchButton = createStyledButton(
            "Search",
            UITheme.DEEP_PLUM,
            UITheme.WHITE,
            UITheme.CHAMPAGNE
        );

        searchButton.addActionListener(
            e -> searchBookings()
        );

        searchField.addActionListener(
            e -> searchBookings()
        );

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // AUTOMATIC SEARCH WHEN TEXT CHANGES
        searchField.getDocument().addDocumentListener(
            new DocumentListener() {

                @Override
                public void insertUpdate(DocumentEvent e) {
                    filterBookings();
                }

                @Override
                public void removeUpdate(DocumentEvent e) {
                    filterBookings();
                }

                @Override
                public void changedUpdate(DocumentEvent e) {
                    filterBookings();
                }
            }
        );

        // TOP PANEL
        JPanel topPanel = new JPanel(
            new BorderLayout(0, 20)
        );

        topPanel.setOpaque(false);

        topPanel.add(
            headingPanel,
            BorderLayout.NORTH
        );

        topPanel.add(
            searchPanel,
            BorderLayout.SOUTH
        );

        // ==========================================
        // BOOKING TABLE
        // ==========================================

        String[] columns = {
            "Booking ID",
            "Customer Names",
            "Package ID",
            "Wedding Date",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        bookingTable = new JTable(tableModel);

        bookingTable.setFont(UITheme.BODY_FONT);
        bookingTable.setForeground(UITheme.TEXT_PRIMARY);
        bookingTable.setBackground(Color.WHITE);

        bookingTable.setRowHeight(42);

        bookingTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        bookingTable.setShowVerticalLines(false);
        bookingTable.setShowHorizontalLines(true);

        bookingTable.setGridColor(UITheme.BORDER);

        bookingTable.setIntercellSpacing(
            new Dimension(0, 1)
        );

        bookingTable.setFillsViewportHeight(true);

        bookingTable.setSelectionBackground(
            UITheme.LIGHT_LAVENDER
        );

        bookingTable.setSelectionForeground(
            UITheme.DEEP_PLUM
        );

        // TABLE HEADER
        bookingTable.getTableHeader().setFont(
            UITheme.SUBHEADING_FONT
        );

        bookingTable.getTableHeader().setBackground(
            UITheme.LIGHT_LAVENDER
        );

        bookingTable.getTableHeader().setForeground(
            UITheme.DEEP_PLUM
        );

        bookingTable.getTableHeader().setPreferredSize(
            new Dimension(0, 42)
        );

        bookingTable.getTableHeader().setReorderingAllowed(
            false
        );

        bookingTable.getTableHeader().setOpaque(true);

        // ALTERNATING ROW COLORS
        bookingTable.setDefaultRenderer(
            Object.class,
            new DefaultTableCellRenderer() {

                @Override
                public Component getTableCellRendererComponent(
                        JTable table,
                        Object value,
                        boolean isSelected,
                        boolean hasFocus,
                        int row,
                        int column) {

                    Component component =
                        super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column
                        );

                    if (isSelected) {

                        component.setBackground(
                            UITheme.LIGHT_LAVENDER
                        );

                        component.setForeground(
                            UITheme.DEEP_PLUM
                        );

                    } else {

                        component.setBackground(
                            row % 2 == 0
                                ? Color.WHITE
                                : UITheme.TABLE_ALT
                        );

                        component.setForeground(
                            UITheme.TEXT_PRIMARY
                        );
                    }

                    setBorder(
                        BorderFactory.createEmptyBorder(
                            0, 10, 0, 10
                        )
                    );

                    return component;
                }
            }
        );

        JScrollPane scrollPane = new JScrollPane(
            bookingTable
        );

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                UITheme.BORDER
            )
        );

        scrollPane.getViewport().setBackground(
            Color.WHITE
        );

        // ==========================================
        // BOOKING ACTION BUTTONS
        // ==========================================

        JPanel buttonPanel = new JPanel(
            new FlowLayout(
                FlowLayout.RIGHT,
                10,
                5
            )
        );

        buttonPanel.setOpaque(false);

        rescheduleButton = UITheme.secondaryButton(
            "Reschedule"
        );

        cancelButton = UITheme.secondaryButton(
            "Cancel Booking"
        );

        deleteButton = UITheme.secondaryButton(
            "Delete Booking"
        );

        rescheduleButton.addActionListener(
            e -> rescheduleBooking()
        );

        cancelButton.addActionListener(
            e -> cancelBooking()
        );

        deleteButton.addActionListener(
            e -> deleteBooking()
        );

        buttonPanel.add(rescheduleButton);
        buttonPanel.add(cancelButton);
        buttonPanel.add(deleteButton);

        // HIDE ACTION BUTTONS UNTIL A ROW IS SELECTED
        setActionButtonsVisible(false);

        bookingTable.getSelectionModel().addListSelectionListener(
            e -> {

                if (!e.getValueIsAdjusting()) {

                    boolean hasSelection =
                        bookingTable.getSelectedRow() != -1;

                    setActionButtonsVisible(hasSelection);
                }
            }
        );

        // ==========================================
        // DOUBLE-CLICK TO VIEW BOOKING DETAILS
        // ==========================================

        bookingTable.addMouseListener(
            new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {

                    if (e.getClickCount() == 2
                            && SwingUtilities.isLeftMouseButton(e)) {

                        int row = bookingTable.rowAtPoint(
                            e.getPoint()
                        );

                        if (row != -1) {

                            bookingTable.setRowSelectionInterval(
                                row,
                                row
                            );

                            viewBooking();
                        }
                    }
                }
            }
        );

        // ==========================================
        // MAIN LAYOUT
        // ==========================================

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    // ==========================================
    // CREATE STYLED BUTTON
    // ==========================================

    private JButton createStyledButton(
            String text,
            Color background,
            Color foreground,
            Color borderColor) {

        JButton button = new JButton(text);

        button.setUI(new BasicButtonUI());
        UITheme.setActionButtonSize(button);

        button.setFont(UITheme.SUBHEADING_FONT);
        button.setForeground(foreground);
        button.setBackground(background);

        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    borderColor,
                    2
                ),
                BorderFactory.createEmptyBorder(
                    9, 18, 9, 18
                )
            )
        );

        return button;
    }

    // ==========================================
    // SHOW / HIDE ACTION BUTTONS
    // ==========================================

    private void setActionButtonsVisible(boolean visible) {

        rescheduleButton.setVisible(visible);
        cancelButton.setVisible(visible);
        deleteButton.setVisible(visible);

        revalidate();
        repaint();
    }

    // ==========================================
    // ADD BOOKING
    // ==========================================

    private void addBooking() {

        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
            owner,
            "New Wedding Booking",
            Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setLayout(new BorderLayout());

        dialog.getContentPane().setBackground(
            UITheme.BACKGROUND
        );

        // HEADER
        JPanel headerPanel = new JPanel(
            new BorderLayout()
        );

        headerPanel.setBackground(
            UITheme.DEEP_PLUM
        );

        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                22, 28, 22, 28
            )
        );

        JLabel headerTitle = new JLabel(
            "Create New Booking"
        );

        headerTitle.setFont(UITheme.TITLE_FONT);
        headerTitle.setForeground(Color.WHITE);

        JLabel headerSubtitle = new JLabel(
            "Enter the customer's wedding preferences and reservation details."
        );

        headerSubtitle.setFont(UITheme.BODY_FONT);
        headerSubtitle.setForeground(UITheme.LIGHT_LAVENDER);

        JPanel headerText = new JPanel(
            new GridLayout(2, 1, 0, 8)
        );

        headerText.setOpaque(false);

        headerText.add(headerTitle);
        headerText.add(headerSubtitle);

        headerPanel.add(
            headerText,
            BorderLayout.CENTER
        );

        // FORM FIELDS
        JTextField brideField = createBookingField();
        JTextField groomField = createBookingField();
        JTextField contactField = createBookingField();
        JTextField emailField = createBookingField();
        JTextField budgetField = createBookingField();
        JTextField guestsField = createBookingField();
        JTextField dateField = createBookingField();

        // DATE FIELD
        dateField.setEditable(false);
        dateField.setFocusable(false);

        dateField.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        dateField.setToolTipText(
            "Click to select a wedding date"
        );

        dateField.addMouseListener(
            new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {
                    showDatePicker(dateField);
                }
            }
        );

        // FORM PANEL
        JPanel formPanel = new JPanel(
            new GridBagLayout()
        );

        formPanel.setBackground(UITheme.WHITE);

        formPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.BORDER
                ),
                BorderFactory.createEmptyBorder(
                    20, 25, 20, 25
                )
            )
        );

        addFormRow(formPanel, 0, "Bride's Full Name:", brideField);
        addFormRow(formPanel, 1, "Groom's Full Name:", groomField);
        addFormRow(formPanel, 2, "Contact Number:", contactField);
        addFormRow(formPanel, 3, "Email Address:", emailField);
        addFormRow(formPanel, 4, "Estimated Budget (PHP):", budgetField);
        addFormRow(formPanel, 5, "Expected Guests:", guestsField);
        addFormRow(formPanel, 6, "Wedding Date (YYYY-MM-DD):", dateField);

        JLabel noteLabel = new JLabel(
            "Wedding package location is fixed to "
            + RecommendationService.DEFAULT_LOCATION + "."
        );

        noteLabel.setFont(UITheme.SMALL_FONT);
        noteLabel.setForeground(UITheme.TEXT_SECONDARY);

        JPanel formContainer = new JPanel(
            new BorderLayout(0, 12)
        );

        formContainer.setOpaque(false);

        formContainer.setBorder(
            BorderFactory.createEmptyBorder(
                20, 25, 15, 25
            )
        );

        formContainer.add(
            formPanel,
            BorderLayout.CENTER
        );

        formContainer.add(
            noteLabel,
            BorderLayout.SOUTH
        );

        JScrollPane formScrollPane = new JScrollPane(
            formContainer
        );

        formScrollPane.setBorder(null);

        formScrollPane.getViewport().setBackground(
            UITheme.BACKGROUND
        );

        formScrollPane.getVerticalScrollBar().setUnitIncrement(
            16
        );

        // BOTTOM BUTTONS
        JPanel buttonPanel = new JPanel(
            new FlowLayout(
                FlowLayout.RIGHT,
                12,
                15
            )
        );

        buttonPanel.setBackground(
            UITheme.BACKGROUND
        );

        buttonPanel.setBorder(
            BorderFactory.createEmptyBorder(
                0, 20, 0, 20
            )
        );

        JButton cancelDialogButton = UITheme.secondaryButton(
            "Cancel"
        );

        JButton findButton = UITheme.primaryButton(
            "Find Packages"
        );
        findButton.setUI(new BasicButtonUI());
        findButton.setForeground(UITheme.WHITE);
        findButton.setBackground(UITheme.DEEP_PLUM);
        findButton.setOpaque(true);
        findButton.setContentAreaFilled(true);
        findButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 2, true),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)));

        cancelDialogButton.addActionListener(
            e -> dialog.dispose()
        );

        findButton.addActionListener(e -> {

            String bride = brideField.getText().trim();
            String groom = groomField.getText().trim();
            String contact = contactField.getText().trim();
            String email = emailField.getText().trim();

            if (bride.isEmpty() || groom.isEmpty()
                    || contact.isEmpty() || email.isEmpty()
                    || budgetField.getText().trim().isEmpty()
                    || guestsField.getText().trim().isEmpty()
                    || dateField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "Please complete all fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (!InputValidator.isValidPhoneNumber(contact)) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "Invalid number. Please try again.",
                    "Invalid Contact Number",
                    JOptionPane.WARNING_MESSAGE
                );

                contactField.requestFocus();
                return;
            }

            if (!InputValidator.isValidGmail(email)) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "Invalid Gmail. Please try again.",
                    "Invalid Email Address",
                    JOptionPane.WARNING_MESSAGE
                );

                emailField.requestFocus();
                return;
            }

            double budget;
            int guests;
            LocalDate date;

            try {

                budget = Double.parseDouble(
                    budgetField.getText().trim()
                );

                guests = Integer.parseInt(
                    guestsField.getText().trim()
                );

                date = LocalDate.parse(
                    dateField.getText().trim()
                );

                if (!Double.isFinite(budget)
                        || budget < 0 || guests < 1) {

                    throw new NumberFormatException();
                }

                if (date.isBefore(LocalDate.now())) {

                    JOptionPane.showMessageDialog(
                        dialog,
                        "Past dates cannot be selected for a wedding booking.",
                        "Invalid Wedding Date",
                        JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "Please enter a valid budget and guest count.",
                    "Invalid Information",
                    JOptionPane.ERROR_MESSAGE
                );

                return;

            } catch (DateTimeParseException ex) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "Invalid wedding date.\nUse YYYY-MM-DD.",
                    "Invalid Date",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            ArrayList<WeddingPackage> suggestions =
                bookingManager.getRecommendedPackages(
                    budget,
                    guests
                );

            if (suggestions.isEmpty()) {

                JOptionPane.showMessageDialog(
                    dialog,
                    "No wedding packages are available in "
                    + RecommendationService.DEFAULT_LOCATION + ".",
                    "No Matching Packages",
                    JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            dialog.dispose();

            selectPackageAndCreateBooking(
                bride,
                groom,
                contact,
                email,
                budget,
                guests,
                date,
                suggestions
            );
        });

        buttonPanel.add(cancelDialogButton);
        buttonPanel.add(findButton);

        dialog.add(headerPanel, BorderLayout.NORTH);
        dialog.add(formScrollPane, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);

        dialog.setSize(750, 680);
        dialog.setMinimumSize(
            new Dimension(650, 580)
        );

        dialog.setResizable(true);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ==========================================
    // CALENDAR DATE PICKER
    // ==========================================

    private void showDatePicker(JTextField dateField) {

        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog calendarDialog = new JDialog(
            owner,
            "Select Wedding Date",
            Dialog.ModalityType.APPLICATION_MODAL
        );

        calendarDialog.setLayout(
            new BorderLayout(10, 10)
        );

        calendarDialog.getContentPane().setBackground(
            UITheme.BACKGROUND
        );

        LocalDate today = LocalDate.now();

        LocalDate[] selectedDate = {today};

        if (!dateField.getText().trim().isEmpty()) {

            try {

                selectedDate[0] = LocalDate.parse(
                    dateField.getText().trim()
                );

            } catch (DateTimeParseException ex) {

                selectedDate[0] = today;
            }
        }

        JPanel selectionPanel = new JPanel(
            new FlowLayout(
                FlowLayout.CENTER,
                10,
                15
            )
        );

        selectionPanel.setBackground(
            UITheme.LIGHT_LAVENDER
        );

        String[] months = new String[12];

        for (int i = 0; i < 12; i++) {

            months[i] = Month.of(i + 1).getDisplayName(
                TextStyle.FULL,
                Locale.ENGLISH
            );
        }

        JComboBox<String> monthComboBox =
            new JComboBox<>(months);

        styleCalendarCombo(monthComboBox, new Dimension(150, 38));
        monthComboBox.setSelectedIndex(
            selectedDate[0].getMonthValue() - 1
        );

        Integer[] years = new Integer[11];

        for (int i = 0; i < years.length; i++) {
            years[i] = today.getYear() + i;
        }

        JComboBox<Integer> yearComboBox =
            new JComboBox<>(years);

        styleCalendarCombo(yearComboBox, new Dimension(105, 38));
        yearComboBox.setSelectedItem(
            selectedDate[0].getYear()
        );

        selectionPanel.add(monthComboBox);
        selectionPanel.add(yearComboBox);

        JPanel calendarPanel = new JPanel(
            new GridLayout(0, 7, 5, 5)
        );

        calendarPanel.setBackground(UITheme.WHITE);

        calendarPanel.setBorder(
            BorderFactory.createEmptyBorder(
                15, 15, 15, 15
            )
        );

        Runnable updateCalendar = () -> {

            calendarPanel.removeAll();

            String[] weekdays = {
                "Mon", "Tue", "Wed", "Thu",
                "Fri", "Sat", "Sun"
            };

            for (String weekday : weekdays) {

                JLabel label = new JLabel(
                    weekday,
                    JLabel.CENTER
                );

                label.setFont(
                    UITheme.SUBHEADING_FONT
                );

                label.setForeground(
                    UITheme.DEEP_PLUM
                );

                calendarPanel.add(label);
            }

            int month = monthComboBox.getSelectedIndex() + 1;

            int year = (Integer) yearComboBox.getSelectedItem();

            YearMonth yearMonth = YearMonth.of(year, month);

            LocalDate firstDay = yearMonth.atDay(1);

            int startingDay =
                firstDay.getDayOfWeek().getValue() - 1;

            for (int i = 0; i < startingDay; i++) {
                calendarPanel.add(new JLabel(""));
            }

            for (int day = 1;
                    day <= yearMonth.lengthOfMonth();
                    day++) {

                final LocalDate date = yearMonth.atDay(day);
                boolean booked = !bookingManager.isDateAvailable(date, null);

                JButton dayButton = new JButton(
                    String.valueOf(day)
                );
                dayButton.setUI(new BasicButtonUI());

                dayButton.setFont(UITheme.BODY_FONT);

                dayButton.setForeground(
                    UITheme.DEEP_PLUM
                );

                dayButton.setBackground(
                    booked ? UITheme.CHAMPAGNE : UITheme.LIGHT_LAVENDER
                );
                dayButton.setOpaque(true);
                dayButton.setContentAreaFilled(true);

                dayButton.setFocusPainted(false);

                dayButton.setBorder(
                    BorderFactory.createLineBorder(
                        UITheme.BORDER
                    )
                );

                if (booked) {
                    dayButton.setEnabled(false);
                    dayButton.setForeground(UITheme.DEEP_PLUM);
                    dayButton.setToolTipText("Already booked - unavailable");
                } else if (date.isBefore(today)) {
                    dayButton.setEnabled(false);
                    dayButton.setToolTipText("Past dates are unavailable");
                }

                if (!booked && date.equals(selectedDate[0])) {
                    dayButton.setBackground(
                        UITheme.CHAMPAGNE
                    );
                }

                if (!booked && !date.isBefore(today)) {
                    dayButton.addActionListener(e -> {

                        selectedDate[0] = date;

                        dateField.setText(
                            date.toString()
                        );

                        calendarDialog.dispose();
                    });
                }

                calendarPanel.add(dayButton);
            }

            calendarPanel.revalidate();
            calendarPanel.repaint();
        };

        monthComboBox.addActionListener(
            e -> updateCalendar.run()
        );

        yearComboBox.addActionListener(
            e -> updateCalendar.run()
        );

        updateCalendar.run();

        JButton cancelButton = UITheme.secondaryButton(
            "Cancel"
        );

        cancelButton.addActionListener(
            e -> calendarDialog.dispose()
        );

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(
            UITheme.BACKGROUND
        );
        bottomPanel.setBorder(
            BorderFactory.createEmptyBorder(5, 12, 5, 12)
        );

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0));
        legend.setOpaque(false);
        JPanel bookedSwatch = new JPanel();
        bookedSwatch.setBackground(UITheme.CHAMPAGNE);
        bookedSwatch.setPreferredSize(new Dimension(16, 16));
        bookedSwatch.setBorder(
            BorderFactory.createLineBorder(UITheme.MUTED_PURPLE));
        JLabel bookedLabel = new JLabel("Booked - unavailable");
        bookedLabel.setFont(UITheme.SMALL_FONT);
        bookedLabel.setForeground(UITheme.TEXT_SECONDARY);
        legend.add(bookedSwatch);
        legend.add(bookedLabel);
        bottomPanel.add(legend, BorderLayout.WEST);
        JPanel cancelPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 3)
        );
        cancelPanel.setOpaque(false);
        cancelPanel.add(cancelButton);
        bottomPanel.add(cancelPanel, BorderLayout.EAST);

        calendarDialog.add(
            selectionPanel,
            BorderLayout.NORTH
        );

        calendarDialog.add(
            calendarPanel,
            BorderLayout.CENTER
        );

        calendarDialog.add(
            bottomPanel,
            BorderLayout.SOUTH
        );

        calendarDialog.setSize(420, 440);
        calendarDialog.setResizable(false);
        calendarDialog.setLocationRelativeTo(this);
        calendarDialog.setVisible(true);
    }

    private void styleCalendarCombo(
            JComboBox<?> comboBox,
            Dimension preferredSize) {
        comboBox.setUI(new BasicComboBoxUI());
        comboBox.setFont(UITheme.SUBHEADING_FONT);
        comboBox.setForeground(UITheme.DEEP_PLUM);
        comboBox.setBackground(UITheme.WHITE);
        comboBox.setOpaque(true);
        comboBox.setFocusable(false);
        comboBox.setPreferredSize(preferredSize);
        comboBox.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 1),
            BorderFactory.createEmptyBorder(3, 8, 3, 6)));
        comboBox.setRenderer(new DefaultListCellRenderer() {
            private static final long serialVersionUID = 1L;

            @Override
            public Component getListCellRendererComponent(
                    javax.swing.JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus);
                label.setFont(UITheme.SUBHEADING_FONT);
                label.setBorder(BorderFactory.createEmptyBorder(5, 8, 5, 8));
                label.setForeground(
                    isSelected ? UITheme.WHITE : UITheme.DEEP_PLUM);
                label.setBackground(
                    isSelected ? UITheme.DEEP_PLUM : UITheme.WHITE);
                return label;
            }
        });
    }

    // ==========================================
    // BOOKING FORM STYLING
    // ==========================================

    private JTextField createBookingField() {

        JTextField field = new JTextField();

        field.setFont(UITheme.BODY_FONT);
        field.setForeground(UITheme.DEEP_PLUM);
        field.setBackground(Color.WHITE);
        field.setCaretColor(UITheme.DEEP_PLUM);

        field.setPreferredSize(
            new Dimension(350, 38)
        );

        field.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.BORDER
                ),
                BorderFactory.createEmptyBorder(
                    5, 10, 5, 10
                )
            )
        );

        return field;
    }

    private void addFormRow(
            JPanel panel,
            int row,
            String labelText,
            JTextField field) {

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = row;

        gbc.insets = new Insets(
            10, 5, 10, 15
        );

        gbc.anchor = GridBagConstraints.WEST;

        JLabel label = new JLabel(labelText);

        label.setFont(
            UITheme.SUBHEADING_FONT
        );

        label.setForeground(
            UITheme.DEEP_PLUM
        );

        gbc.gridx = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;

        panel.add(label, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        panel.add(field, gbc);
    }

    // ==========================================
    // GET PACKAGE BUDGET CATEGORY
    // ==========================================

    private String getBudgetStatus(
            double packagePrice,
            double budget) {

        if (packagePrice <= budget) {

            return "Within Budget";

        } else if (packagePrice <= budget * 1.15) {

            return "Slightly Above Budget";

        } else {

            return "Stretch Option";
        }
    }

    // ==========================================
    // SELECT PACKAGE AND CREATE BOOKING
    // ==========================================

    private void selectPackageAndCreateBooking(
            String bride,
            String groom,
            String contact,
            String email,
            double budget,
            int guests,
            LocalDate date,
            ArrayList<WeddingPackage> suggestions) {

        String[] packageChoices =
            new String[suggestions.size()];

        for (int i = 0; i < suggestions.size(); i++) {

            WeddingPackage p = suggestions.get(i);

            String budgetStatus = getBudgetStatus(
                p.getPrice(),
                budget
            );

            packageChoices[i] =
                p.getPackageId()
                + " - " + p.getPackageName()
                + " | PHP " + String.format("%,.2f", p.getPrice())
                + " | " + budgetStatus
                + " | " + p.getMinGuests()
                + "-" + p.getMaxGuests() + " guests";
        }

        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog selectionDialog = new JDialog(
            owner,
            "Recommended Wedding Packages",
            Dialog.ModalityType.APPLICATION_MODAL
        );
        selectionDialog.setLayout(new BorderLayout());
        selectionDialog.getContentPane().setBackground(UITheme.BACKGROUND);

        JPanel selectionHeader = new JPanel(new BorderLayout(0, 6));
        selectionHeader.setBackground(UITheme.DEEP_PLUM);
        selectionHeader.setBorder(
            BorderFactory.createEmptyBorder(18, 22, 18, 22)
        );
        JLabel selectionTitle = new JLabel("Choose a wedding package");
        selectionTitle.setFont(UITheme.HEADING_FONT);
        selectionTitle.setForeground(UITheme.WHITE);
        JLabel selectionSubtitle = new JLabel(
            "Review the price and guest capacity before continuing.");
        selectionSubtitle.setFont(UITheme.BODY_FONT);
        selectionSubtitle.setForeground(UITheme.LIGHT_LAVENDER);
        JPanel selectionHeaderText = new JPanel(new GridLayout(2, 1, 0, 5));
        selectionHeaderText.setOpaque(false);
        selectionHeaderText.add(selectionTitle);
        selectionHeaderText.add(selectionSubtitle);
        selectionHeader.add(selectionHeaderText, BorderLayout.CENTER);

        JPanel selectionContent = new JPanel(new BorderLayout(0, 14));
        selectionContent.setBackground(UITheme.BACKGROUND);
        selectionContent.setBorder(
            BorderFactory.createEmptyBorder(18, 22, 12, 22)
        );

        JPanel choicePanel = new JPanel(new BorderLayout(0, 7));
        choicePanel.setOpaque(false);
        JLabel choiceLabel = new JLabel("Available recommendations");
        choiceLabel.setFont(UITheme.SUBHEADING_FONT);
        choiceLabel.setForeground(UITheme.DEEP_PLUM);
        JComboBox<String> packageComboBox =
            new JComboBox<>(packageChoices);
        packageComboBox.setFont(UITheme.BODY_FONT);
        packageComboBox.setForeground(UITheme.DEEP_PLUM);
        packageComboBox.setBackground(UITheme.WHITE);
        packageComboBox.setMaximumRowCount(8);
        packageComboBox.setPreferredSize(new Dimension(580, 38));
        choicePanel.add(choiceLabel, BorderLayout.NORTH);
        choicePanel.add(packageComboBox, BorderLayout.CENTER);

        JPanel packageDetailsPanel = new JPanel(new GridLayout(2, 2, 10, 8));
        packageDetailsPanel.setBackground(UITheme.WHITE);
        packageDetailsPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)
            )
        );
        JLabel priceValue = new JLabel();
        JLabel budgetValue = new JLabel();
        JLabel capacityValue = new JLabel();
        JLabel locationValue = new JLabel();
        JLabel[] detailValues = {
            priceValue, budgetValue, capacityValue, locationValue
        };
        String[] detailTitles = {
            "PACKAGE PRICE", "YOUR BUDGET", "GUEST CAPACITY", "LOCATION"
        };
        for (int i = 0; i < detailValues.length; i++) {
            JPanel detail = new JPanel(new GridLayout(2, 1, 0, 4));
            detail.setOpaque(false);
            JLabel detailTitle = new JLabel(detailTitles[i]);
            detailTitle.setFont(UITheme.SMALL_FONT);
            detailTitle.setForeground(UITheme.TEXT_SECONDARY);
            detailValues[i].setFont(UITheme.SUBHEADING_FONT);
            detailValues[i].setForeground(UITheme.DEEP_PLUM);
            detail.add(detailTitle);
            detail.add(detailValues[i]);
            packageDetailsPanel.add(detail);
        }

        JLabel warningLabel = new JLabel();
        warningLabel.setFont(UITheme.BODY_FONT);
        warningLabel.setOpaque(true);
        warningLabel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                new EmptyBorder(10, 12, 10, 12)
            )
        );

        JPanel previewPanel = new JPanel(new BorderLayout(0, 10));
        previewPanel.setOpaque(false);
        previewPanel.add(packageDetailsPanel, BorderLayout.NORTH);
        previewPanel.add(warningLabel, BorderLayout.CENTER);

        Runnable updatePackagePreview = () -> {
            int index = packageComboBox.getSelectedIndex();
            if (index < 0 || index >= suggestions.size()) {
                return;
            }

            WeddingPackage selected = suggestions.get(index);
            boolean overBudget = selected.getPrice() > budget;
            boolean capacityMismatch =
                guests < selected.getMinGuests() ||
                guests > selected.getMaxGuests();

            priceValue.setText(
                "PHP " + String.format("%,.2f", selected.getPrice()));
            budgetValue.setText(
                "PHP " + String.format("%,.2f", budget));
            capacityValue.setText(
                selected.getMinGuests() + " - "
                + selected.getMaxGuests() + " guests");
            locationValue.setText(selected.getLocation());

            if (overBudget || capacityMismatch) {
                StringBuilder warning = new StringBuilder(
                    "<html><div style='width:520px;'><b>PACKAGE MISMATCH</b><br>");
                if (overBudget) {
                    warning.append("<b>BUDGET EXCEEDED:</b> Package costs PHP ")
                        .append(String.format(
                            "%,.2f", selected.getPrice() - budget))
                        .append(" more than the customer's budget.<br>");
                }
                if (guests > selected.getMaxGuests()) {
                    warning.append("<b>MAX PAX SHORTFALL:</b> Requested ")
                        .append(guests)
                        .append(" pax, but this package allows ")
                        .append(selected.getMaxGuests())
                        .append(" pax; it is short by ")
                        .append(guests - selected.getMaxGuests())
                        .append(" pax.<br>");
                } else if (guests < selected.getMinGuests()) {
                    warning.append("<b>GUEST MINIMUM MISMATCH:</b> Requested ")
                        .append(guests)
                        .append(" pax, but this package starts at ")
                        .append(selected.getMinGuests())
                        .append(" pax (")
                        .append(selected.getMinGuests() - guests)
                        .append(" pax below the minimum).<br>");
                }
                warning.append(
                    "Confirm the customer accepts these differences.</div></html>");
                warningLabel.setText(warning.toString());
                warningLabel.setForeground(UITheme.DANGER);
                warningLabel.setBackground(new Color(255, 239, 241));
                warningLabel.setBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UITheme.DANGER),
                        new EmptyBorder(10, 12, 10, 12)
                    )
                );
            } else {
                warningLabel.setText(
                    "<html>This package matches the budget and guest count.</html>");
                warningLabel.setForeground(UITheme.SUCCESS);
                warningLabel.setBackground(new Color(239, 247, 241));
                warningLabel.setBorder(
                    BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(UITheme.SUCCESS),
                        new EmptyBorder(10, 12, 10, 12)
                    )
                );
            }
        };
        packageComboBox.addActionListener(
            event -> updatePackagePreview.run());
        updatePackagePreview.run();

        selectionContent.add(choicePanel, BorderLayout.NORTH);
        selectionContent.add(previewPanel, BorderLayout.CENTER);

        JPanel selectionButtons = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 12)
        );
        selectionButtons.setBackground(UITheme.BACKGROUND);
        selectionButtons.setBorder(
            BorderFactory.createEmptyBorder(0, 18, 8, 18)
        );
        JButton cancelSelection = UITheme.secondaryButton("Cancel");
        JButton continueSelection = UITheme.primaryButton("Continue");
        selectionButtons.add(cancelSelection);
        selectionButtons.add(continueSelection);

        final WeddingPackage[] chosenPackage = new WeddingPackage[1];
        cancelSelection.addActionListener(
            event -> selectionDialog.dispose());
        continueSelection.addActionListener(event -> {
            int index = packageComboBox.getSelectedIndex();
            if (index >= 0 && index < suggestions.size()) {
                chosenPackage[0] = suggestions.get(index);
                selectionDialog.dispose();
            }
        });

        selectionDialog.add(selectionHeader, BorderLayout.NORTH);
        selectionDialog.add(selectionContent, BorderLayout.CENTER);
        selectionDialog.add(selectionButtons, BorderLayout.SOUTH);
        selectionDialog.setSize(700, 420);
        selectionDialog.setMinimumSize(new Dimension(640, 390));
        selectionDialog.setResizable(true);
        selectionDialog.setLocationRelativeTo(this);
        selectionDialog.setVisible(true);

        WeddingPackage selectedPackage = chosenPackage[0];
        if (selectedPackage == null) {
            return;
        }

        String budgetStatus = getBudgetStatus(
            selectedPackage.getPrice(),
            budget
        );

        if (!showBookingConfirmation(
                selectedPackage, budget, guests, date, budgetStatus)) {
            return;
        }

        Customer customer = new Customer(
            bride,
            groom,
            contact,
            email,
            RecommendationService.DEFAULT_LOCATION,
            budget,
            guests
        );

        Booking booking =
            bookingManager.createBookingForCustomer(
                customer,
                selectedPackage.getPackageId(),
                date
            );

        if (booking == null) {

            JOptionPane.showMessageDialog(
                this,
                "Unable to create booking.\n"
                + "The package may no longer be eligible or the date is unavailable.",
                "Booking Failed",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        refreshTable();

        JOptionPane.showMessageDialog(
            this,
            "Booking created successfully!\n\n"
            + "Booking ID: " + booking.getBookingId()
            + "\nWedding Date: " + booking.getWeddingDate(),
            "Booking Successful",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    private boolean showBookingConfirmation(
            WeddingPackage weddingPackage,
            double budget,
            int guests,
            LocalDate date,
            String budgetStatus) {
        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog(
            owner,
            "Confirm Wedding Booking",
            Dialog.ModalityType.APPLICATION_MODAL
        );
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(UITheme.BACKGROUND);

        JPanel header = new JPanel(new BorderLayout(0, 5));
        header.setBackground(UITheme.DEEP_PLUM);
        header.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));
        JLabel title = new JLabel("Review booking details");
        title.setFont(UITheme.HEADING_FONT);
        title.setForeground(UITheme.WHITE);
        JLabel subtitle = new JLabel(
            "Check the package details and any warnings before confirming.");
        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.LIGHT_LAVENDER);
        JPanel headerText = new JPanel(new GridLayout(2, 1, 0, 5));
        headerText.setOpaque(false);
        headerText.add(title);
        headerText.add(subtitle);
        header.add(headerText, BorderLayout.CENTER);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(UITheme.BACKGROUND);
        content.setBorder(BorderFactory.createEmptyBorder(18, 22, 14, 22));

        JLabel packageTitle = new JLabel(weddingPackage.getPackageName());
        packageTitle.setFont(UITheme.HEADING_FONT);
        packageTitle.setForeground(UITheme.DEEP_PLUM);
        packageTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(packageTitle);

        JLabel packageId = new JLabel(
            "Package ID: " + weddingPackage.getPackageId());
        packageId.setFont(UITheme.BODY_FONT);
        packageId.setForeground(UITheme.TEXT_SECONDARY);
        packageId.setBorder(BorderFactory.createEmptyBorder(3, 0, 12, 0));
        packageId.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(packageId);

        JPanel details = new JPanel(new GridLayout(2, 2, 10, 10));
        details.setBackground(UITheme.BACKGROUND);
        details.setAlignmentX(Component.LEFT_ALIGNMENT);
        details.add(createConfirmationDetail(
            "PACKAGE PRICE",
            "PHP " + String.format("%,.2f", weddingPackage.getPrice())));
        details.add(createConfirmationDetail(
            "CUSTOMER BUDGET",
            "PHP " + String.format("%,.2f", budget)));
        details.add(createConfirmationDetail(
            "GUEST CAPACITY",
            weddingPackage.getMinGuests() + " - "
            + weddingPackage.getMaxGuests() + " guests"));
        details.add(createConfirmationDetail(
            "WEDDING DATE",
            date.toString()));
        content.add(details);

        boolean overBudget = weddingPackage.getPrice() > budget;
        boolean capacityMismatch =
            guests < weddingPackage.getMinGuests() ||
            guests > weddingPackage.getMaxGuests();

        if (overBudget || capacityMismatch) {
            JPanel warningPanel = new JPanel(new BorderLayout(0, 6));
            warningPanel.setBackground(new Color(255, 239, 241));
            warningPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.DANGER),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)));
            warningPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
            JLabel warningTitle = new JLabel("PLEASE REVIEW");
            warningTitle.setFont(UITheme.SUBHEADING_FONT);
            warningTitle.setForeground(UITheme.DANGER);
            warningPanel.add(warningTitle, BorderLayout.NORTH);

            StringBuilder warningText = new StringBuilder("<html>");
            if (overBudget) {
                warningText.append("<b>Budget exceeded:</b> PHP ")
                    .append(String.format(
                        "%,.2f", weddingPackage.getPrice() - budget))
                    .append(" over the customer's budget.<br>");
            }
            if (guests > weddingPackage.getMaxGuests()) {
                warningText.append("<b>Maximum capacity shortfall:</b> ")
                    .append(guests).append(" requested, ")
                    .append(weddingPackage.getMaxGuests())
                    .append(" supported (")
                    .append(guests - weddingPackage.getMaxGuests())
                    .append(" guests over capacity).");
            } else if (guests < weddingPackage.getMinGuests()) {
                warningText.append("<b>Below package minimum:</b> ")
                    .append(guests).append(" requested, package minimum is ")
                    .append(weddingPackage.getMinGuests()).append(".");
            }
            JLabel warning = new JLabel(warningText.append("</html>").toString());
            warning.setFont(UITheme.BODY_FONT);
            warning.setForeground(UITheme.DANGER);
            warningPanel.add(warning, BorderLayout.CENTER);
            content.add(javax.swing.Box.createVerticalStrut(12));
            content.add(warningPanel);
        }

        JLabel inclusionsTitle = new JLabel("Package inclusions");
        inclusionsTitle.setFont(UITheme.SUBHEADING_FONT);
        inclusionsTitle.setForeground(UITheme.DEEP_PLUM);
        inclusionsTitle.setBorder(BorderFactory.createEmptyBorder(14, 0, 5, 0));
        inclusionsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(inclusionsTitle);

        JTextArea inclusions = new JTextArea();
        inclusions.setText(String.join(
            "\n", weddingPackage.getInclusions().stream()
                .map(item -> "- " + item)
                .toArray(String[]::new)));
        inclusions.setFont(UITheme.BODY_FONT);
        inclusions.setForeground(UITheme.TEXT_PRIMARY);
        inclusions.setBackground(UITheme.WHITE);
        inclusions.setEditable(false);
        inclusions.setLineWrap(true);
        inclusions.setWrapStyleWord(true);
        inclusions.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        inclusions.setRows(Math.min(
            5, Math.max(2, weddingPackage.getInclusions().size())));
        inclusions.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(inclusions);

        JScrollPane contentScroll = new JScrollPane(content);
        contentScroll.setBorder(null);
        contentScroll.getViewport().setBackground(UITheme.BACKGROUND);
        contentScroll.getVerticalScrollBar().setUnitIncrement(14);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        buttons.setBackground(UITheme.BACKGROUND);
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 18, 6, 18));
        JButton cancel = UITheme.secondaryButton("Cancel");
        JButton confirm = UITheme.primaryButton("Confirm booking");
        buttons.add(cancel);
        buttons.add(confirm);

        final boolean[] confirmed = { false };
        cancel.addActionListener(event -> dialog.dispose());
        confirm.addActionListener(event -> {
            confirmed[0] = true;
            dialog.dispose();
        });

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(contentScroll, BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);
        dialog.setSize(680, 560);
        dialog.setMinimumSize(new Dimension(600, 460));
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        return confirmed[0];
    }

    private JPanel createConfirmationDetail(String label, String value) {
        JPanel card = new JPanel(new GridLayout(2, 1, 0, 5));
        card.setBackground(UITheme.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.BORDER),
            BorderFactory.createEmptyBorder(10, 12, 10, 12)));

        JLabel title = new JLabel(label);
        title.setFont(UITheme.SMALL_FONT);
        title.setForeground(UITheme.TEXT_SECONDARY);
        JLabel detail = new JLabel(value);
        detail.setFont(UITheme.SUBHEADING_FONT);
        detail.setForeground(UITheme.DEEP_PLUM);
        card.add(title);
        card.add(detail);
        return card;
    }

    // ==========================================
    // DISPLAY BOOKINGS
    // ==========================================

    private void refreshTable() {

        tableModel.setRowCount(0);

        String keyword = searchField.getText()
            .trim().toLowerCase();

        for (Booking booking :
                data.getBookings().values()) {

            if (booking.getBookingId()
                    .toLowerCase().contains(keyword)) {

                addBookingToTable(booking);
            }
        }

        bookingTable.clearSelection();
        setActionButtonsVisible(false);
    }

    private void addBookingToTable(Booking booking) {

        Customer customer = data.getCustomers().get(
            booking.getBookingId()
        );

        String customerNames = "Unknown Customer";

        if (customer != null) {

            customerNames = customer.getBride()
                + " / " + customer.getGroom();
        }

        Object[] row = {
            booking.getBookingId(),
            customerNames,
            booking.getPackageId(),
            booking.getWeddingDate(),
            booking.getStatus()
        };

        tableModel.addRow(row);
    }

    // ==========================================
    // SEARCH BOOKINGS
    // ==========================================

    private void filterBookings() {

        String keyword = searchField.getText()
            .trim().toLowerCase();

        tableModel.setRowCount(0);

        for (Booking booking :
                data.getBookings().values()) {

            boolean matches = booking.getBookingId()
                .toLowerCase().contains(keyword);

            if (matches) {
                addBookingToTable(booking);
            }
        }

        bookingTable.clearSelection();
        setActionButtonsVisible(false);
    }

    private void searchBookings() {

        filterBookings();

        if (tableModel.getRowCount() == 0
                && !searchField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No matching booking records found.",
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ==========================================
    // GET SELECTED BOOKING
    // ==========================================

    private Booking getSelectedBooking() {

        int selectedRow = bookingTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a booking first.",
                "No Booking Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

        int modelRow =
            bookingTable.convertRowIndexToModel(
                selectedRow
            );

        String bookingId = tableModel.getValueAt(
            modelRow,
            0
        ).toString();

        return data.getBookings().get(bookingId);
    }

    // ==========================================
    // VIEW BOOKING DETAILS
    // ==========================================

    private void viewBooking() {

        Booking booking = getSelectedBooking();

        if (booking == null) {
            return;
        }

        Customer customer = data.getCustomers().get(
            booking.getBookingId()
        );

        String customerName = "Unknown Customer";
        String contact = "N/A";
        String email = "N/A";
        String packageName = "Package no longer available";

        if (customer != null) {

            customerName = customer.getBride()
                + " / " + customer.getGroom();

            contact = customer.getContactNumber();
            email = customer.getEmail();
        }

        for (WeddingPackage weddingPackage :
                data.getPackages()) {

            if (weddingPackage.getPackageId().equals(
                    booking.getPackageId())) {

                packageName = weddingPackage.getPackageName();
                break;
            }
        }

        String status = booking.getStatus().toString();

        // CUSTOM DETAILS DIALOG
        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
            owner,
            "Booking Details",
            Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setLayout(new BorderLayout());

        dialog.getContentPane().setBackground(
            UITheme.BACKGROUND
        );

        // HEADER
        JPanel headerPanel = new JPanel(
            new BorderLayout()
        );

        headerPanel.setBackground(
            UITheme.DEEP_PLUM
        );

        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                22, 25, 22, 25
            )
        );

        JPanel headerText = new JPanel(
            new GridLayout(2, 1, 0, 6)
        );

        headerText.setOpaque(false);

        JLabel headerTitle = new JLabel(
            "Booking Information"
        );

        headerTitle.setFont(
            new Font("SansSerif", Font.BOLD, 23)
        );

        headerTitle.setForeground(
            Color.WHITE
        );

        JLabel bookingIdLabel = new JLabel(
            "BOOKING ID: " + booking.getBookingId()
        );

        bookingIdLabel.setFont(
            UITheme.SMALL_FONT
        );

        bookingIdLabel.setForeground(
            UITheme.CHAMPAGNE
        );

        headerText.add(headerTitle);
        headerText.add(bookingIdLabel);

        headerPanel.add(
            headerText,
            BorderLayout.WEST
        );

        // CONTENT
        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(
            new BoxLayout(
                contentPanel,
                BoxLayout.Y_AXIS
            )
        );

        contentPanel.setBackground(
            UITheme.BACKGROUND
        );

        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(
                22, 25, 22, 25
            )
        );

        JLabel customerTitle = new JLabel(
            customerName
        );

        customerTitle.setFont(
            new Font("SansSerif", Font.BOLD, 21)
        );

        customerTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        customerTitle.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(customerTitle);

        contentPanel.add(
            Box.createVerticalStrut(18)
        );

        // CUSTOMER INFORMATION
        contentPanel.add(
            createDetailsSection(
                "CUSTOMER INFORMATION",
                new String[][] {
                    {"Contact Number", contact},
                    {"Email Address", email}
                }
            )
        );

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // PACKAGE INFORMATION
        contentPanel.add(
            createDetailsSection(
                "PACKAGE INFORMATION",
                new String[][] {
                    {"Package ID", booking.getPackageId()},
                    {"Package Name", packageName}
                }
            )
        );

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // RESERVATION INFORMATION
        contentPanel.add(
            createDetailsSection(
                "RESERVATION INFORMATION",
                new String[][] {
                    {
                        "Wedding Date",
                        booking.getWeddingDate().toString()
                    },
                    {
                        "Booking Status",
                        status
                    }
                }
            )
        );

        JScrollPane contentScrollPane = new JScrollPane(
            contentPanel
        );

        contentScrollPane.setBorder(null);

        contentScrollPane.getViewport().setBackground(
            UITheme.BACKGROUND
        );

        contentScrollPane.getVerticalScrollBar().setUnitIncrement(
            15
        );

        // FOOTER
        JPanel footerPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        footerPanel.setBackground(
            UITheme.BACKGROUND
        );

        footerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                10, 25, 18, 25
            )
        );

        JButton closeButton = createStyledButton(
            "Close",
            UITheme.DEEP_PLUM,
            Color.WHITE,
            UITheme.CHAMPAGNE
        );

        closeButton.addActionListener(
            e -> dialog.dispose()
        );

        footerPanel.add(closeButton);

        dialog.add(
            headerPanel,
            BorderLayout.NORTH
        );

        dialog.add(
            contentScrollPane,
            BorderLayout.CENTER
        );

        dialog.add(
            footerPanel,
            BorderLayout.SOUTH
        );

        dialog.setSize(600, 570);
        dialog.setMinimumSize(
            new Dimension(520, 480)
        );

        dialog.setResizable(true);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // ==========================================
    // CREATE DETAILS SECTION
    // ==========================================

    private JPanel createDetailsSection(
            String title,
            String[][] details) {

        JPanel section = new JPanel(
            new BorderLayout(0, 13)
        );

        section.setBackground(
            Color.WHITE
        );

        section.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.BORDER
                ),
                BorderFactory.createEmptyBorder(
                    15, 18, 15, 18
                )
            )
        );

        JLabel sectionTitle = new JLabel(title);

        sectionTitle.setFont(
            UITheme.SUBHEADING_FONT
        );

        sectionTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        JPanel detailsPanel = new JPanel(
            new GridLayout(
                details.length,
                2,
                12,
                12
            )
        );

        detailsPanel.setOpaque(false);

        for (String[] detail : details) {

            JLabel label = new JLabel(
                detail[0]
            );

            label.setFont(
                UITheme.BODY_FONT
            );

            label.setForeground(
                UITheme.TEXT_SECONDARY
            );

            JLabel value = new JLabel(
                detail[1] == null
                    ? "Not Available"
                    : detail[1]
            );

            value.setFont(
                UITheme.SUBHEADING_FONT
            );

            value.setForeground(
                UITheme.TEXT_PRIMARY
            );

            detailsPanel.add(label);
            detailsPanel.add(value);
        }

        section.add(
            sectionTitle,
            BorderLayout.NORTH
        );

        section.add(
            detailsPanel,
            BorderLayout.CENTER
        );

        section.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        return section;
    }

    // ==========================================
    // CANCEL BOOKING
    // ==========================================

    private void cancelBooking() {

        Booking booking = getSelectedBooking();

        if (booking == null) {
            return;
        }

        if ("CANCELLED".equalsIgnoreCase(
                booking.getStatus())) {

            JOptionPane.showMessageDialog(
                this,
                "This booking is already cancelled.",
                "Booking Status",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to cancel booking "
                + booking.getBookingId() + "?",
            "Confirm Cancellation",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            booking.cancel();
            data.addActivity(
                "Booking " + booking.getBookingId() + " cancelled"
            );

            FileHandler.saveData(data);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Booking cancelled successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // ==========================================
    // RESCHEDULE BOOKING
    // ==========================================

    private void rescheduleBooking() {

        Booking booking = getSelectedBooking();

        if (booking == null) {
            return;
        }

        if ("CANCELLED".equalsIgnoreCase(
                booking.getStatus())) {

            JOptionPane.showMessageDialog(
                this,
                "Cancelled bookings cannot be rescheduled.",
                "Invalid Booking",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String newDateInput = JOptionPane.showInputDialog(
            this,
            "Current Wedding Date: "
                + booking.getWeddingDate()
                + "\nEnter the new date (YYYY-MM-DD):",
            "Reschedule Booking",
            JOptionPane.QUESTION_MESSAGE
        );

        if (newDateInput == null) {
            return;
        }

        try {

            LocalDate newDate = LocalDate.parse(
                newDateInput.trim()
            );

            if (newDate.isBefore(LocalDate.now())) {

                JOptionPane.showMessageDialog(
                    this,
                    "Past dates cannot be selected for rescheduling.",
                    "Invalid Date",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (!bookingManager.isAvailable(
                    booking.getPackageId(),
                    newDate,
                    booking.getBookingId())) {

                JOptionPane.showMessageDialog(
                    this,
                    "This package is already booked on the selected date.",
                    "Date Unavailable",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                this,
                "Reschedule this booking to " + newDate + "?",
                "Confirm Rescheduling",
                JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                booking.reschedule(newDate);
                data.addActivity(
                    "Booking " + booking.getBookingId()
                    + " rescheduled to " + newDate
                );

                FileHandler.saveData(data);

                refreshTable();

                JOptionPane.showMessageDialog(
                    this,
                    "Booking rescheduled successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Invalid date format.\nPlease use YYYY-MM-DD.",
                "Invalid Date",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ==========================================
    // DELETE BOOKING
    // ==========================================

    private void deleteBooking() {

        Booking booking = getSelectedBooking();

        if (booking == null) {
            return;
        }

        String bookingId = booking.getBookingId();

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to permanently delete booking "
                + bookingId + "?\n\n"
                + "The associated customer record will also be deleted.\n"
                + "This action cannot be undone.",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {

            data.addActivity(
                "Booking " + bookingId + " deleted"
            );
            data.getBookings().remove(bookingId);

            data.getCustomers().remove(bookingId);

            FileHandler.saveData(data);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Booking and associated customer record deleted successfully.",
                "Deletion Successful",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}