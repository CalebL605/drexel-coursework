package gui;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import observer.CalculatorObserver;
import observer.CalculatorSubject;

public class CalculatorView extends JFrame implements CalculatorSubject {
    // Attributes
    private List<CalculatorObserver> observers; // List of observers to notify when the calculator state changes
    private DisplayPanel displayPanel;          // Panel to display the current input and result
    private String[] buttonLabels = {           // Labels for the calculator buttons
        "1", "2", "3", "+",
        "4", "5", "6", "-",
        "7", "8", "9", "*",
        "0", "=", "C", "/"
    };

    // Constructor
    public CalculatorView() {
        // Initialize the list of observers and the display panel
        observers = new ArrayList<>();
        displayPanel = new DisplayPanel();

        // Set up the main frame properties
        setTitle("Calculator Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        setResizable(false);

        // Create the top panel to hold the display and add it to the frame
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        topPanel.add(displayPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        // Create the button panel with a grid layout and add buttons to it
        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        for (String label : buttonLabels) {
            // Create buttons based on the button labels
            JButton button = new JButton(label);
            button.setFont(new Font("Arial", Font.BOLD, 18));
            button.setPreferredSize(new Dimension(70, 50));
            // Add an action listener to each button to notify observers when clicked
            button.addActionListener(e -> notifyObservers(label));
            buttonPanel.add(button);
        }

        // Add the button panel to the center of the frame and pack the components
        add(buttonPanel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(null);
    }

    // Add observer to the list of observers
    @Override
    public void addObserver(CalculatorObserver observer) {
        observers.add(observer);
    }

    // Remove observer from the list of observers
    @Override
    public void removeObserver(CalculatorObserver observer) {
        observers.remove(observer);
    }

    // Notify all observers of a change in the button input
    @Override
    public void notifyObservers(String input) {
        for (CalculatorObserver observer : observers) {
            observer.update(input);
        }
    }

    // Method to get the display panel for updating the display text
    public DisplayPanel getDisplayPanel() {
        return displayPanel;
    }

}
