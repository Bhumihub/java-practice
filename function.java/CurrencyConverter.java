import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CurrencyConverter {
    // Conversion rates (example: 1 USD = 83 INR, 1 USD = 0.85 EUR)
    private static final double USD_TO_INR = 83.0;
    private static final double USD_TO_EUR = 0.85;

    public static void main(String[] args) {
        // Creating the frame
        JFrame frame = new JFrame("Currency Converter");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Creating components
        JLabel label1 = new JLabel("Enter Amount: ");
        JTextField inputAmount = new JTextField(10);
        
        JLabel label2 = new JLabel("From Currency: ");
        String[] currencies = {"USD", "INR", "EUR"};
        JComboBox<String> fromCurrency = new JComboBox<>(currencies);
        
        JLabel label3 = new JLabel("To Currency: ");
        JComboBox<String> toCurrency = new JComboBox<>(currencies);
        
        JButton convertButton = new JButton("Convert");
        JLabel resultLabel = new JLabel("Converted Amount: ");
        JTextField resultField = new JTextField(10);
        resultField.setEditable(false);

        // Adding components to frame
        frame.add(label1);
        frame.add(inputAmount);
        frame.add(label2);
        frame.add(fromCurrency);
        frame.add(label3);
        frame.add(toCurrency);
        frame.add(convertButton);
        frame.add(resultLabel);
        frame.add(resultField);

        // Action listener for the button
        convertButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    // Get the amount from input
                    double amount = Double.parseDouble(inputAmount.getText());

                    // Get the selected currencies
                    String from = (String) fromCurrency.getSelectedItem();
                    String to = (String) toCurrency.getSelectedItem();

                    // Convert the currency
                    double convertedAmount = convertCurrency(amount, from, to);
                    resultField.setText(String.format("%.2f", convertedAmount));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid amount input.");
                }
            }
        });

        // Make the frame visible
        frame.setVisible(true);
    }

    // Method to convert currency
    private static double convertCurrency(double amount, String from, String to) {
        double conversionRate = 1.0;

        if (from.equals("USD") && to.equals("INR")) {
            conversionRate = USD_TO_INR;
        } else if (from.equals("USD") && to.equals("EUR")) {
            conversionRate = USD_TO_EUR;
        } else if (from.equals("INR") && to.equals("USD")) {
            conversionRate = 1 / USD_TO_INR;
        } else if (from.equals("EUR") && to.equals("USD")) {
            conversionRate = 1 / USD_TO_EUR;
        } else if (from.equals("INR") && to.equals("EUR")) {
            conversionRate = (1 / USD_TO_INR) * USD_TO_EUR;
        } else if (from.equals("EUR") && to.equals("INR")) {
            conversionRate = (1 / USD_TO_EUR) * USD_TO_INR;
        }

        return amount * conversionRate;
    }
}
