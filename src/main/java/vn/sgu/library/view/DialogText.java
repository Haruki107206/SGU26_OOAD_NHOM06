package vn.sgu.library.view;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.UIManager;
import java.awt.Dimension;

public final class DialogText {
    private DialogText() { }

    public static JComponent wrap(String message) {
        JTextArea text = new JTextArea(message);
        text.setEditable(false);
        text.setOpaque(false);
        text.setLineWrap(true);
        text.setWrapStyleWord(true);
        if (UIManager.getFont("OptionPane.messageFont") != null) {
            text.setFont(UIManager.getFont("OptionPane.messageFont"));
        }
        if (UIManager.getColor("OptionPane.messageForeground") != null) {
            text.setForeground(UIManager.getColor("OptionPane.messageForeground"));
        }

        var metrics = text.getFontMetrics(text.getFont());
        int longestLine = message.lines().mapToInt(metrics::stringWidth).max().orElse(0);
        int maxWidth = 38 * metrics.charWidth('m');
        // Leave room for glyph rounding at higher display scales when the view wraps long words.
        int rightPadding = longestLine > maxWidth ? 32 : 0;
        text.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, rightPadding));
        int width = Math.min(longestLine + 8, maxWidth) + rightPadding;
        int maxHeight = 9 * metrics.getHeight();
        text.setSize(width, maxHeight);
        int height = text.getPreferredSize().height;
        if (height <= maxHeight) {
            text.setPreferredSize(new Dimension(width, height));
            text.setFocusable(false);
            return text;
        }

        JScrollPane scroll = new JScrollPane(text, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setPreferredSize(new Dimension(
                width + scroll.getVerticalScrollBar().getPreferredSize().width, maxHeight));
        text.setCaretPosition(0);
        return scroll;
    }
}
