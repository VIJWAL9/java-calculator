import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculatorApp extends JFrame implements ActionListener {
    
    // Calculator components
    private JTextField display;
    private JButton[] numberButtons;
    private JButton[] functionButtons;
    private JButton addButton, subButton, mulButton, divButton;
    private JButton decButton, equButton, delButton, clrButton, negButton;
    
    private JPanel panel;
    
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    
    public CalculatorApp() {
        initializeCalculator();
    }
    
    private void initializeCalculator() {
        // Frame setup
        setTitle("Java Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 550);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Initialize components
        display = new JTextField();
        display.setBounds(50, 25, 300, 50);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBackground(Color.WHITE);
        
        // Initialize buttons
        initializeButtons();
        
        // Panel setup
        panel = new JPanel();
        panel.setBounds(50, 100, 300, 350);
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(Color.LIGHT_GRAY);
        
        // Add buttons to panel
        addButtonsToPanel();
        
        // Add components to frame
        setLayout(null);
        add(display);
        add(panel);
        
        setVisible(true);
    }
    
    private void initializeButtons() {
        // Number buttons (0-9)
        numberButtons = new JButton[10];
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].setFont(new Font("Arial", Font.BOLD, 18));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setBackground(Color.WHITE);
        }
        
        // Function buttons
        addButton = createFunctionButton("+", Color.ORANGE);
        subButton = createFunctionButton("-", Color.ORANGE);
        mulButton = createFunctionButton("×", Color.ORANGE);
        divButton = createFunctionButton("÷", Color.ORANGE);
        decButton = createFunctionButton(".", Color.WHITE);
        equButton = createFunctionButton("=", Color.GREEN);
        delButton = createFunctionButton("DEL", Color.RED);
        clrButton = createFunctionButton("AC", Color.RED);
        negButton = createFunctionButton("±", Color.WHITE);
    }
    
    private JButton createFunctionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.addActionListener(this);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        return button;
    }
    
    private void addButtonsToPanel() {
        // First row
        panel.add(clrButton);
        panel.add(delButton);
        panel.add(negButton);
        panel.add(divButton);
        
        // Second row
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        
        // Third row
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        
        // Fourth row
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(addButton);
        
        // Fifth row
        panel.add(numberButtons[0]);
        panel.add(decButton);
        panel.add(equButton);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // Number buttons
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                display.setText(display.getText().concat(String.valueOf(i)));
            }
        }
        
        // Decimal button
        if (e.getSource() == decButton) {
            if (!display.getText().contains(".")) {
                display.setText(display.getText().concat("."));
            }
        }
        
        // Arithmetic operations
        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '+';
            display.setText("");
        }
        
        if (e.getSource() == subButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '-';
            display.setText("");
        }
        
        if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '*';
            display.setText("");
        }
        
        if (e.getSource() == divButton) {
            num1 = Double.parseDouble(display.getText());
            operator = '/';
            display.setText("");
        }
        
        // Equals button
        if (e.getSource() == equButton) {
            num2 = Double.parseDouble(display.getText());
            calculateResult();
        }
        
        // Clear button
        if (e.getSource() == clrButton) {
            display.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
        }
        
        // Delete button
        if (e.getSource() == delButton) {
            String currentText = display.getText();
            if (!currentText.isEmpty()) {
                display.setText(currentText.substring(0, currentText.length() - 1));
            }
        }
        
        // Negate button
        if (e.getSource() == negButton) {
            String currentText = display.getText();
            if (!currentText.isEmpty() && !currentText.equals("0")) {
                try {
                    double temp = Double.parseDouble(currentText);
                    temp *= -1;
                    // Remove trailing .0 if it's an integer
                    if (temp == (long) temp) {
                        display.setText(String.valueOf((long) temp));
                    } else {
                        display.setText(String.valueOf(temp));
                    }
                } catch (NumberFormatException ex) {
                    // Handle error
                    display.setText("Error");
                }
            }
        }
    }
    
    private void calculateResult() {
        try {
            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        display.setText("Error: Div by 0");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }
            
            // Format result to remove trailing .0 if it's an integer
            if (result == (long) result) {
                display.setText(String.valueOf((long) result));
            } else {
                // Format to avoid too many decimal places
                String resultStr = String.valueOf(result);
                if (resultStr.length() > 10) {
                    resultStr = String.format("%.8f", result).replaceAll("0*$", "").replaceAll("\\.$", "");
                }
                display.setText(resultStr);
            }
            
            num1 = result;
            
        } catch (Exception ex) {
            display.setText("Error");
        }
    }
    
    public static void main(String[] args) {
        // Simple main method without look and feel
        SwingUtilities.invokeLater(() -> new CalculatorApp());
    }
}