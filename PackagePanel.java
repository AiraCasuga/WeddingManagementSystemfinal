
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Dialog;
import java.awt.Window;
import java.awt.Component;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.util.ArrayList;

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
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import javax.swing.plaf.basic.BasicButtonUI;

public class PackagePanel extends JPanel {

    private DataStore data;

    private JTable packageTable;
    private DefaultTableModel tableModel;

    public PackagePanel(DataStore data) {

        this.data = data;

        setLayout(new BorderLayout(20, 20));
        setBackground(UITheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        // HEADING
        JPanel headingText = new JPanel(
            new GridLayout(2, 1, 0, 7)
        );

        headingText.setOpaque(false);

        JLabel title = new JLabel("Wedding Packages");
        title.setFont(UITheme.TITLE_FONT);
        title.setForeground(UITheme.DEEP_PLUM);

        JLabel subtitle = new JLabel(
            "Create and manage your available wedding packages."
        );

        subtitle.setFont(UITheme.BODY_FONT);
        subtitle.setForeground(UITheme.TEXT_SECONDARY);

        headingText.add(title);
        headingText.add(subtitle);

        // ADD PACKAGE BUTTON
        JButton addButton = new JButton("+ Add Package");

        addButton.setUI(new BasicButtonUI());
        addButton.setFont(UITheme.SUBHEADING_FONT);
        addButton.setForeground(UITheme.WHITE);
        addButton.setBackground(UITheme.DEEP_PLUM);

        addButton.setFocusPainted(false);
        addButton.setBorderPainted(true);
        addButton.setOpaque(true);
        addButton.setContentAreaFilled(true);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        addButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.CHAMPAGNE, 2
                ),
                BorderFactory.createEmptyBorder(
                    12, 20, 12, 20
                )
            )
        );

        UITheme.setActionButtonSize(addButton);

        addButton.addActionListener(e -> addPackage());

        JPanel headingPanel = new JPanel(new BorderLayout());
        headingPanel.setOpaque(false);

        headingPanel.add(headingText, BorderLayout.WEST);

        // TABLE
        String[] columns = {
            "Package ID",
            "Package Name",
            "Price (PHP)",
            "Min Guests",
            "Max Guests",
            "Location"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        packageTable = new JTable(tableModel);

        packageTable.setFont(UITheme.BODY_FONT);
        packageTable.setForeground(UITheme.TEXT_PRIMARY);
        packageTable.setBackground(UITheme.WHITE);
        packageTable.setRowHeight(40);
        packageTable.setGridColor(UITheme.BORDER);
        packageTable.setShowVerticalLines(false);
        packageTable.setShowHorizontalLines(true);
        packageTable.setIntercellSpacing(new Dimension(0, 1));
        packageTable.setFillsViewportHeight(true);

        packageTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        packageTable.getTableHeader().setFont(
            UITheme.SUBHEADING_FONT
        );

        packageTable.getTableHeader().setBackground(
            UITheme.LIGHT_LAVENDER
        );

        packageTable.getTableHeader().setForeground(
            UITheme.DEEP_PLUM
        );

        packageTable.getTableHeader().setPreferredSize(
            new Dimension(0, 42)
        );

        packageTable.getTableHeader().setOpaque(true);

        packageTable.setSelectionBackground(
            UITheme.LIGHT_LAVENDER
        );

        packageTable.setSelectionForeground(
            UITheme.DEEP_PLUM
        );

        // ALTERNATING ROW COLORS
        packageTable.setDefaultRenderer(
            Object.class,
            new javax.swing.table.DefaultTableCellRenderer() {

                @Override
                public java.awt.Component getTableCellRendererComponent(
                        JTable table,
                        Object value,
                        boolean isSelected,
                        boolean hasFocus,
                        int row,
                        int column) {

                    java.awt.Component component =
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
                                ? UITheme.WHITE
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

        JScrollPane scrollPane = new JScrollPane(packageTable);

        scrollPane.setBorder(
            BorderFactory.createLineBorder(UITheme.BORDER)
        );

        scrollPane.getViewport().setBackground(UITheme.WHITE);

        // PACKAGE TABLE ACTIONS
        JPanel buttonPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );

        buttonPanel.setOpaque(false);
        buttonPanel.add(addButton);

        // DOUBLE-CLICK TO VIEW PACKAGE DETAILS
        packageTable.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                if (e.getClickCount() == 2
                        && packageTable.getSelectedRow() != -1) {

                    viewPackage();
                }
            }
        });

        // MAIN LAYOUT
        add(headingPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        refreshTable();
    }

    // REFRESH PACKAGE TABLE
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (WeddingPackage weddingPackage : data.getPackages()) {

            Object[] row = {
                weddingPackage.getPackageId(),
                weddingPackage.getPackageName(),
                String.format(
                    "₱%,.2f",
                    weddingPackage.getPrice()
                ),
                weddingPackage.getMinGuests(),
                weddingPackage.getMaxGuests(),
                weddingPackage.getLocation()
            };

            tableModel.addRow(row);
        }

        packageTable.clearSelection();
    }

    // ADD PACKAGE
    private void addPackage() {

        JTextField nameField = new JTextField();
        JTextField descriptionField = new JTextField();
        JTextField priceField = new JTextField();

        UITheme.styleTextField(nameField);
        UITheme.styleTextField(descriptionField);
        UITheme.styleTextField(priceField);

        // GUEST DROPDOWN OPTIONS
        String[] guestOptions = new String[500];

        for (int i = 0; i < guestOptions.length; i++) {
            guestOptions[i] = String.valueOf(i + 1);
        }

        JComboBox<String> minGuestsCombo =
            new JComboBox<>(guestOptions);

        JComboBox<String> maxGuestsCombo =
            new JComboBox<>(guestOptions);

        minGuestsCombo.setSelectedItem("1");
        maxGuestsCombo.setSelectedItem("50");

        JLabel locationLabel = new JLabel(
            RecommendationService.DEFAULT_LOCATION);
        locationLabel.setFont(UITheme.BODY_FONT);
        locationLabel.setForeground(UITheme.TEXT_PRIMARY);
        locationLabel.setOpaque(true);
        locationLabel.setBackground(UITheme.WHITE);
        locationLabel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 2, true),
            BorderFactory.createEmptyBorder(9, 12, 9, 12)));

        // STYLE DROPDOWNS
        minGuestsCombo.setFont(UITheme.BODY_FONT);
        maxGuestsCombo.setFont(UITheme.BODY_FONT);

        minGuestsCombo.setBackground(UITheme.WHITE);
        maxGuestsCombo.setBackground(UITheme.WHITE);

        minGuestsCombo.setForeground(UITheme.TEXT_PRIMARY);
        maxGuestsCombo.setForeground(UITheme.TEXT_PRIMARY);

        // MAIN FORM
        JPanel formPanel = new JPanel();

        formPanel.setLayout(
            new BoxLayout(formPanel, BoxLayout.Y_AXIS)
        );

        formPanel.setBackground(UITheme.BACKGROUND);

        formPanel.setBorder(
            BorderFactory.createEmptyBorder(
                15, 15, 15, 15
            )
        );

        // PACKAGE NAME
        formPanel.add(
            createFormRow("Package Name:", nameField)
        );

        formPanel.add(Box.createVerticalStrut(12));

        // DESCRIPTION
        formPanel.add(
            createFormRow("Description:", descriptionField)
        );

        formPanel.add(Box.createVerticalStrut(12));

        // PRICE
        formPanel.add(
            createFormRow("Price (PHP):", priceField)
        );

        formPanel.add(Box.createVerticalStrut(12));

        // MINIMUM GUESTS
        formPanel.add(
            createFormRow("Minimum Guests:", minGuestsCombo)
        );

        formPanel.add(Box.createVerticalStrut(12));

        // MAXIMUM GUESTS
        formPanel.add(
            createFormRow("Maximum Guests:", maxGuestsCombo)
        );

        formPanel.add(Box.createVerticalStrut(12));

        // LOCATION
        formPanel.add(
            createFormRow("Location:", locationLabel)
        );

        formPanel.add(Box.createVerticalStrut(18));

        // INCLUSIONS SECTION
        JPanel inclusionsSection = new JPanel();

        inclusionsSection.setLayout(
            new BoxLayout(inclusionsSection, BoxLayout.Y_AXIS)
        );

        inclusionsSection.setBackground(UITheme.BACKGROUND);

        inclusionsSection.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(
                    12, 12, 12, 12
                )
            )
        );

        JLabel inclusionsTitle = new JLabel(
            "PACKAGE INCLUSIONS"
        );

        inclusionsTitle.setFont(UITheme.SUBHEADING_FONT);
        inclusionsTitle.setForeground(UITheme.DEEP_PLUM);

        inclusionsTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        inclusionsSection.add(inclusionsTitle);

        inclusionsSection.add(
            Box.createVerticalStrut(12)
        );

        // PANEL THAT HOLDS ALL INCLUSION TEXT FIELDS
        JPanel inclusionListPanel = new JPanel();

        inclusionListPanel.setLayout(
            new BoxLayout(
                inclusionListPanel,
                BoxLayout.Y_AXIS
            )
        );

        inclusionListPanel.setBackground(UITheme.BACKGROUND);

        ArrayList<JTextField> inclusionFields =
            new ArrayList<JTextField>();

        // ADD ANOTHER INCLUSION BUTTON
        JButton addInclusionButton =
            new JButton("+ Add Another Inclusion");

        addInclusionButton.setUI(new BasicButtonUI());

        addInclusionButton.setFont(UITheme.BODY_FONT);
        addInclusionButton.setForeground(UITheme.DEEP_PLUM);
        addInclusionButton.setBackground(UITheme.LIGHT_LAVENDER);

        addInclusionButton.setFocusPainted(false);
        addInclusionButton.setBorderPainted(true);
        addInclusionButton.setOpaque(true);
        addInclusionButton.setContentAreaFilled(true);

        addInclusionButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        addInclusionButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.MUTED_PURPLE, 1
                ),
                BorderFactory.createEmptyBorder(
                    9, 12, 9, 12
                )
            )
        );

        addInclusionButton.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        // ADD AN INCLUSION WHEN BUTTON IS CLICKED
        addInclusionButton.addActionListener(e -> {

            addInclusionField(
                inclusionListPanel,
                addInclusionButton,
                inclusionFields
            );
        });

        // INITIAL INCLUSION FIELD
        addInclusionField(
            inclusionListPanel,
            addInclusionButton,
            inclusionFields
        );

        inclusionsSection.add(inclusionListPanel);

        inclusionsSection.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        formPanel.add(inclusionsSection);

        // SCROLLABLE FORM
        JScrollPane formScrollPane = new JScrollPane(formPanel);

        formScrollPane.setBorder(null);

        formScrollPane.setPreferredSize(
            new Dimension(540, 540)
        );

        formScrollPane.getViewport().setBackground(
            UITheme.BACKGROUND
        );

        formScrollPane.getVerticalScrollBar().setUnitIncrement(15);

        int result = JOptionPane.showConfirmDialog(
            this,
            formScrollPane,
            "Add Wedding Package",
            JOptionPane.OK_CANCEL_OPTION,
            JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String name = nameField.getText().trim();

            String description =
                descriptionField.getText().trim();

            String location = RecommendationService.DEFAULT_LOCATION;

            String priceText =
                priceField.getText().trim();

            String minGuestsText =
                minGuestsCombo.getSelectedItem().toString();

            String maxGuestsText =
                maxGuestsCombo.getSelectedItem().toString();

            // VALIDATE REQUIRED FIELDS
            if (name.isEmpty()
                    || description.isEmpty()
                    || priceText.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please complete all fields.",
                    "Missing Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            double price = Double.parseDouble(priceText);

            int minGuests = Integer.parseInt(minGuestsText);

            int maxGuests = Integer.parseInt(maxGuestsText);

            if (price <= 0) {

                JOptionPane.showMessageDialog(
                    this,
                    "Price must be greater than zero.",
                    "Invalid Information",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (minGuests > maxGuests) {

                JOptionPane.showMessageDialog(
                    this,
                    "Minimum guests cannot exceed maximum guests.",
                    "Invalid Guest Range",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // GET ALL INCLUSIONS
            ArrayList<String> inclusions =
                new ArrayList<String>();

            for (JTextField inclusionField : inclusionFields) {

                String inclusion =
                    inclusionField.getText().trim();

                if (inclusion.isEmpty()) {

                    JOptionPane.showMessageDialog(
                        this,
                        "Please complete all inclusion fields.",
                        "Missing Inclusions",
                        JOptionPane.WARNING_MESSAGE
                    );

                    return;
                }

                inclusions.add(inclusion);
            }

            if (inclusions.isEmpty()) {

                JOptionPane.showMessageDialog(
                    this,
                    "Please provide at least one inclusion.",
                    "Missing Inclusions",
                    JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            // GENERATE PACKAGE ID
            String packageId = createPackageId();

            WeddingPackage newPackage = new WeddingPackage(
                packageId,
                name,
                description,
                price,
                minGuests,
                maxGuests,
                location,
                inclusions
            );

            // SAVE PACKAGE
            data.getPackages().add(newPackage);
            data.addActivity("Package added: " + name);

            FileHandler.saveData(data);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Package added successfully!\nPackage ID: " + packageId,
                "Success",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter a valid numerical value for the price.",
                "Invalid Input",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // CREATE FORM ROW
    private JPanel createFormRow(
            String labelText,
            JComponent input) {

        JPanel row = new JPanel(
            new GridLayout(1, 2, 12, 0)
        );

        row.setBackground(UITheme.BACKGROUND);
        int rowHeight = Math.max(48, input.getPreferredSize().height);

        row.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, rowHeight)
        );

        row.setPreferredSize(
            new Dimension(480, rowHeight)
        );

        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(labelText);

        label.setFont(UITheme.BODY_FONT);
        label.setForeground(UITheme.TEXT_PRIMARY);

        row.add(label);
        row.add(input);

        return row;
    }

    // ADD DYNAMIC INCLUSION FIELD
    private void addInclusionField(
            JPanel inclusionPanel,
            JButton addButton,
            ArrayList<JTextField> inclusionFields) {

        JTextField inclusionField = new JTextField();

        UITheme.styleTextField(inclusionField);

        inclusionFields.add(inclusionField);

        int number = inclusionFields.size();

        JPanel inclusionRow = new JPanel(
            new BorderLayout(10, 0)
        );

        inclusionRow.setBackground(UITheme.BACKGROUND);

        inclusionRow.setMaximumSize(
            new Dimension(Integer.MAX_VALUE, 45)
        );

        inclusionRow.setPreferredSize(
            new Dimension(460, 45)
        );

        JLabel numberLabel = new JLabel(number + ".");

        numberLabel.setFont(UITheme.SUBHEADING_FONT);
        numberLabel.setForeground(UITheme.DEEP_PLUM);

        numberLabel.setPreferredSize(
            new Dimension(30, 40)
        );

        inclusionRow.add(numberLabel, BorderLayout.WEST);
        inclusionRow.add(inclusionField, BorderLayout.CENTER);

        // REMOVE BUTTON FROM ITS CURRENT POSITION
        inclusionPanel.remove(addButton);

        // ADD NEW INCLUSION FIELD
        inclusionPanel.add(inclusionRow);

        inclusionPanel.add(
            Box.createVerticalStrut(10)
        );

        // PLACE BUTTON BELOW THE LATEST FIELD
        inclusionPanel.add(addButton);

        inclusionPanel.revalidate();
        inclusionPanel.repaint();
    }

    // VIEW PACKAGE DETAILS
    private void viewPackage() {

        int selectedRow = packageTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select a package first.",
                "No Package Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String packageId = tableModel.getValueAt(
            selectedRow, 0
        ).toString();

        WeddingPackage selectedPackage = findPackage(packageId);

        if (selectedPackage == null) {
            return;
        }

        // MAIN DIALOG
        Window owner = SwingUtilities.getWindowAncestor(this);

        JDialog dialog = new JDialog(
            owner,
            "Package Details",
            Dialog.ModalityType.APPLICATION_MODAL
        );

        dialog.setSize(620, 650);
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UITheme.BACKGROUND);

        // HEADER
        JPanel headerPanel = new JPanel(new BorderLayout());

        headerPanel.setBackground(UITheme.DEEP_PLUM);

        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                20, 25, 20, 25
            )
        );

        JLabel headerTitle = new JLabel("Package Details");

        headerTitle.setFont(
            new Font("SansSerif", Font.BOLD, 23)
        );

        headerTitle.setForeground(UITheme.WHITE);

        JLabel packageIdLabel = new JLabel(
            "PACKAGE ID: " + selectedPackage.getPackageId()
        );

        packageIdLabel.setFont(UITheme.SMALL_FONT);
        packageIdLabel.setForeground(UITheme.CHAMPAGNE);

        JPanel headerText = new JPanel(
            new GridLayout(2, 1, 0, 5)
        );

        headerText.setOpaque(false);

        headerText.add(headerTitle);
        headerText.add(packageIdLabel);

        headerPanel.add(headerText, BorderLayout.WEST);

        // CONTENT
        JPanel contentPanel = new JPanel();

        contentPanel.setLayout(
            new BoxLayout(
                contentPanel,
                BoxLayout.Y_AXIS
            )
        );

        contentPanel.setBackground(UITheme.BACKGROUND);

        contentPanel.setBorder(
            BorderFactory.createEmptyBorder(
                22, 25, 15, 25
            )
        );

        // PACKAGE NAME
        JLabel nameLabel = new JLabel(
            selectedPackage.getPackageName()
        );

        nameLabel.setFont(
            new Font("SansSerif", Font.BOLD, 21)
        );

        nameLabel.setForeground(UITheme.DEEP_PLUM);

        nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        contentPanel.add(nameLabel);

        contentPanel.add(
            Box.createVerticalStrut(12)
        );

        // DESCRIPTION
        JPanel descriptionPanel = new JPanel(
            new BorderLayout(0, 8)
        );

        descriptionPanel.setBackground(UITheme.WHITE);

        descriptionPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(
                    13, 15, 13, 15
                )
            )
        );

        JLabel descriptionTitle = new JLabel("DESCRIPTION");

        descriptionTitle.setFont(UITheme.SUBHEADING_FONT);
        descriptionTitle.setForeground(UITheme.DEEP_PLUM);

        JTextArea descriptionArea = new JTextArea(
            selectedPackage.getDescription()
        );

        descriptionArea.setFont(UITheme.BODY_FONT);
        descriptionArea.setForeground(UITheme.TEXT_SECONDARY);
        descriptionArea.setBackground(UITheme.WHITE);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setEditable(false);
        descriptionArea.setFocusable(false);

        descriptionPanel.add(
            descriptionTitle,
            BorderLayout.NORTH
        );

        descriptionPanel.add(
            descriptionArea,
            BorderLayout.CENTER
        );

        descriptionPanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(descriptionPanel);

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // PRICE PANEL
        JPanel pricePanel = new JPanel(new BorderLayout());

        pricePanel.setBackground(UITheme.LIGHT_LAVENDER);

        pricePanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    UITheme.CHAMPAGNE, 2
                ),
                BorderFactory.createEmptyBorder(
                    15, 18, 15, 18
                )
            )
        );

        JLabel priceTitle = new JLabel("PACKAGE PRICE");

        priceTitle.setFont(UITheme.SUBHEADING_FONT);
        priceTitle.setForeground(UITheme.DEEP_PLUM);

        JLabel priceLabel = new JLabel(
            String.format(
                "₱%,.2f",
                selectedPackage.getPrice()
            )
        );

        priceLabel.setFont(
            new Font("SansSerif", Font.BOLD, 26)
        );

        priceLabel.setForeground(UITheme.DEEP_PLUM);

        pricePanel.add(priceTitle, BorderLayout.WEST);
        pricePanel.add(priceLabel, BorderLayout.EAST);

        pricePanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(pricePanel);

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // PACKAGE INFORMATION
        JPanel informationPanel = new JPanel(
            new GridLayout(1, 3, 10, 0)
        );

        informationPanel.setOpaque(false);

        informationPanel.add(createDetailCard(
            "MINIMUM GUESTS",
            String.valueOf(selectedPackage.getMinGuests())
        ));

        informationPanel.add(createDetailCard(
            "MAXIMUM GUESTS",
            String.valueOf(selectedPackage.getMaxGuests())
        ));

        informationPanel.add(createDetailCard(
            "LOCATION",
            selectedPackage.getLocation()
        ));

        informationPanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(informationPanel);

        contentPanel.add(
            Box.createVerticalStrut(15)
        );

        // INCLUSIONS
        JPanel inclusionsPanel = new JPanel(
            new BorderLayout(0, 10)
        );

        inclusionsPanel.setBackground(UITheme.WHITE);

        inclusionsPanel.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(
                    15, 15, 15, 15
                )
            )
        );

        JLabel inclusionsTitle = new JLabel(
            "PACKAGE INCLUSIONS"
        );

        inclusionsTitle.setFont(UITheme.SUBHEADING_FONT);
        inclusionsTitle.setForeground(UITheme.DEEP_PLUM);

        StringBuilder inclusionsText = new StringBuilder();

        for (String inclusion : selectedPackage.getInclusions()) {

            inclusionsText.append("•  ")
                          .append(inclusion)
                          .append("\n");
        }

        JTextArea inclusionsArea = new JTextArea(
            inclusionsText.toString()
        );

        inclusionsArea.setFont(UITheme.BODY_FONT);
        inclusionsArea.setForeground(UITheme.TEXT_PRIMARY);
        inclusionsArea.setBackground(UITheme.WHITE);
        inclusionsArea.setEditable(false);
        inclusionsArea.setFocusable(false);
        inclusionsArea.setLineWrap(true);
        inclusionsArea.setWrapStyleWord(true);
        inclusionsArea.setBorder(null);

        inclusionsPanel.add(
            inclusionsTitle,
            BorderLayout.NORTH
        );

        inclusionsPanel.add(
            inclusionsArea,
            BorderLayout.CENTER
        );

        inclusionsPanel.setAlignmentX(
            Component.LEFT_ALIGNMENT
        );

        contentPanel.add(inclusionsPanel);

        // SCROLLABLE CONTENT
        JScrollPane contentScrollPane = new JScrollPane(
            contentPanel
        );

        contentScrollPane.setBorder(null);

        contentScrollPane.setBackground(UITheme.BACKGROUND);

        contentScrollPane.getViewport().setBackground(
            UITheme.BACKGROUND
        );

        contentScrollPane.getVerticalScrollBar().setUnitIncrement(15);

        // FOOTER
        JPanel footerPanel = new JPanel(new BorderLayout());

        footerPanel.setBackground(UITheme.BACKGROUND);

        footerPanel.setBorder(
            BorderFactory.createEmptyBorder(
                10, 25, 20, 25
            )
        );

        JButton closeButton = new JButton("Close");

        closeButton.setUI(new BasicButtonUI());
        closeButton.setFont(UITheme.SUBHEADING_FONT);
        closeButton.setForeground(UITheme.WHITE);
        closeButton.setBackground(UITheme.DEEP_PLUM);
        closeButton.setPreferredSize(new Dimension(140, 44));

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
        JButton editButton = new JButton("Edit Package");
        editButton.setUI(new BasicButtonUI());
        editButton.setFont(UITheme.SUBHEADING_FONT);
        editButton.setForeground(UITheme.WHITE);
        editButton.setBackground(UITheme.DEEP_PLUM);
        editButton.setPreferredSize(new Dimension(150, 44));
        editButton.setFocusPainted(false);
        editButton.setBorderPainted(true);
        editButton.setOpaque(true);
        editButton.setContentAreaFilled(true);
        editButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        editButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.CHAMPAGNE, 2),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        editButton.addActionListener(e -> {
            if (editPackage(selectedPackage)) {
                refreshTable();
                for (int i = 0; i < tableModel.getRowCount(); i++) {
                    if (tableModel.getValueAt(i, 0).toString()
                            .equalsIgnoreCase(selectedPackage.getPackageId())) {
                        packageTable.setRowSelectionInterval(i, i);
                        break;
                    }
                }
                dialog.dispose();
                viewPackage();
            }
        });

        JButton deleteButton = new JButton("Delete Package");
        deleteButton.setUI(new BasicButtonUI());
        deleteButton.setFont(UITheme.SUBHEADING_FONT);
        deleteButton.setForeground(UITheme.DANGER);
        deleteButton.setBackground(UITheme.WHITE);
        deleteButton.setPreferredSize(new Dimension(150, 44));
        deleteButton.setFocusPainted(false);
        deleteButton.setBorderPainted(true);
        deleteButton.setOpaque(true);
        deleteButton.setContentAreaFilled(true);
        deleteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        deleteButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.DANGER, 2),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        deleteButton.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                dialog,
                "Are you sure you want to delete package "
                    + selectedPackage.getPackageId() + "?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (confirm == JOptionPane.YES_OPTION) {
                data.addActivity(
                    "Package removed: "
                    + selectedPackage.getPackageName()
                );
                data.getPackages().remove(selectedPackage);
                FileHandler.saveData(data);
                refreshTable();
                dialog.dispose();

                JOptionPane.showMessageDialog(
                    this,
                    "Package deleted successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        JPanel rightFooterActions = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        rightFooterActions.setOpaque(false);
        rightFooterActions.add(editButton);
        rightFooterActions.add(closeButton);

        JPanel leftFooterActions = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 0, 0)
        );
        leftFooterActions.setOpaque(false);
        leftFooterActions.add(deleteButton);

        footerPanel.add(leftFooterActions, BorderLayout.WEST);
        footerPanel.add(rightFooterActions, BorderLayout.EAST);

        // FINAL LAYOUT
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(contentScrollPane, BorderLayout.CENTER);
        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        dialog.setContentPane(mainPanel);
        dialog.setVisible(true);
    }

    // CREATE INFORMATION CARDS
    private JPanel createDetailCard(
            String title,
            String value) {

        JPanel card = new JPanel(
            new BorderLayout(0, 10)
        );

        card.setBackground(UITheme.WHITE);

        card.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER),
                BorderFactory.createEmptyBorder(
                    12, 10, 12, 10
                )
            )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
            new Font("SansSerif", Font.BOLD, 10)
        );

        titleLabel.setForeground(UITheme.TEXT_SECONDARY);

        JLabel valueLabel = new JLabel(
            "<html><div style='width:125px;'>" +
            value +
            "</div></html>"
        );

        valueLabel.setFont(UITheme.SUBHEADING_FONT);
        valueLabel.setForeground(UITheme.DEEP_PLUM);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    // EDIT PACKAGE
    private boolean editPackage(WeddingPackage selectedPackage) {

        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog editDialog = new JDialog(
            owner,
            "Edit Package",
            Dialog.ModalityType.APPLICATION_MODAL
        );
        editDialog.setSize(620, 650);
        editDialog.setResizable(false);
        editDialog.setLocationRelativeTo(this);

        JTextField nameField =
            new JTextField(selectedPackage.getPackageName());
        JTextArea descriptionArea =
            new JTextArea(selectedPackage.getDescription(), 5, 24);
        JTextField priceField =
            new JTextField(String.format("%.2f", selectedPackage.getPrice()));
        JTextField locationField =
            new JTextField(selectedPackage.getLocation());

        UITheme.styleTextField(nameField);
        UITheme.styleTextField(priceField);
        UITheme.styleTextField(locationField);

        descriptionArea.setFont(UITheme.BODY_FONT);
        descriptionArea.setForeground(UITheme.TEXT_PRIMARY);
        descriptionArea.setBackground(UITheme.WHITE);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 2, true),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)
            )
        );

        String[] guestOptions = new String[500];
        for (int i = 0; i < guestOptions.length; i++) {
            guestOptions[i] = String.valueOf(i + 1);
        }

        JComboBox<String> minGuestsCombo =
            new JComboBox<>(guestOptions);
        JComboBox<String> maxGuestsCombo =
            new JComboBox<>(guestOptions);

        minGuestsCombo.setSelectedItem(
            String.valueOf(selectedPackage.getMinGuests())
        );
        maxGuestsCombo.setSelectedItem(
            String.valueOf(selectedPackage.getMaxGuests())
        );

        ArrayList<JTextField> editInclusionFields =
            new ArrayList<JTextField>();

        JPanel editInclusionList = new JPanel();
        editInclusionList.setLayout(
            new BoxLayout(editInclusionList, BoxLayout.Y_AXIS)
        );
        editInclusionList.setBackground(UITheme.BACKGROUND);

        JButton editAddInclusionButton =
            new JButton("+ Add Inclusion");
        editAddInclusionButton.setUI(new BasicButtonUI());
        editAddInclusionButton.setFont(UITheme.BODY_FONT);
        editAddInclusionButton.setForeground(UITheme.DEEP_PLUM);
        editAddInclusionButton.setBackground(UITheme.LIGHT_LAVENDER);
        editAddInclusionButton.setFocusPainted(false);
        editAddInclusionButton.setBorderPainted(true);
        editAddInclusionButton.setOpaque(true);
        editAddInclusionButton.setContentAreaFilled(true);
        editAddInclusionButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
        editAddInclusionButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 1),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)
            )
        );
        editAddInclusionButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        editAddInclusionButton.addActionListener(e ->
            addInclusionField(
                editInclusionList,
                editAddInclusionButton,
                editInclusionFields
            )
        );

        for (String inclusion : selectedPackage.getInclusions()) {
            JTextField inclusionField = new JTextField(inclusion);
            UITheme.styleTextField(inclusionField);
            editInclusionFields.add(inclusionField);

            JPanel inclusionRow = new JPanel(new BorderLayout(10, 0));
            inclusionRow.setBackground(UITheme.BACKGROUND);
            inclusionRow.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
            );
            inclusionRow.setPreferredSize(
                new Dimension(300, 45)
            );

            JLabel numberLabel = new JLabel(
                editInclusionFields.size() + "."
            );
            numberLabel.setFont(UITheme.SUBHEADING_FONT);
            numberLabel.setForeground(UITheme.DEEP_PLUM);
            numberLabel.setPreferredSize(
                new Dimension(30, 40)
            );

            inclusionRow.add(numberLabel, BorderLayout.WEST);
            inclusionRow.add(inclusionField, BorderLayout.CENTER);
            editInclusionList.add(inclusionRow);
            editInclusionList.add(Box.createVerticalStrut(8));
        }
        editInclusionList.add(editAddInclusionButton);

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(UITheme.BACKGROUND);
        formPanel.setBorder(
            BorderFactory.createEmptyBorder(18, 25, 18, 25)
        );

        formPanel.add(createFormRow("Package Name:", nameField));
        formPanel.add(Box.createVerticalStrut(12));
        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        descriptionScroll.setPreferredSize(new Dimension(300, 90));
        descriptionScroll.setBorder(null);
        formPanel.add(createFormRow("Description:", descriptionScroll));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFormRow("Price (PHP):", priceField));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFormRow("Minimum Guests:", minGuestsCombo));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFormRow("Maximum Guests:", maxGuestsCombo));
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(createFormRow("Location:", locationField));
        formPanel.add(Box.createVerticalStrut(12));
        JScrollPane editInclusionScroll =
            new JScrollPane(editInclusionList);
        editInclusionScroll.setPreferredSize(
            new Dimension(300, 180)
        );
        editInclusionScroll.setBorder(
            BorderFactory.createLineBorder(UITheme.BORDER)
        );
        editInclusionScroll.getVerticalScrollBar().setUnitIncrement(15);
        formPanel.add(createFormRow(
            "Inclusions:",
            editInclusionScroll
        ));

        JScrollPane formScrollPane = new JScrollPane(formPanel);
        formScrollPane.setBorder(null);
        formScrollPane.getVerticalScrollBar().setUnitIncrement(15);

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(UITheme.DEEP_PLUM);
        headerPanel.setBorder(
            BorderFactory.createEmptyBorder(18, 25, 18, 25)
        );
        JLabel headerTitle = new JLabel("Edit Package");
        headerTitle.setFont(new Font("SansSerif", Font.BOLD, 23));
        headerTitle.setForeground(UITheme.WHITE);
        JLabel idLabel = new JLabel(
            "PACKAGE ID: " + selectedPackage.getPackageId()
        );
        idLabel.setFont(UITheme.SMALL_FONT);
        idLabel.setForeground(UITheme.CHAMPAGNE);
        JPanel headerText = new JPanel(new GridLayout(2, 1, 0, 5));
        headerText.setOpaque(false);
        headerText.add(headerTitle);
        headerText.add(idLabel);
        headerPanel.add(headerText, BorderLayout.WEST);

        JPanel editFooter = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 10, 0)
        );
        editFooter.setBackground(UITheme.BACKGROUND);
        editFooter.setBorder(
            BorderFactory.createEmptyBorder(10, 25, 18, 25)
        );

        JButton cancelButton = new JButton("Cancel");
        JButton saveButton = new JButton("Save Changes");

        cancelButton.setUI(new BasicButtonUI());
        cancelButton.setFont(UITheme.SUBHEADING_FONT);
        cancelButton.setForeground(UITheme.DEEP_PLUM);
        cancelButton.setBackground(UITheme.WHITE);
        cancelButton.setPreferredSize(new Dimension(140, 44));
        cancelButton.setFocusPainted(false);
        cancelButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.MUTED_PURPLE, 2),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        saveButton.setUI(new BasicButtonUI());
        saveButton.setFont(UITheme.SUBHEADING_FONT);
        saveButton.setForeground(UITheme.WHITE);
        saveButton.setBackground(UITheme.DEEP_PLUM);
        saveButton.setPreferredSize(new Dimension(160, 44));
        saveButton.setFocusPainted(false);
        saveButton.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(UITheme.CHAMPAGNE, 2),
            BorderFactory.createEmptyBorder(8, 16, 8, 16)
        ));

        cancelButton.addActionListener(e -> editDialog.dispose());

        boolean[] saved = new boolean[] { false };
        saveButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String description = descriptionArea.getText().trim();
                String location = locationField.getText().trim();
                double price = Double.parseDouble(
                    priceField.getText().trim()
                );
                int minGuests = Integer.parseInt(
                    minGuestsCombo.getSelectedItem().toString()
                );
                int maxGuests = Integer.parseInt(
                    maxGuestsCombo.getSelectedItem().toString()
                );

                if (name.isEmpty()
                        || description.isEmpty()
                        || location.isEmpty()
                        || price <= 0
                        || minGuests > maxGuests) {
                    JOptionPane.showMessageDialog(
                        editDialog,
                        "Complete all fields and enter a valid price and guest range.",
                        "Invalid Package Information",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                ArrayList<String> inclusions = new ArrayList<String>();
                for (JTextField inclusionField : editInclusionFields) {
                    String inclusion = inclusionField.getText().trim();
                    if (!inclusion.isEmpty()) {
                        inclusions.add(inclusion);
                    }
                }

                if (inclusions.isEmpty()) {
                    JOptionPane.showMessageDialog(
                        editDialog,
                        "Please provide at least one package inclusion.",
                        "Missing Inclusions",
                        JOptionPane.WARNING_MESSAGE
                    );
                    return;
                }

                selectedPackage.setPackageName(name);
                selectedPackage.setDescription(description);
                selectedPackage.setPrice(price);
                selectedPackage.setMinGuests(minGuests);
                selectedPackage.setMaxGuests(maxGuests);
                selectedPackage.setLocation(location);
                selectedPackage.setInclusions(inclusions);

                data.addActivity("Package updated: " + name);
                FileHandler.saveData(data);
                saved[0] = true;
                editDialog.dispose();

                JOptionPane.showMessageDialog(
                    this,
                    "Package updated successfully.",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
                );
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(
                    editDialog,
                    "Please enter a valid numerical value for the price.",
                    "Invalid Input",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });

        editFooter.add(cancelButton);
        editFooter.add(saveButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(UITheme.BACKGROUND);
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(formScrollPane, BorderLayout.CENTER);
        mainPanel.add(editFooter, BorderLayout.SOUTH);

        editDialog.setContentPane(mainPanel);
        editDialog.setVisible(true);

        return saved[0];
    }

    // FIND PACKAGE
    private WeddingPackage findPackage(String packageId) {

        for (WeddingPackage weddingPackage : data.getPackages()) {

            if (weddingPackage.getPackageId().equalsIgnoreCase(packageId)) {
                return weddingPackage;
            }
        }

        return null;
    }

    // GENERATE PACKAGE ID
    private String createPackageId() {

        int next = data.getPackages().size() + 1;
        String id;

        do {
            id = String.format("WP%03d", next++);
        } while (findPackage(id) != null);

        return id;
    }
}