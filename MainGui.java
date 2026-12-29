import javax.swing.*;
import java.awt.*;

public class MainGui extends JFrame {
    private Flower flower;
    private BouquetSize bouquetSize;
    private Wrapping wrapping;
    private GreetingCard greetingCard;
    private FlowerBouquetSystem system;

    private JComboBox<String> flowerCombo;
    private JSpinner qtySpinner;
    private JComboBox<String> sizeCombo;
    private JComboBox<String> wrapCombo;
    private JCheckBox cardCheckBox;
    private JTextField messageField;
    private JLabel totalLabel;
    private JTextArea customerSummaryArea;
    private JTextArea staffOrdersArea;

    public MainGui() {
        flower = new Flower("Roses", 1, 5.00);
        bouquetSize = new BouquetSize("Small", 10.00);
        wrapping = new Wrapping("Kraft Paper", 5.00);
        greetingCard = new GreetingCard();
        system = new FlowerBouquetSystem(flower, bouquetSize, wrapping, greetingCard);

        setTitle("Flower Bouquet Ordering System");
        setSize(750, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Customer Order", createCustomerPanel());
        tabs.addTab("Shop Staff View", createStaffPanel());

        add(tabs);
    }

    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));

        flowerCombo = new JComboBox<>(new String[] { "Roses", "Sunflowers", "Tulips", "Orchids", "Lilies" });
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        sizeCombo = new JComboBox<>(new String[] { "Small", "Medium", "Large" });
        wrapCombo = new JComboBox<>(new String[] { "Kraft Paper", "Korean Style", "Transparent Wrapping" });
        cardCheckBox = new JCheckBox("Add Greeting Card (+RM 5.00)");
        messageField = new JTextField();
        messageField.setEnabled(false);

        cardCheckBox.addActionListener(e -> messageField.setEnabled(cardCheckBox.isSelected()));

        formPanel.add(new JLabel("Select Flower:"));
        formPanel.add(flowerCombo);
        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(qtySpinner);
        formPanel.add(new JLabel("Bouquet Size:"));
        formPanel.add(sizeCombo);
        formPanel.add(new JLabel("Wrapping Style:"));
        formPanel.add(wrapCombo);
        formPanel.add(cardCheckBox);
        formPanel.add(new JLabel("Greeting Message:"));
        formPanel.add(new JLabel(""));
        formPanel.add(messageField);

        customerSummaryArea = new JTextArea(8, 30);
        customerSummaryArea.setEditable(false);
        customerSummaryArea.setBorder(BorderFactory.createTitledBorder("Order Summary"));

        totalLabel = new JLabel("Total Price: RM 0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JButton calcBtn = new JButton("Calculate Price");
        JButton submitBtn = new JButton("Confirm & Submit Order");
        JButton exitBtn = new JButton("Exit");

        calcBtn.addActionListener(e -> syncSelectionsAndCalculate());
        submitBtn.addActionListener(e -> submitCustomerOrder());
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        btnPanel.add(calcBtn);
        btnPanel.add(submitBtn);
        btnPanel.add(exitBtn);

        bottomPanel.add(totalLabel, BorderLayout.WEST);
        bottomPanel.add(btnPanel, BorderLayout.EAST);

        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(customerSummaryArea), BorderLayout.CENTER);

        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createStaffPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        staffOrdersArea = new JTextArea();
        staffOrdersArea.setEditable(false);
        staffOrdersArea.setBorder(BorderFactory.createTitledBorder("Submitted Customer Orders (For Shop Staff)"));

        panel.add(new JScrollPane(staffOrdersArea), BorderLayout.CENTER);
        return panel;
    }

    private void syncSelectionsAndCalculate() {
        String selectedFlower = (String) flowerCombo.getSelectedItem();
        int qty = (Integer) qtySpinner.getValue();
        double flowerUnitPrice = getFlowerUnitPrice(selectedFlower);
        flower.customizeBouquet(selectedFlower, qty, flowerUnitPrice);

        String selectedSize = (String) sizeCombo.getSelectedItem();
        bouquetSize.selectSize(selectedSize, getSizePrice(selectedSize));

        String selectedWrap = (String) wrapCombo.getSelectedItem();
        wrapping.setWrapStyle(selectedWrap);
        wrapping.setPrice(getWrapPrice(selectedWrap));

        boolean hasCard = cardCheckBox.isSelected();
        greetingCard.addGreetingCard(hasCard, messageField.getText(), hasCard ? 5.00 : 0.0);

        double total = system.calculateTotalPrice();
        totalLabel.setText("Total Price: RM " + String.format("%.2f", total));
    }

    private void submitCustomerOrder() {
        syncSelectionsAndCalculate();
        system.confirmOrder();

        customerSummaryArea.setText(system.getOrder().getSummary());
        refreshStaffOrdersView();

        JOptionPane.showMessageDialog(
                this,
                "Order confirmed and sent to Shop Staff!",
                "Order Submitted",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void refreshStaffOrdersView() {
        StringBuilder allOrders = new StringBuilder();
        int index = 1;
        for (BouquetOrder o : system.getSubmittedOrders()) {
            allOrders.append("=== Order #").append(index++).append(" ===\n")
                    .append(o.getSummary())
                    .append("\n\n");
        }
        staffOrdersArea.setText(allOrders.toString());
    }

    private double getFlowerUnitPrice(String type) {
        switch (type) {
            case "Roses":
                return 5.00;
            case "Sunflowers":
                return 6.00;
            case "Tulips":
                return 5.50;
            case "Orchids":
                return 8.00;
            case "Lilies":
                return 7.00;
            default:
                return 5.00;
        }
    }

    private double getSizePrice(String size) {
        switch (size) {
            case "Small":
                return 10.00;
            case "Medium":
                return 20.00;
            case "Large":
                return 35.00;
            default:
                return 10.00;
        }
    }

    private double getWrapPrice(String wrap) {
        switch (wrap) {
            case "Kraft Paper":
                return 5.00;
            case "Korean Style":
                return 10.00;
            case "Transparent Wrapping":
                return 4.00;
            default:
                return 5.00;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGui().setVisible(true));
    }
}
