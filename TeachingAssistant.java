import java.util.ArrayList;

class TeachingAssistant implements UniversityEntityOperations, Enroll {
    public String id;
    public String fullName;
    public String assignedCourse;
    public ArrayList<String> enrolledCourses = new ArrayList<>();
    public int units = 0;
    public double tuitionBalance = 0.0;
    public double monthlyStipend = 18000.0;
    public boolean cleared = false;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        this.id = id;
        this.fullName = fullName;
        this.assignedCourse = assignedCourse;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + fullName + " assigned to assist " + assignedCourse);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        enrolledCourses.add(courseCode + " (" + units + "u)");
        this.units += units;
        System.out.println("[ENROLL] TA " + fullName + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        enrolledCourses.removeIf(c -> c.startsWith(courseCode));
        System.out.println("[DROP] TA dropped " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        double grossTuition = (units * 2800.0) + 6000.0;
        tuitionBalance = grossTuition - monthlyStipend;
        return tuitionBalance;
    }

    @Override
    public void processPayment(double amount) {
        tuitionBalance -= amount;
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + tuitionBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + fullName + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + enrolledCourses + " | Net Ledger: PHP " + tuitionBalance);
    }

    @Override
    public void approveClearance() {
        if (tuitionBalance <= 0) {
            cleared = true;
            System.out.println("[CLEARANCE] TA " + fullName + " cleared.");
        } else {
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + tuitionBalance);
        }
    }
}