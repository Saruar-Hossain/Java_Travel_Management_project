



import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

class BaseFrame extends JFrame {
    public BaseFrame() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
    }

    public void styleComponent(JComponent component, Font font, Color bgColor, Color fgColor) {
        component.setFont(font);
        component.setBackground(bgColor);
        component.setForeground(fgColor);
    }
}

public class TravelManagementSystem extends BaseFrame {
    private JTextField subTotalField, taxField, totalField;
    private JTextField firstNameField, surnameField, addressField, postcodeField, telephoneField, emailField;

    public TravelManagementSystem() {
        setTitle("Travel Management System");

        JLabel titleLabel = new JLabel("Travel Management System", SwingConstants.CENTER);
        styleComponent(titleLabel, new Font("Arial", Font.BOLD, 28), new Color(30, 144, 255), Color.WHITE);
        titleLabel.setOpaque(true);
        titleLabel.setBackground(new Color(30, 144, 255));
        add(titleLabel, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(1, 2));
        add(mainPanel, BorderLayout.CENTER);

        JPanel personalInfoPanel = createPersonalInfoPanel();
        JPanel travelInfoPanel = createTravelInfoPanel();
        mainPanel.add(personalInfoPanel);
        mainPanel.add(travelInfoPanel);

        JPanel flightPanel = createFlightPanel();
        add(flightPanel, BorderLayout.SOUTH);

        JPanel billingPanel = createBillingPanel();
        add(billingPanel, BorderLayout.EAST);

        setVisible(true);
    }

    private JPanel createPersonalInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Personal Information"));
        panel.setBackground(Color.LIGHT_GRAY);

        panel.add(new JLabel("Firstname:"));
        firstNameField = new JTextField();
        panel.add(firstNameField);

        panel.add(new JLabel("Surname:"));
        surnameField = new JTextField();
        panel.add(surnameField);

        panel.add(new JLabel("Address:"));
        addressField = new JTextField();
        panel.add(addressField);

        panel.add(new JLabel("Post Code:"));
        postcodeField = new JTextField();
        panel.add(postcodeField);

        panel.add(new JLabel("Telephone:"));
        telephoneField = new JTextField();
        panel.add(telephoneField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        return panel;
    }

    private JPanel createTravelInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Travel Information"));
        panel.setBackground(Color.LIGHT_GRAY);

        panel.add(new JLabel("Departure Point:"));
        panel.add(new JComboBox<>(new String[]{"U.S.", "Thailand", "France", "Italy"}));

        panel.add(new JLabel("Destination:"));
        panel.add(new JComboBox<>(new String[]{"Thailand - 7 Days in Bangkok", "France - 5 Days in Paris", "U.S. - 6 Days in Las Vegas","Italy - 4 Days in Rome"}));

        panel.add(new JLabel("Accommodation:"));
        panel.add(new JComboBox<>(new String[]{"Single", "Double", "Family"}));

        panel.add(new JLabel("Extra Services:"));
        JPanel servicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        servicePanel.setBackground(Color.LIGHT_GRAY);
        servicePanel.add(new JCheckBox("Airport Tax Paid"));
        servicePanel.add(new JCheckBox("Travel Insurance Paid"));
        panel.add(servicePanel);

        return panel;
    }

    private JPanel createFlightPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(2, 3, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Flight Information"));
        panel.setBackground(Color.YELLOW);

        panel.add(new JLabel("Flight:"));
        ButtonGroup flightGroup = new ButtonGroup();
        JRadioButton standardFlight = new JRadioButton("Standard");
        JRadioButton economyFlight = new JRadioButton("Economy");
        JRadioButton firstClassFlight = new JRadioButton("First Class");
        flightGroup.add(standardFlight);
        flightGroup.add(economyFlight);
        flightGroup.add(firstClassFlight);
        panel.add(standardFlight);
        panel.add(economyFlight);
        panel.add(firstClassFlight);

        panel.add(new JLabel("Ticket:"));
        ButtonGroup ticketGroup = new ButtonGroup();
        JRadioButton singleTicket = new JRadioButton("Single");
        JRadioButton returnTicket = new JRadioButton("Return");
        ticketGroup.add(singleTicket);
        ticketGroup.add(returnTicket);
        panel.add(singleTicket);
        panel.add(returnTicket);

        return panel;
    }

    private JPanel createBillingPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 5, 5));
        panel.setBorder(BorderFactory.createTitledBorder("Billing"));
        panel.setBackground(Color.LIGHT_GRAY);

        panel.add(new JLabel("Sub Total:"));
        subTotalField = new JTextField();
        panel.add(subTotalField);

        panel.add(new JLabel("Tax:"));
        taxField = new JTextField();
        panel.add(taxField);

        panel.add(new JLabel("Total:"));
        totalField = new JTextField();
        totalField.setEditable(false);
        panel.add(totalField);

        JButton calculateButton = new JButton("Calculate Total");
        calculateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculateTotal();
            }
        });
        panel.add(calculateButton);

        JButton receiptButton = new JButton("Generate Receipt");
        receiptButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateReceipt();
            }
        });
        panel.add(receiptButton);

        JButton currencyButton = new JButton("Currency Exchange");
        currencyButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                new CurrencyExchangeFrame();
            }
        });
        panel.add(currencyButton);

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        panel.add(exitButton);

        return panel;
    }

    private void calculateTotal() {
        try {
            double subTotal = Double.parseDouble(subTotalField.getText().isEmpty() ? "0" : subTotalField.getText());
            double tax = Double.parseDouble(taxField.getText().isEmpty() ? "0" : taxField.getText());
            double total = subTotal + tax;

            totalField.setText(String.format("$%.2f", total));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for Sub Total and Tax.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void generateReceipt() {
        try {
            double subTotal = Double.parseDouble(subTotalField.getText().isEmpty() ? "0" : subTotalField.getText());
            double tax = Double.parseDouble(taxField.getText().isEmpty() ? "0" : taxField.getText());
            double total = subTotal + tax;

            String firstName = firstNameField.getText().trim();
            String surname = surnameField.getText().trim();
            String address = addressField.getText().trim();
            String postcode = postcodeField.getText().trim();
            String telephone = telephoneField.getText().trim();

            if (firstName.isEmpty() || surname.isEmpty() || address.isEmpty() || postcode.isEmpty() || telephone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all personal information fields.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
            String formattedDateTime = now.format(formatter);

            String receiptText = "---------- Receipt ----------\n" +
                    "Date & Time: " + formattedDateTime + "\n" +
                    "Name: " + firstName + " " + surname + "\n" +
                    "Address: " + address + "\n" +
                    "Post Code: " + postcode + "\n" +
                    "Telephone: " + telephone + "\n\n" +
                    "Sub Total: " + String.format("$%.2f", subTotal) + "\n" +
                    "Tax: " + String.format("$%.2f", tax) + "\n" +
                    "-----------------------------\n" +
                    "Total: " + String.format("$%.2f", total) + "\n" +
                    "-----------------------------\n" +
                    "Thank you for using our service!";

            new ReceiptFrame(receiptText);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for Sub Total and Tax.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        new TravelManagementSystem();
    }
}

class ReceiptFrame extends BaseFrame {
    public ReceiptFrame(String receiptText) {
        setTitle("Receipt");

        JTextArea receiptArea = new JTextArea(receiptText);
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        add(new JScrollPane(receiptArea), BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setSize(400, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}

class CurrencyExchangeFrame extends BaseFrame {
    private JComboBox<String> fromCurrency;
    private JComboBox<String> toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;

    private Map<String, Double> exchangeRates;

    public CurrencyExchangeFrame() {
        setTitle("Currency Exchange");

        exchangeRates = new HashMap<>();
        exchangeRates.put("USD", 1.0);
        exchangeRates.put("EUR", 0.85);
        exchangeRates.put("GBP", 0.75);
        exchangeRates.put("JPY", 110.0);
        exchangeRates.put("AUD", 1.35);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createTitledBorder("Currency Exchange"));
        panel.setBackground(Color.LIGHT_GRAY);

        panel.add(new JLabel("From:"));
        fromCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        panel.add(fromCurrency);

        panel.add(new JLabel("To:"));
        toCurrency = new JComboBox<>(exchangeRates.keySet().toArray(new String[0]));
        panel.add(toCurrency);

        panel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        panel.add(amountField);

        JButton convertButton = new JButton("Convert");
        convertButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertCurrency();
            }
        });
        panel.add(convertButton);

        JButton exitButton = new JButton("Exit");
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        panel.add(exitButton);

        panel.add(new JLabel("Converted Amount:"));
        resultLabel = new JLabel("");
        panel.add(resultLabel);

        add(panel, BorderLayout.CENTER);

        setSize(400, 300);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void convertCurrency() {
        try {
            String from = (String) fromCurrency.getSelectedItem();
            String to = (String) toCurrency.getSelectedItem();
            double amount = Double.parseDouble(amountField.getText().trim());

            if (amount < 0) {
                JOptionPane.showMessageDialog(this, "Please enter a positive amount.", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            double usdAmount = amount / exchangeRates.get(from);
            double convertedAmount = usdAmount * exchangeRates.get(to);

            resultLabel.setText(String.format("%.2f %s", convertedAmount, to));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount.", "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

