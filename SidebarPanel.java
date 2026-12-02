
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.plaf.basic.BasicButtonUI;

public class SidebarPanel extends JPanel {

    private Consumer<String> pageListener;
    private JButton activeButton;

    public SidebarPanel(Consumer<String> pageListener) {

        this.pageListener = pageListener;

        setPreferredSize(new Dimension(235, 0));
        setBackground(UITheme.DEEP_PLUM);
        setLayout(new BorderLayout());

        JPanel logoPanel = new JPanel(new GridLayout(2, 1, 0, 8));
        logoPanel.setBackground(UITheme.DEEP_PLUM);
        logoPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                0, 0, 1, 0, UITheme.MUTED_PURPLE),
                        BorderFactory.createEmptyBorder(38, 20, 38, 20)
                )
        );

        JLabel logo = new JLabel("WEDDING", SwingConstants.CENTER);
        logo.setFont(new Font("SansSerif", Font.BOLD, 26));
        logo.setForeground(UITheme.CHAMPAGNE);

        JLabel subtitle = new JLabel(
                "MANAGEMENT SYSTEM",
                SwingConstants.CENTER);
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 10));
        subtitle.setForeground(UITheme.LIGHT_LAVENDER);

        logoPanel.add(logo);
        logoPanel.add(subtitle);
        
        JPanel navigationPanel = new JPanel();
        navigationPanel.setLayout(
                new BoxLayout(navigationPanel, BoxLayout.Y_AXIS));
        navigationPanel.setBackground(UITheme.DEEP_PLUM);
        navigationPanel.setBorder(
                BorderFactory.createEmptyBorder(18, 14, 18, 14)
        );

        addNavigationButton(navigationPanel, "Dashboard");
        addNavigationButton(navigationPanel, "Packages");
        addNavigationButton(navigationPanel, "Customers");
        addNavigationButton(navigationPanel, "Bookings");

        JLabel footer = new JLabel(
                "Elegant Wedding Management",
                SwingConstants.CENTER);
        footer.setFont(UITheme.SMALL_FONT);
        footer.setForeground(UITheme.LIGHT_LAVENDER);
        footer.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(
                                1, 0, 0, 0, UITheme.MUTED_PURPLE),
                        BorderFactory.createEmptyBorder(15, 10, 25, 10)
                )
        );

        add(logoPanel, BorderLayout.NORTH);
        add(navigationPanel, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);
    }

    private void addNavigationButton(
            JPanel panel, String pageName) {

        JButton button = new JButton(pageName);

        button.setUI(new BasicButtonUI());

        button.setFont(UITheme.SUBHEADING_FONT);
        button.setForeground(UITheme.LIGHT_LAVENDER);
        button.setBackground(UITheme.DEEP_PLUM);
        button.setHorizontalAlignment(SwingConstants.CENTER);
        button.setFocusPainted(false);
        button.setBorderPainted(true);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setRolloverEnabled(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                UITheme.MUTED_PURPLE, 1, true),
                        BorderFactory.createEmptyBorder(
                                13, 17, 13, 10)
                )
        );
        Dimension buttonSize = new Dimension(207, 82);
        button.setMinimumSize(buttonSize);
        button.setPreferredSize(buttonSize);
        button.setMaximumSize(buttonSize);
        button.addActionListener(e -> {
            setActiveButton(button);
            pageListener.accept(pageName);
        });

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                if (button != activeButton) {
                    button.setBackground(Color.decode("#765F83"));
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {

                if (button != activeButton) {
                    button.setBackground(UITheme.DEEP_PLUM);
                }
            }
        });
        if (panel.getComponentCount() > 0) {
            panel.add(Box.createVerticalStrut(10));
        }
        panel.add(button);

        if (pageName.equals("Dashboard")) {
            setActiveButton(button);
        }
    }

    private void setActiveButton(JButton button) {
        if (activeButton != null) {
            activeButton.setBackground(UITheme.DEEP_PLUM);
            activeButton.setForeground(UITheme.LIGHT_LAVENDER);

            activeButton.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    UITheme.MUTED_PURPLE, 1, true),
                            BorderFactory.createEmptyBorder(
                                    13, 17, 13, 10)
                    )
            );
        }

        activeButton = button;

        activeButton.setBackground(UITheme.LIGHT_LAVENDER);
        activeButton.setForeground(UITheme.DEEP_PLUM);

        activeButton.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                UITheme.CHAMPAGNE, 2, true),
                        BorderFactory.createEmptyBorder(
                                12, 16, 12, 9)
                )
        );
    }
}