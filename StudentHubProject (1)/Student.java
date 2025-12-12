import java.util.ArrayList;

public class Student extends Person {

    private double bill;
    private StudySession session;
    private ArrayList<Billable> orders;

    public Student(String name, String area, int minutes) {
        super(name);
        this.session = new StudySession(area, minutes);
        this.bill = 0;
        this.orders = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    @Override
    public String getRole() {
        return "Student";
    }

    public void addOrders(ArrayList<Billable> orders) {
        this.orders = orders;
        calcBill();
    }

    private void calcBill() {
        bill = 0;
        for (Billable b : orders) {
            bill += b.getCost();
        }
    }

    public StudySession getSession() {
        return session;
    }

    public ArrayList<Billable> getBillable() {
        return orders;
    }

    public double getBill() {
        return bill;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Student: ").append(name).append(" ")
          .append(session.toString()).append("\n")
          .append("Student Ordered:\n");

        for (Billable b : orders) {
            sb.append(b.toString()).append("\n");
        }

        sb.append("Total Bill = ").append(bill).append("\n");
        return sb.toString();
    }

    public static class StudySession {
        private final String area;
        private final int minutes;

        public StudySession(String area, int minutes) {
            this.area = area;
            this.minutes = minutes;
        }

        public String getArea() {
            return area;
        }

        public int getMinutes() {
            return minutes;
        }

        @Override
        public String toString() {
            return "Studied at: " + area + " for: " + minutes + " mins";
        }
    }
}
