
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Window;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JDialog;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.plaf.basic.BasicButtonUI;

public class CustomerPanel extends JPanel {

    private DataStore data;

    private JTable customerTable;
    private DefaultTableModel tableModel;
    private JTextField searchField;
    private final Runnable addCustomerAction;

    public CustomerPanel(DataStore data, Runnable addCustomerAction) {

        this.data = data;
        this.addCustomerAction = addCustomerAction;

        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);

        setBorder(
            BorderFactory.createEmptyBorder(
                30, 30, 30, 30
            )
        );

        JPanel headingPanel = new JPanel(
            new GridLayout(2, 1, 0, 7)
        );

        headingPanel.setOpaque(false);

        JLabel title = new JLabel("Customers");

        title.setFont(UITheme.TITLE_FONT);
        title.setForeground(UITheme.DEEP_PLUM);

        JLabel subtitle = new JLabel(
            "View and manage your registered wedding customers."
        );

        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);

        headingPanel.add(title);
        headingPanel.add(subtitle);

        JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 5)
        );

        searchPanel.setOpaque(false);

        JLabel searchLabel = new JLabel(
            "Search Booking ID:"
        );

        searchLabel.setFont(UITheme.SUBHEADING_FONT);
        searchLabel.setForeground(UITheme.TEXT_PRIMARY);
        searchField = new JTextField(22);

        UITheme.styleTextField(searchField);

        searchField.setPreferredSize(
            new Dimension(300, 43)
        );

        JButton searchButton = new JButton("Search");

        searchButton.setUI(new BasicButtonUI());

        searchButton.setFont(UITheme.SUBHEADING_FONT);
        searchButton.setForeground(UITheme.WHITE);
        searchButton.setBackground(UITheme.DEEP_PLUM);

        searchButton.setFocusPainted(false);
        searchButton.setBorderPainted(true);
        searchButton.setOpaque(true);
        searchButton.setContentAreaFilled(true);

        searchButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        searchButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.CHAMPAGNE, 2
                ),
                BorderFactory.createEmptyBorder(
                    10, 22, 10, 22
                )
            )
        );

        UITheme.setActionButtonSize(searchButton);

        searchButton.addActionListener(
            e -> searchCustomers()
        );

        searchField.addActionListener(
            e -> searchCustomers()
        );

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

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

        String[] columns = {
            "Booking ID",
            "Bride's Name",
            "Groom's Name",
            "Contact Number",
            "Email"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(
                    int row,
                    int column) {

                return false;
            }
        };

        customerTable = new JTable(tableModel);
        customerTable.setFont(UITheme.BODY_FONT);
        customerTable.setForeground(UITheme.TEXT_PRIMARY);
        customerTable.setBackground(Color.WHITE);
        customerTable.setRowHeight(42);
        customerTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        customerTable.setShowVerticalLines(false);
        customerTable.setShowHorizontalLines(true);
        customerTable.setGridColor(UITheme.BORDER);

        customerTable.setIntercellSpacing(
            new Dimension(0, 1)
        );

        customerTable.setFillsViewportHeight(true);

        customerTable.setSelectionBackground(
            UITheme.LIGHT_LAVENDER
        );

        customerTable.setSelectionForeground(
            UITheme.DEEP_PLUM
        );

        customerTable.getTableHeader().setFont(
            UITheme.SUBHEADING_FONT
        );

        customerTable.getTableHeader().setBackground(
            UITheme.LIGHT_LAVENDER
        );

        customerTable.getTableHeader().setForeground(
            UITheme.DEEP_PLUM
        );

        customerTable.getTableHeader().setPreferredSize(
            new Dimension(0, 42)
        );

        customerTable.getTableHeader().setReorderingAllowed(
            false
        );
        customerTable.getTableHeader().setOpaque(true);

        customerTable.setDefaultRenderer(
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
            customerTable
        );

        scrollPane.setBorder(
            BorderFactory.createLineBorder(
                UITheme.BORDER
            )
        );

        scrollPane.getViewport().setBackground(
            Color.WHITE
        );

        // DOUBLE-CLICK TO VIEW CUSTOMER DETAILS
        customerTable.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2
                        && SwingUtilities.isLeftMouseButton(e)) {
                    int row = customerTable.rowAtPoint(
                        e.getPoint()
                    );

                    if (row != -1) {
                        customerTable.setRowSelectionInterval(
                            row, row
                        );
                        viewCustomer();
                    }
                }
            }
        });

        JButton addCustomerButton = UITheme.primaryButton(
            "+ Add Customer"
        );
        addCustomerButton.setUI(new BasicButtonUI());
        addCustomerButton.setForeground(UITheme.WHITE);
        addCustomerButton.setBackground(UITheme.DEEP_PLUM);
        addCustomerButton.setOpaque(true);
        addCustomerButton.setContentAreaFilled(true);
        addCustomerButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.CHAMPAGNE, 2, true),
            BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        addCustomerButton.addActionListener(event -> {
            if (addCustomerAction != null) {
                addCustomerAction.run();
            }
        });
        JPanel footerPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 5)
        );
        footerPanel.setOpaque(false);
        footerPanel.add(addCustomerButton);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(footerPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    public void refreshTable() {

        tableModel.setRowCount(0);

        for (Map.Entry<String, Customer> entry :
                data.getCustomers().entrySet()) {

            String bookingId = entry.getKey();
            Customer customer = entry.getValue();

            if (customer != null) {

                addCustomerToTable(
                    bookingId,
                    customer
                );
            }
        }

        customerTable.clearSelection();
    }

    private void addCustomerToTable(
            String bookingId,
            Customer customer) {

        Object[] row = {
            bookingId,
            customer.getBride(),
            customer.getGroom(),
            customer.getContactNumber(),
            customer.getEmail()
        };

        tableModel.addRow(row);
    }

    private void searchCustomers() {

        String keyword = searchField.getText()
            .trim().toLowerCase();

        tableModel.setRowCount(0);

        for (Map.Entry<String, Customer> entry :
                data.getCustomers().entrySet()) {

            String bookingId = entry.getKey();

            Customer customer = entry.getValue();

            if (customer == null) {
                continue;
            }

            boolean matches = bookingId
                .toLowerCase().contains(keyword);

            if (matches) {

                addCustomerToTable(
                    bookingId,
                    customer
                );
            }
        }

        customerTable.clearSelection();

        if (tableModel.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                this,
                "No matching customer records found.",
                "Search Results",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private String getSelectedBookingId() {
        int selectedRow = customerTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a customer first.",
                "No Customer Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return null;
        }

        int modelRow = customerTable.convertRowIndexToModel(
            selectedRow
        );

        return tableModel.getValueAt(
            modelRow, 0
        ).toString();
    }

    private void viewCustomer() {
        String bookingId = getSelectedBookingId();

        if (bookingId == null) {
            return;
        }

        Customer customer = data.getCustomers().get(
            bookingId
        );

        if (customer == null) {
            return;
        }

        Booking booking = data.getBookings().get(
            bookingId
        );

        String bookingStatus = booking != null
            ? booking.getStatus().toString()
            : "Not Available";

        // CUSTOM DETAILS DIALOG
        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
            owner,
            "Customer Information",
            Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setSize(650, 650);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);

        JPanel mainPanel = new JPanel(
            new BorderLayout()
        );

        mainPanel.setBackground(UITheme.BACKGROUND);

        // HEADER
        JPanel headerPanel = new JPanel(
            new BorderLayout()
        );

        headerPanel.setBackground(
            UITheme.DEEP_PLUM
        );

        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                20, 25, 20, 25
            )
        );

        JPanel headerText = new JPanel(
            new GridLayout(2, 1, 0, 5)
        );

        headerText.setOpaque(false);

        JLabel headerTitle = new JLabel(
            "Customer Information"
        );

        headerTitle.setFont(
            new Font("SansSerif", Font.BOLD, 23)
        );

        headerTitle.setForeground(
            UITheme.WHITE
        );

        JLabel bookingIdLabel = new JLabel(
            "BOOKING ID: " + bookingId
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
                22, 25, 20, 25
            )
        );

        JLabel coupleTitle = new JLabel(
            customer.getBride() + " & " + customer.getGroom()
        );

        coupleTitle.setFont(
            new Font("SansSerif", Font.BOLD, 21)
        );

        coupleTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        coupleTitle.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(coupleTitle);

        contentPanel.add(
            Box.createVerticalStrut(18)
        );

        JPanel contactPanel = new JPanel(
            new BorderLayout(0, 12)
        );

        contactPanel.setBackground(
            Color.WHITE
        );

        contactPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.BORDER
                ),
                BorderFactory.createEmptyBorder(
                    15, 18, 15, 18
                )
            )
        );

        JLabel contactTitle = new JLabel(
            "CONTACT INFORMATION"
        );

        contactTitle.setFont(
            UITheme.SUBHEADING_FONT
        );

        contactTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        JPanel contactDetails = new JPanel(
            new GridLayout(2, 1, 0, 12)
        );

        contactDetails.setOpaque(false);

        contactDetails.add(
            createInfoRow(
                "Contact Number",
                customer.getContactNumber()
            )
        );

        contactDetails.add(
            createInfoRow(
                "Email Address",
                customer.getEmail()
            )
        );

        contactPanel.add(
            contactTitle,
            BorderLayout.NORTH
        );

        contactPanel.add(
            contactDetails,
            BorderLayout.CENTER
        );

        contactPanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(contactPanel);

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        JLabel preferenceTitle = new JLabel(
            "WEDDING PREFERENCES"
        );

        preferenceTitle.setFont(
            UITheme.SUBHEADING_FONT
        );

        preferenceTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        preferenceTitle.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(preferenceTitle);

        contentPanel.add(
            Box.createVerticalStrut(10)
        );

        JPanel preferencePanel = new JPanel(
            new GridLayout(1, 3, 10, 0)
        );

        preferencePanel.setOpaque(false);

        preferencePanel.add(
            createDetailCard(
                "PREFERRED LOCATION",
                customer.getPreferredLocation()
            )
        );

        preferencePanel.add(
            createDetailCard(
                "BUDGET",
                String.format(
                    "₱%,.2f",
                    customer.getBudget()
                )
            )
        );

        preferencePanel.add(
            createDetailCard(
                "GUEST COUNT",
                String.valueOf(
                    customer.getGuestCount()
                )
            )
        );

        preferencePanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(preferencePanel);
        contentPanel.add(
            Box.createVerticalStrut(18)
        );

        JPanel statusPanel = new JPanel(
            new BorderLayout(10, 0)
        );

        statusPanel.setBackground(
            UITheme.LIGHT_LAVENDER
        );

        statusPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.CHAMPAGNE, 2
                ),
                BorderFactory.createEmptyBorder(
                    15, 18, 15, 18
                )
            )
        );

        JLabel statusTitle = new JLabel(
            "BOOKING STATUS"
        );

        statusTitle.setFont(
            UITheme.SUBHEADING_FONT
        );

        statusTitle.setForeground(
            UITheme.DEEP_PLUM
        );

        JLabel statusValue = new JLabel(
            bookingStatus
        );

        statusValue.setFont(
            new Font("SansSerif", Font.BOLD, 15)
        );

        statusValue.setForeground(
            UITheme.DEEP_PLUM
        );

        statusPanel.add(
            statusTitle,
            BorderLayout.WEST
        );

        statusPanel.add(
            statusValue,
            BorderLayout.EAST
        );

        statusPanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(statusPanel);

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

        JPanel footerPanel = new JPanel(new BorderLayout());

        footerPanel.setBackground(
            UITheme.BACKGROUND
        );

        footerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                10, 25, 20, 25
            )
        );

        JButton closeButton = new JButton("Close");

        closeButton.setUI(
            new BasicButtonUI()
        );

        closeButton.setFont(
            UITheme.SUBHEADING_FONT
        );

        closeButton.setForeground(
            UITheme.WHITE
        );

        closeButton.setBackground(
            UITheme.DEEP_PLUM
        );

        closeButton.setFocusPainted(false);
        closeButton.setBorderPainted(true);
        closeButton.setOpaque(true);
        closeButton.setContentAreaFilled(true);

        closeButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        closeButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.CHAMPAGNE, 2
                ),
                BorderFactory.createEmptyBorder(
                    9, 30, 9, 30
                )
            )
        );

        closeButton.addActionListener(
            e -> dialog.dispose()
        );

        JButton deleteCustomerAction = UITheme.secondaryButton(
            "Delete Customer"
        );
        deleteCustomerAction.addActionListener(event -> {
            dialog.dispose();
            deleteCustomer();
        });

        footerPanel.add(deleteCustomerAction, BorderLayout.WEST);
        footerPanel.add(closeButton, BorderLayout.EAST);

        mainPanel.add(
            headerPanel,
            BorderLayout.NORTH
        );

        mainPanel.add(
            contentScrollPane,
            BorderLayout.CENTER
        );

        mainPanel.add(
            footerPanel,
            BorderLayout.SOUTH
        );

        dialog.setContentPane(mainPanel);
        dialog.setVisible(true);
    }

    private JPanel createInfoRow(
            String labelText,
            String valueText) {

        JPanel row = new JPanel(
            new GridLayout(1, 2, 10, 0)
        );

        row.setOpaque(false);

        JLabel label = new JLabel(labelText);

        label.setFont(
            UITheme.BODY_FONT
        );

        label.setForeground(
            UITheme.TEXT_SECONDARY
        );

        JLabel value = new JLabel(
            valueText == null ? "Not Available" : valueText
        );

        value.setFont(
            UITheme.SUBHEADING_FONT
        );

        value.setForeground(
            UITheme.TEXT_PRIMARY
        );

        row.add(label);
        row.add(value);

        return row;
    }

    // CREATE DETAIL CARD
    private JPanel createDetailCard(
            String title,
            String value) {

        JPanel card = new JPanel(
            new BorderLayout(0, 10)
        );

        card.setBackground(
            Color.WHITE
        );

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.BORDER
                ),
                BorderFactory.createEmptyBorder(
                    12, 10, 12, 12
                )
            )
        );
        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );

        titleLabel.setForeground(
            UITheme.TEXT_SECONDARY
        );

        JLabel valueLabel = new JLabel(
            "<html><div style='width:125px;'>"
                + (value == null ? "Not Available" : value)
                + "</div></html>"
        );

        valueLabel.setFont(
            UITheme.SUBHEADING_FONT
        );

        valueLabel.setForeground(
            UITheme.DEEP_PLUM
        );

        card.add(
            titleLabel,
            BorderLayout.NORTH
        );

        card.add(
            valueLabel,
            BorderLayout.CENTER
        );
        return card;
    }

    private void deleteCustomer() {
        String bookingId = getSelectedBookingId();

        if (bookingId == null) {
            return;
        }

        Customer customer = data.getCustomers().get(
            bookingId
        );

        if (customer == null) {
            return;
        }

        Booking booking = data.getBookings().get(
            bookingId
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this customer?\n\n"
                + "Booking ID: " + bookingId
                + "\nCustomer: " + customer.getBride()
                + " / " + customer.getGroom()
                + "\n\nThe associated booking record will also be deleted."
                + (booking != null
                    ? "\nBooking Status: " + booking.getStatus()
                    : ""),
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
        );

        if (confirm == JOptionPane.YES_OPTION) {
            data.addActivity(
                "Customer record deleted for "
                + customer.getBride() + " and " + customer.getGroom()
            );
            data.getCustomers().remove(bookingId);
            data.getBookings().remove(bookingId);
            FileHandler.saveData(data);

            if (searchField.getText().trim().isEmpty()) {
                refreshTable();

            } else {
                searchCustomers();
            }

            JOptionPane.showMessageDialog(
                this,
                "Customer and associated booking deleted successfully.",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}