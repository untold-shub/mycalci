import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleCalculator implements ActionListener {

    // Main components
    JFrame frame;
    JTextField displayField;
    JPanel buttonPanel;

    // Variables for calculation logic
    double num1 = 0, num2 = 0, result = 0;
    char operator;

    // Button labels
    String[] buttonLabels = {
        "7", "8", "9", "/",
        "4", "5", "6", "*",
        "1", "2", "3", "-",
        "C", "0", "=", "+"
    };

    // Constructor to set up the GUI
    public SimpleCalculator() {
        frame = new JFrame("Simple Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLayout(new BorderLayout(10, 10)); // Use BorderLayout for overall layout

        // 1. Display Field (Top)
        displayField = new JTextField();
        displayField.setEditable(false);
        displayField.setFont(new Font("SansSerif", Font.BOLD, 30));
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setPreferredSize(new Dimension(400, 60));
        displayField.setText("0"); // Initialize with 0

        // 2. Button Panel (Center)
        buttonPanel = new JPanel();
        // Use a 4x4 Grid Layout for the buttons
        buttonPanel.setLayout(new GridLayout(4, 4, 10, 10)); 

        // Create and add buttons
        for (String label : buttonLabels) {
            JButton button = new JButton(label);
            button.setFont(new Font("SansSerif", Font.BOLD, 20));
            button.addActionListener(this); // Register the action listener
            
            // Set different colors for operations and the equals button for a better look
            if (label.matches("[0-9]|\\.")) {
                button.setBackground(Color.WHITE); // Digits are white
            } else if (label.equals("=")) {
                button.setBackground(Color.GREEN); // Equals is green
            } else if (label.equals("C")) {
                button.setBackground(Color.RED); // Clear is red
            } else {
                button.setBackground(Color.ORANGE); // Operations are orange
            }
            button.setForeground(Color.BLACK);
            buttonPanel.add(button);
        }

        // Add components to the frame
        frame.add(displayField, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        
        // Add a little padding/border to the main panel
        frame.getRootPane().setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        frame.setVisible(true);
    }

    // Main method to run the application
    public static void main(String[] args) {
        // Run the GUI creation on the Event Dispatch Thread (standard practice)
        SwingUtilities.invokeLater(SimpleCalculator::new);
    }

    // Action handling for all buttons
    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand(); // Get the button label

        // Handle Digits
        if (command.matches("[0-9]")) {
            if (displayField.getText().equals("0") || displayField.getText().equals(String.valueOf(result))) {
                displayField.setText(command);
            } else {
                displayField.setText(displayField.getText() + command);
            }
        } 
        
        // Handle Operators
        else if (command.matches("[+\\-*/]")) {
            num1 = Double.parseDouble(displayField.getText());
            operator = command.charAt(0);
            displayField.setText(""); // Clear display for the next number
        } 
        
        // Handle Clear
        else if (command.equals("C")) {
            num1 = num2 = result = 0;
            operator = ' ';
            displayField.setText("0");
        } 
        
        // Handle Equals
        else if (command.equals("=")) {
            if (operator != ' ') {
                try {
                    num2 = Double.parseDouble(displayField.getText());
                    switch (operator) {
                        case '+': result = num1 + num2; break;
                        case '-': result = num1 - num2; break;
                        case '*': result = num1 * num2; break;
                        case '/': 
                            if (num2 != 0) {
                                result = num1 / num2;
                            } else {
                                displayField.setText("Error: Div by 0");
                                return;
                            }
                            break;
                    }
                    // Display the result
                    displayField.setText(String.valueOf(result));
                    // Reset operator so that subsequent number entry starts a new calculation
                    operator = ' '; 
                } catch (NumberFormatException ex) {
                    displayField.setText("Error");
                }
            }
        }
    }
}
