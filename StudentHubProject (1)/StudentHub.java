import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class StudentHub {

    private final Queue<Student> waitingQueue;
    private final ArrayList<ArrayList<Student>> hubData;

    public StudentHub() {
        waitingQueue = new LinkedList<>();
        hubData = new ArrayList<>();
    }

    public void buildQueue(Student s) {
        waitingQueue.add(s);
    }

    public Queue<Student> getWaitingQueue() {
        return waitingQueue;
    }

    public void buildHubData() {
        hubData.clear();

        ArrayList<Student> cafe = new ArrayList<>();
        ArrayList<Student> lounge = new ArrayList<>();
        ArrayList<Student> study = new ArrayList<>();

        while (!waitingQueue.isEmpty()) {
            Student s = waitingQueue.poll();
            String area = s.getSession().getArea().toLowerCase();

            if (area.compareTo("cafe") == 0) {
                cafe.add(s);
            } else if (area.compareTo("lounge") == 0) {
                lounge.add(s);
            } else if (area.compareTo("study room") == 0) {
                study.add(s);
            }
        }

        hubData.add(cafe);
        hubData.add(lounge);
        hubData.add(study);
    }

    public ArrayList<ArrayList<Student>> getHubData() {
        return hubData;
    }

    public void sortHubDatabyStudentName() {
        for (ArrayList<Student> row : hubData) {
            row.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        }
    }

    public void sortHubDatabyStudentBill() {
        for (ArrayList<Student> row : hubData) {
            row.sort((a, b) -> Double.compare(a.getBill(), b.getBill()));
        }
    }

    public double getStudentBill(String name) throws UnKnownStudentException {
        for (ArrayList<Student> row : hubData) {
            for (Student s : row) {
                if (s.getName().equalsIgnoreCase(name)) {
                    return s.getBill();
                }
            }
        }
        throw new UnKnownStudentException("Student not found.");
    }

    public double calculateTotalHubProfit() {
        return calculateTotalHubProfitRecursive(0, 0);
    }

    private double calculateTotalHubProfitRecursive(int row, int col) {
        if (row >= hubData.size()) {
            return 0;
        }
        if (col >= hubData.get(row).size()) {
            return calculateTotalHubProfitRecursive(row + 1, 0);
        }
        return hubData.get(row).get(col).getBill() +
               calculateTotalHubProfitRecursive(row, col + 1);
    }

    public static void main(String[] args) {
        StudentHub hub = new StudentHub();

        Student s1 = new Student("Alice", "Cafe", 30);
        ArrayList<Billable> orders1 = new ArrayList<>();
        orders1.add(new CafeOrder<>(CoffeeType.Latte));
        orders1.add(new CafeOrder<>(DessertType.Cookie));
        s1.addOrders(orders1);
        hub.buildQueue(s1);

        Student s2 = new Student("Bob", "Lounge", 60);
        ArrayList<Billable> orders2 = new ArrayList<>();
        orders2.add(new CafeOrder<>(CoffeeType.Espresso));
        s2.addOrders(orders2);
        hub.buildQueue(s2);

        Student s3 = new Student("Charlie", "Study Room", 120);
        s3.addOrders(new ArrayList<>());
        hub.buildQueue(s3);

        hub.buildHubData();
        hub.sortHubDatabyStudentName();

        System.out.println("--- Hub Data ---");
        for (ArrayList<Student> row : hub.getHubData()) {
            for (Student st : row) {
                System.out.println(st);
            }
        }

        try {
            System.out.println("Bob's bill: " + hub.getStudentBill("Bob"));
        } catch (UnKnownStudentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Total profit: " + hub.calculateTotalHubProfit());
    }
}
