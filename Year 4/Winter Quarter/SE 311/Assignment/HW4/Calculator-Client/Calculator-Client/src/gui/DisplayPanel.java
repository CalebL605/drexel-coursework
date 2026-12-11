package gui;

import javax.swing.*;
import java.awt.*;

public class DisplayPanel extends JTextField{
    // Constructor to initialize the display panel
    public DisplayPanel() {
        setEditable(false);
        setHorizontalAlignment(JTextField.RIGHT);
        setFont(new Font("Arial", Font.BOLD, 24));
        setPreferredSize(new Dimension(300, 50));
        setText("");
    }

    // Method to update the text displayed on the calculator
    public void setDisplayText(String text) {
        setText(text);
    }

    // Method to get the current text displayed on the calculator
    public String getDisplayText() {
        return getText();
    }
}
