import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;

public class StudentHubGUI extends JFrame {

    private StudentHub hub = new StudentHub();

    private JTextArea outputArea;
    private JTextField nameField, areaField, minutesField, ordersField, billNameField;

    public StudentHubGUI() {
        setTitle("Student Hub System");
        setSize(700, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel for inputs
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Study Area (Cafe, Lounge, Study Room):"));
        areaField = new JTextField();
        inputPanel.add(areaField);

        inputPanel.add(new JLabel("Minutes Studied:"));
        minutesField = new JTextField();
        inputPanel.add(minutesField);

        inputPanel.add(new JLabel("Orders (comma separated, e.g. Cake, Latte):"));
        ordersField = new JTextField();
        inputPanel.add(ordersField);

        JButton addStudentBtn = new JButton("Add Student");
        inputPanel.add(addStudentBtn);

        JButton buildHubBtn = new JButton("Build Hub Data");
        inputPanel.add(buildHubBtn);

        add(inputPanel, BorderLayout.NORTH);

        // Middle output area
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.CENTER);

        // Bottom controls
        JPanel bottomPanel = new JPanel(new GridLayout(2, 3));

        JButton printHubBtn = new JButton("Print Hub Data");
        JButton sortBillBtn = new JButton("Sort by Bill");
        JButton sortNameBtn = new JButton("Sort by Name");
        JButton totalProfitBtn = new JButton("Calculate Total Profit");

        bottomPanel.add(printHubBtn);
        bottomPanel.add(sortBillBtn);
        bottomPanel.add(sortNameBtn);
        bottomPanel.add(totalProfitBtn);

        // Bill lookup
        billNameField = new JTextField();
        bottomPanel.add(billNameField);
        JButton getBillBtn = new JButton("Get Student Bill");
        bottomPanel.add(getBillBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // BUTTON ACTIONS

        addStudentBtn.addActionListener(e -> addStudentAction());
        buildHubBtn.addActionListener(e -> buildHubData());
        printHubBtn.addActionListener(e -> printHubData());
        sortBillBtn.addActionListener(e -> sortByBill());
        sortNameBtn.addActionListener(e -> sortByName());
        totalProfitBtn.addActionListener(e -> getTotalProfit());
        getBillBtn.addActionListener(e -> findStudentBill());
    }

    private void addStudentAction() {
        try {
            String name = nameField.getText().trim();
            String area = areaField.getText().trim();
            int minutes = Integer.parseInt(minutesField.getText().trim());

            Student s = new Student(name, area, minutes);

            ArrayList<Billable> items = new ArrayList<>();
            String[] orderList = ordersField.getText().split(",");

            for (String item : orderList) {
                String order = item.trim().toUpperCase();

                try {
                    // Try Coffee
                    CoffeeType c = CoffeeType.valueOf(order);
                    items.add(new CafeOrder<>(c));
                    continue;
                } catch (Exception ignored) {}

                try {
                    // Try Dessert
                    DessertType d = DessertType.valueOf(order);
                    items.add(new CafeOrder<>(d));
                    continue;
                } catch (Exception ignored) {}

                // Unknown item ignored
            }

            s.addOrders(items);
            hub.buildQueue(s);

            outputArea.append("Added Student: " + name + "\n");

        } catch (Exception ex) {
            outputArea.append("Error adding student. Check inputs.\n");
        }
    }

    private void buildHubData() {
        hub.buildHubData();
        outputArea.append("Hub data built.\n");
    }

    private void printHubData() {
        outputArea.append("\n--- HUB DATA ---\n");
        for (var row : hub.getHubData()) {
            for (Student s : row) {
                outputArea.append(s.toString() + "\n");
            }
        }
    }

    private void sortByBill() {
        hub.sortHubDatabyStudentBill();
        outputArea.append("Sorted by bill.\n");
    }

    private void sortByName() {
        hub.sortHubDatabyStudentName();
        outputArea.append("Sorted by name.\n");
    }

    private void getTotalProfit() {
        double profit = hub.calculateTotalHubProfit();
        outputArea.append("Total Hub Profit: $" + profit + "\n");
    }

    private void findStudentBill() {
        String name = billNameField.getText().trim();
        try {
            double bill = hub.getStudentBill(name);
            outputArea.append("Bill for " + name + ": $" + bill + "\n");
        } catch (Exception e) {
            outputArea.append("Student not found.\n");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            StudentHubGUI app = new StudentHubGUI();
            app.setVisible(true);
        });
    }
}
