
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

public class UITheme {

    // ==============================
    // COLOR PALETTE
    // ==============================

    public static final Color BACKGROUND =
            Color.decode("#F8F5F9");

    public static final Color LIGHT_LAVENDER =
            Color.decode("#EEE5F3");

    public static final Color DUSTY_LAVENDER =
            Color.decode("#D2BEDF");

    public static final Color MUTED_PURPLE =
            Color.decode("#A18AB8");

    public static final Color DEEP_PLUM =
            Color.decode("#60476F");

    public static final Color CHAMPAGNE =
            Color.decode("#D8BD8C");

    public static final Color WHITE =
            Color.WHITE;

    public static final Color TEXT_PRIMARY =
            Color.decode("#332B38");

    public static final Color TEXT_SECONDARY =
            Color.decode("#746A7B");

    public static final Color BORDER =
            Color.decode("#C8B3D8");

    public static final Color TABLE_ALT =
            Color.decode("#FAF7FC");

    public static final Color SUCCESS =
            Color.decode("#638B70");

    public static final Color DANGER =
            Color.decode("#B85F69");

    // ==============================
    // FONT STYLES
    // ==============================

    public static final Font TITLE_FONT =
            new Font("SansSerif", Font.BOLD, 27);

    public static final Font HEADING_FONT =
            new Font("SansSerif", Font.BOLD, 19);

    public static final Font SUBHEADING_FONT =
            new Font("SansSerif", Font.BOLD, 14);

    public static final Font BODY_FONT =
            new Font("SansSerif", Font.PLAIN, 13);

    public static final Font SMALL_FONT =
            new Font("SansSerif", Font.PLAIN, 11);


    // ==============================
    // BUTTON STYLING
    // ==============================

    public static JButton primaryButton(String text) {

        JButton button = new JButton(text);
        setActionButtonSize(button);
        button.setFont(SUBHEADING_FONT);
        button.setForeground(LIGHT_LAVENDER);
        button.setBackground(DEEP_PLUM);
        button.setFocusPainted(false);
        button.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(MUTED_PURPLE, 2, true),
                        new EmptyBorder(10, 20, 10, 20)));

        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(Color.decode("#765B86"));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(DEEP_PLUM);
            }
        });

        return button;
    }

    public static JButton secondaryButton(String text) {

        JButton button = new JButton(text);

        setActionButtonSize(button);
        button.setFont(SUBHEADING_FONT);
        button.setForeground(DEEP_PLUM);
        button.setBackground(LIGHT_LAVENDER);
        button.setFocusPainted(false);
        button.setBorder(new LineBorder(MUTED_PURPLE, 2, true));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {
                button.setBackground(DUSTY_LAVENDER);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                button.setBackground(LIGHT_LAVENDER);
            }
        });

        return button;
    }

    public static void setActionButtonSize(JButton button) {
        Dimension size = new Dimension(160, 44);
        button.setMinimumSize(size);
        button.setPreferredSize(size);
        button.setMaximumSize(size);
    }

    // ==============================
    // TEXT FIELD STYLING
    // ==============================

    public static void styleTextField(JTextField field) {

        field.setFont(BODY_FONT);
        field.setForeground(TEXT_PRIMARY);
        field.setBackground(WHITE);
        field.setCaretColor(DEEP_PLUM);

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(MUTED_PURPLE, 2, true),
                        new EmptyBorder(9, 12, 9, 12)));
    }

    public static void stylePanel(JPanel panel) {
        panel.setBackground(BACKGROUND);
        panel.setBorder(
                new LineBorder(BORDER, 1, true));
    }

    private UITheme() {
    }
}