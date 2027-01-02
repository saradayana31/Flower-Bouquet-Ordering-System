import java.awt.*;
import java.io.File;
import java.net.URL;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class MainGui extends JFrame {
    private static final int MAX_GREETING_CHARS = 50;

    private Flower flower;
    private BouquetSize bouquetSize;
    private Wrapping wrapping;
    private GreetingCard greetingCard;
    private FlowerBouquetSystem system;

    // Legacy controls & parallel arrays kept commented for reference
    // private JComboBox<String> flowerCombo;
    // private JComboBox<String> sizeCombo;
    // private JComboBox<String> wrapCombo;
    // private ButtonGroup flowerGroup;
    // private JButton confirmOrderBtn;
    // private final String[] flowerNames = { "Rose", "Sunflower", "Tulip", "Orchid", "Lily" };
    // private final String[] flowerFiles = { "roses.png", "sunflower.png", "tulips.png", "orchids.png", "lilies.png" };
    // private final double[] flowerPrices = { 5.00, 6.00, 5.50, 8.00, 7.00 };

    // [ARRAY] Catalog pilihan bunga (BouquetOption[])
    private final BouquetOption[] flowerOptions = {
            new BouquetOption("Rose", "roses.png", 5.00),
            new BouquetOption("Sunflower", "sunflower.png", 6.00),
            new BouquetOption("Tulip", "tulips.png", 5.50),
            new BouquetOption("Orchid", "orchids.png", 8.00),
            new BouquetOption("Lily", "lilies.png", 7.00)
    };

    // [ARRAY] Catalog pilihan saiz sejambak (BouquetOption[])
    private final BouquetOption[] sizeOptions = {
            new BouquetOption("Small", "small.png", 10.00),
            new BouquetOption("Medium", "medium.png", 20.00),
            new BouquetOption("Large", "large.png", 35.00)
    };

    // [ARRAY] Catalog pilihan wrapping (BouquetOption[])
    private final BouquetOption[] wrapOptions = {
            new BouquetOption("Kraft Paper", "Kraft.jpg", 5.00),
            new BouquetOption("Korean Style", "Korean.png", 10.00),
            new BouquetOption("Transparent Wrapping", "Transparent.png", 4.00)
    };

    // [ARRAY] Koleksi checkbox UI untuk pilihan bunga, saiz, dan wrapping
    private JCheckBox[] flowerChecks;
    private JCheckBox[] sizeChecks;
    private JCheckBox[] wrapChecks;
    private ButtonGroup sizeGroup;
    private ButtonGroup wrapGroup;
    private boolean isResetting = false;

    private JSpinner qtySpinner;
    private JCheckBox cardCheckBox;
    private JTextField messageField;
    private JLabel charCountLabel;

    private JLabel totalLabel;
    private JTextArea customerSummaryArea;
    private JTextArea staffOrdersArea;
    private JButton resetBtn;
    private String lastFlowerBreakdown = "";

    public MainGui() {
        flower = new Flower("Roses", 1, 5.00);
        bouquetSize = new BouquetSize("Small", 10.00);
        wrapping = new Wrapping("Kraft Paper", 5.00);
        greetingCard = new GreetingCard();
        system = new FlowerBouquetSystem(flower, bouquetSize, wrapping, greetingCard);

        setTitle("Flower Bouquet Ordering System");
        setSize(960, 840);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Customer Order", createCustomerPanel());
        tabs.addTab("Shop Staff View", createStaffPanel());

        add(tabs);
    }

    private JPanel createCustomerPanel() {
        JPanel mainContainer = new JPanel();
        mainContainer.setLayout(new BoxLayout(mainContainer, BoxLayout.Y_AXIS));
        mainContainer.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));

        // 1. Select Flower (multiple choice + images)
        JLabel flowerTitle = new JLabel("Select Flower:");
        flowerTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContainer.add(flowerTitle);
        mainContainer.add(Box.createVerticalStrut(4));

        JPanel flowerGrid = new JPanel(new GridLayout(1, flowerOptions.length, 8, 8));
        flowerGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        // [ARRAY] Checkbox bunga untuk pemilihan berganda
        flowerChecks = new JCheckBox[flowerOptions.length];
        for (int i = 0; i < flowerOptions.length; i++) {
            BouquetOption opt = flowerOptions[i];
            JCheckBox cb = new JCheckBox(
                    opt.getName() + " (RM " + String.format("%.2f", opt.getPrice()) + ")");
            flowerChecks[i] = cb;

            JLabel imgLabel = createImageBox(opt.getImageFile(), 150, 110);
            JPanel card = new JPanel(new BorderLayout(4, 4));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            card.add(cb, BorderLayout.NORTH);
            card.add(imgLabel, BorderLayout.CENTER);

            cb.addActionListener(e -> ensureAtLeastOneFlower());
            flowerGrid.add(card);
        }
        flowerChecks[0].setSelected(true);
        mainContainer.add(flowerGrid);
        mainContainer.add(Box.createVerticalStrut(8));

        // 2. Quantity (aligned left, inline with Select Flower & Bouquet Size)
        JPanel qtyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 2));
        qtyRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        qtyRow.add(new JLabel("Quantity:  "));
        qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
        qtySpinner.setPreferredSize(new Dimension(72, 26));
        qtyRow.add(qtySpinner);
        qtyRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, qtyRow.getPreferredSize().height));
        mainContainer.add(qtyRow);
        mainContainer.add(Box.createVerticalStrut(6));

        // Legacy right-aligned quantity row kept commented for reference
        // JPanel qtyRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 2));

        // 3. Bouquet Size (single choice + images)
        JLabel sizeTitle = new JLabel("Bouquet Size:");
        sizeTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContainer.add(sizeTitle);
        mainContainer.add(Box.createVerticalStrut(4));

        JPanel sizeGrid = new JPanel(new GridLayout(1, sizeOptions.length, 10, 8));
        sizeGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        // [ARRAY] Checkbox saiz sejambak (pilihan tunggal)
        sizeChecks = new JCheckBox[sizeOptions.length];
        sizeGroup = new ButtonGroup();
        for (int i = 0; i < sizeOptions.length; i++) {
            BouquetOption opt = sizeOptions[i];
            JCheckBox cb = new JCheckBox(
                    opt.getName() + " (RM " + String.format("%.2f", opt.getPrice()) + ")");
            sizeChecks[i] = cb;
            sizeGroup.add(cb);

            JLabel imgLabel = createImageBox(opt.getImageFile(), 190, 115);
            JPanel card = new JPanel(new BorderLayout(4, 4));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            card.add(cb, BorderLayout.NORTH);
            card.add(imgLabel, BorderLayout.CENTER);
            sizeGrid.add(card);
        }
        sizeChecks[0].setSelected(true);
        mainContainer.add(sizeGrid);
        mainContainer.add(Box.createVerticalStrut(8));

        // 4. Wrapping Style (single choice + images, matching Flower & Size)
        JLabel wrapTitle = new JLabel("Wrapping Style:");
        wrapTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContainer.add(wrapTitle);
        mainContainer.add(Box.createVerticalStrut(4));

        JPanel wrapGrid = new JPanel(new GridLayout(1, wrapOptions.length, 10, 8));
        wrapGrid.setAlignmentX(Component.LEFT_ALIGNMENT);
        // [ARRAY] Checkbox wrapping (pilihan tunggal)
        wrapChecks = new JCheckBox[wrapOptions.length];
        wrapGroup = new ButtonGroup();
        for (int i = 0; i < wrapOptions.length; i++) {
            BouquetOption opt = wrapOptions[i];
            JCheckBox cb = new JCheckBox(
                    opt.getName() + " (RM " + String.format("%.2f", opt.getPrice()) + ")");
            wrapChecks[i] = cb;
            wrapGroup.add(cb);

            JLabel imgLabel = createImageBox(opt.getImageFile(), 190, 115);
            JPanel card = new JPanel(new BorderLayout(4, 4));
            card.setBackground(Color.WHITE);
            card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
            card.add(cb, BorderLayout.NORTH);
            card.add(imgLabel, BorderLayout.CENTER);
            wrapGrid.add(card);
        }
        wrapChecks[0].setSelected(true);
        mainContainer.add(wrapGrid);
        mainContainer.add(Box.createVerticalStrut(8));

        // 5. Greeting Card & Message (0/50)
        cardCheckBox = new JCheckBox("Add Greeting Card (+RM 5.00)");
        cardCheckBox.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel msgHeader = new JPanel(new BorderLayout());
        msgHeader.setAlignmentX(Component.LEFT_ALIGNMENT);
        msgHeader.add(new JLabel("Greeting Message:"), BorderLayout.WEST);
        charCountLabel = new JLabel("0/" + MAX_GREETING_CHARS);
        msgHeader.add(charCountLabel, BorderLayout.EAST);

        messageField = new JTextField();
        messageField.setEnabled(false);
        messageField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        messageField.setAlignmentX(Component.LEFT_ALIGNMENT);

        cardCheckBox.addActionListener(e -> {
            boolean enabled = cardCheckBox.isSelected();
            messageField.setEnabled(enabled);
            if (!enabled) {
                messageField.setText("");
            }
        });

        messageField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                enforceAndUpdateCount();
            }

            public void removeUpdate(DocumentEvent e) {
                updateCountOnly();
            }

            public void changedUpdate(DocumentEvent e) {
                enforceAndUpdateCount();
            }

            private void enforceAndUpdateCount() {
                String text = messageField.getText();
                if (text.length() > MAX_GREETING_CHARS) {
                    SwingUtilities.invokeLater(() ->
                            messageField.setText(text.substring(0, MAX_GREETING_CHARS)));
                }
                updateCountOnly();
            }

            private void updateCountOnly() {
                int len = Math.min(messageField.getText().length(), MAX_GREETING_CHARS);
                charCountLabel.setText(len + "/" + MAX_GREETING_CHARS);
            }
        });

        mainContainer.add(cardCheckBox);
        mainContainer.add(Box.createVerticalStrut(4));
        mainContainer.add(msgHeader);
        mainContainer.add(messageField);
        mainContainer.add(Box.createVerticalStrut(8));

        // 6. Total Price + Calculate Price button
        JPanel calcRow = new JPanel(new BorderLayout(8, 4));
        calcRow.setAlignmentX(Component.LEFT_ALIGNMENT);
        totalLabel = new JLabel("Total Price : RM 0.00");
        totalLabel.setFont(new Font("SansSerif", Font.BOLD, 14));

        JButton calcPriceBtn = new JButton("Calculate Price");
        calcPriceBtn.addActionListener(e -> calculatePriceAndPopup());

        calcRow.add(totalLabel, BorderLayout.WEST);
        calcRow.add(calcPriceBtn, BorderLayout.EAST);
        mainContainer.add(calcRow);
        mainContainer.add(Box.createVerticalStrut(6));

        // 7. Order Summary box
        customerSummaryArea = new JTextArea(6, 40);
        customerSummaryArea.setEditable(false);
        customerSummaryArea.setBorder(BorderFactory.createTitledBorder("Order Summary"));
        JScrollPane summaryScroll = new JScrollPane(customerSummaryArea);
        summaryScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainContainer.add(summaryScroll);
        mainContainer.add(Box.createVerticalStrut(8));

        // 8. Bottom actions: Reset & Exit only
        resetBtn = new JButton("Reset");
        resetBtn.setEnabled(false);
        JButton exitBtn = new JButton("Exit");

        resetBtn.addActionListener(e -> resetSummaryAfterOrder());
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel bottomBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        bottomBar.setAlignmentX(Component.LEFT_ALIGNMENT);
        bottomBar.add(resetBtn);
        bottomBar.add(exitBtn);
        mainContainer.add(bottomBar);

        JScrollPane pageScroll = new JScrollPane(mainContainer);
        pageScroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(pageScroll, BorderLayout.CENTER);
        return wrapper;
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

    private void ensureAtLeastOneFlower() {
        if (isResetting) {
            return;
        }
        for (JCheckBox cb : flowerChecks) {
            if (cb.isSelected()) {
                return;
            }
        }
        flowerChecks[0].setSelected(true);
    }

    private JLabel createImageBox(String fileName, int w, int h) {
        JLabel label = new JLabel("No Image", SwingConstants.CENTER);
        label.setPreferredSize(new Dimension(w, h));
        label.setOpaque(true);
        label.setBackground(Color.WHITE);
        ImageIcon icon = loadScaledIcon(fileName, w - 16, h - 16);
        if (icon != null) {
            label.setIcon(icon);
            label.setText("");
        }
        return label;
    }

    private ImageIcon loadScaledIcon(String fileName, int maxW, int maxH) {
        int dotIdx = fileName.lastIndexOf('.');
        String base = (dotIdx > 0) ? fileName.substring(0, dotIdx) : fileName;
        // [ARRAY] Variasi nama fail untuk padanan huruf/format
        String[] nameVariants = {
                fileName,
                base.toLowerCase() + ".jpg",
                base.toLowerCase() + ".jpeg",
                base.toLowerCase() + ".png",
                base + ".jpg",
                base + ".jpeg",
                base + ".png"
        };
        // [ARRAY] Laluan folder carian aset gambar
        String[] folders = {
                "images/",
                "images/flowers/",
                "images/wrappings/",
                "images/sizes/",
                ""
        };

        for (String folder : folders) {
            for (String variant : nameVariants) {
                File f = new File(folder + variant);
                if (f.exists()) {
                    return scalePreserveRatio(new ImageIcon(f.getAbsolutePath()), maxW, maxH);
                }
            }
        }

        for (String variant : nameVariants) {
            URL res = getClass().getResource("/images/" + variant);
            if (res != null) {
                return scalePreserveRatio(new ImageIcon(res), maxW, maxH);
            }
        }
        return null;
    }

    private ImageIcon scalePreserveRatio(ImageIcon rawIcon, int maxW, int maxH) {
        int imgW = rawIcon.getIconWidth();
        int imgH = rawIcon.getIconHeight();
        if (imgW <= 0 || imgH <= 0) {
            return rawIcon;
        }
        double ratio = Math.min((double) maxW / imgW, (double) maxH / imgH);
        int targetW = Math.max(1, (int) Math.round(imgW * ratio));
        int targetH = Math.max(1, (int) Math.round(imgH * ratio));
        Image scaled = rawIcon.getImage().getScaledInstance(targetW, targetH, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    private int getSelectedIndex(JCheckBox[] checks) {
        for (int i = 0; i < checks.length; i++) {
            if (checks[i].isSelected()) {
                return i;
            }
        }
        return 0;
    }

    private void syncSelections() {
        // [ARRAY] Status pilihan bunga (boolean[]) untuk dihantar ke helper
        boolean[] selectedFlags = new boolean[flowerChecks.length];
        for (int i = 0; i < flowerChecks.length; i++) {
            selectedFlags[i] = flowerChecks[i].isSelected();
        }

        int qty = (Integer) qtySpinner.getValue();
        // [ARRAY] Senarai objek Flower yang dipilih untuk breakdown
        Flower[] selectedFlowers = FlowerSelectionHelper.buildSelectedFlowers(
                flowerOptions, selectedFlags, qty);

        StringBuilder names = new StringBuilder();
        for (int i = 0; i < selectedFlowers.length; i++) {
            if (i > 0) {
                names.append(", ");
            }
            names.append(selectedFlowers[i].getFlowerType());
        }

        double unitSum = FlowerSelectionHelper.sumUnitPrices(selectedFlowers);
        flower.customizeBouquet(names.toString(), qty, unitSum);
        lastFlowerBreakdown = FlowerSelectionHelper.formatBreakdown(selectedFlowers);

        BouquetOption chosenSize = sizeOptions[getSelectedIndex(sizeChecks)];
        BouquetOption chosenWrap = wrapOptions[getSelectedIndex(wrapChecks)];

        bouquetSize.selectSize(chosenSize.getName(), chosenSize.getPrice());
        wrapping.setWrapStyle(chosenWrap.getName());
        wrapping.setPrice(chosenWrap.getPrice());

        boolean hasCard = cardCheckBox.isSelected();
        greetingCard.addGreetingCard(hasCard, messageField.getText(), hasCard ? 5.00 : 0.0);
    }

    private void calculatePriceAndPopup() {
        syncSelections();
        double total = system.calculateTotalPrice();
        String formattedTotal = String.format("RM %.2f", total);
        totalLabel.setText("Total Price : " + formattedTotal);

        String breakdown = "Calculate Price Breakdown\n"
                + "--------------------------------------\n"
                + "Flower: " + flower.getFlowerType() + " (x" + flower.getQuantity() + ") - RM "
                + String.format("%.2f", flower.getPrice()) + "\n"
                + lastFlowerBreakdown + "\n"
                + "Size: " + bouquetSize.getSizeOption() + " - RM "
                + String.format("%.2f", bouquetSize.getPrice()) + "\n"
                + "Wrapping: " + wrapping.getWrapStyle() + " - RM "
                + String.format("%.2f", wrapping.getPrice()) + "\n"
                + "Greeting Card: " + (greetingCard.isAddCard() ? "Yes" : "No") + " - RM "
                + String.format("%.2f", greetingCard.getPrice()) + "\n"
                + "--------------------------------------\n"
                + "Total Price : " + formattedTotal;

        // [ARRAY] Pilihan butang dalam dialog Calculate Price
        Object[] options = { "Confirm Order", "Cancel Order" };
        int choice = JOptionPane.showOptionDialog(
                this,
                breakdown,
                "Calculate Price",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) {
            confirmAndSubmitOrder();
        }
    }

    private void confirmAndSubmitOrder() {
        syncSelections();
        double total = system.calculateTotalPrice();
        totalLabel.setText("Total Price : RM " + String.format("%.2f", total));

        // [ARRAY] Pilihan butang dalam dialog pengesahan akhir
        Object[] options = { "Confirm", "Cancel" };
        int choice = JOptionPane.showOptionDialog(
                this,
                "Are you sure you want to confirm this order?",
                "Confirm Order",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice != 0) {
            return;
        }

        system.confirmOrder();
        customerSummaryArea.setText(system.getOrder().getSummary());
        refreshStaffOrdersView();
        resetBtn.setEnabled(true);

        JOptionPane.showMessageDialog(
                this,
                "Order confirmed and sent to Shop Staff! Click Reset to clear the Order Summary.",
                "Order Submitted",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void resetSummaryAfterOrder() {
        isResetting = true;
        try {
            for (JCheckBox cb : flowerChecks) {
                cb.setSelected(false);
            }
            sizeGroup.clearSelection();
            wrapGroup.clearSelection();
        } finally {
            isResetting = false;
        }

        qtySpinner.setValue(1);
        cardCheckBox.setSelected(false);
        messageField.setText("");
        messageField.setEnabled(false);
        charCountLabel.setText("0/" + MAX_GREETING_CHARS);

        totalLabel.setText("Total Price : RM 0.00");
        lastFlowerBreakdown = "";
        customerSummaryArea.setText("");

        flower.customizeBouquet("", 1, 0.0);
        bouquetSize.selectSize("Small", 0.0);
        wrapping.setWrapStyle("Standard Paper");
        wrapping.setPrice(0.0);
        greetingCard.addGreetingCard(false, "", 0.0);

        resetBtn.setEnabled(false);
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

    private static class BouquetOption {
        private final String name;
        private final String imageFile;
        private final double price;

        BouquetOption(String name, String imageFile, double price) {
            this.name = name;
            this.imageFile = imageFile;
            this.price = price;
        }

        String getName() {
            return name;
        }

        String getImageFile() {
            return imageFile;
        }

        double getPrice() {
            return price;
        }
    }

    private static class FlowerSelectionHelper {
        // [ARRAY] Bina array objek Flower yang dipilih (multiple-choice breakdown)
        static Flower[] buildSelectedFlowers(
                BouquetOption[] catalog,
                boolean[] selected,
                int quantity) {
            int count = 0;
            for (boolean flag : selected) {
                if (flag) {
                    count++;
                }
            }
            if (count == 0) {
                return new Flower[] {
                    new Flower(catalog[0].getName(), quantity, catalog[0].getPrice())
                };
            }

            Flower[] items = new Flower[count];
            int idx = 0;
            for (int i = 0; i < catalog.length; i++) {
                if (selected[i]) {
                    items[idx++] = new Flower(
                            catalog[i].getName(), quantity, catalog[i].getPrice());
                }
            }
            return items;
        }

        // [ARRAY] Kira jumlah harga seunit daripada array Flower[]
        static double sumUnitPrices(Flower[] items) {
            double sum = 0.0;
            for (Flower f : items) {
                sum += f.getUnitPrice();
            }
            return sum;
        }

        // [ARRAY] Format teks pecahan harga daripada array Flower[]
        static String formatBreakdown(Flower[] items) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < items.length; i++) {
                Flower f = items[i];
                if (i > 0) {
                    sb.append("\n");
                }
                sb.append("  - ")
                  .append(f.getFlowerType())
                  .append(" (x").append(f.getQuantity()).append("): RM ")
                  .append(String.format("%.2f", f.getPrice()));
            }
            return sb.toString();
        }
    }

    /*
     * Legacy methods kept commented for reference:
     * private void syncSelectionsOnly() { ... }
     * private void showCalculatePaymentDialog() { ... }
     * private double getFlowerUnitPrice(String type) { ... }
     * int choice = JOptionPane.showConfirmDialog(this, "...", "Confirm Order", JOptionPane.OK_CANCEL_OPTION);
     * bottomBar.add(confirmOrderBtn);
     */

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainGui().setVisible(true));
    }
}