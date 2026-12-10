import java.util.ArrayList;

public abstract class UniversityMember implements Registrable, Enroll, Bill, RecordIssuable, Clearance {
    private String id;
    private String fullName;
    private ArrayList<String> courses = new ArrayList<>();
    private ArrayList<Integer> courseUnits = new ArrayList<>();   // FIX: track units per course
    private int totalUnits = 0;
    private double balance = 0.0;
    private boolean cleared = false;

    public UniversityMember(String id, String fullName){
        this.id = id;
        this.fullName = fullName;
    }

    // ---- controlled access ----
    public String getId(){ return id; }
    public String getFullName(){ return fullName; }
    public boolean isCleared(){ return cleared; }
    protected ArrayList<String> getCourses(){ return courses; }
    protected int getTotalUnits(){ return totalUnits; }
    protected double getBalance(){ return balance; }
    protected void setBalance(double balance){ this.balance = balance; }

    // ---- enroll ----
    public void enrollCourse(String courseCode, int units){
        String problem = getEnrollmentError(units);
        if (problem != null) {
            System.out.println(problem);
            return;
        }
        courses.add(getCourseLabel(courseCode, units));
        courseUnits.add(units);
        totalUnits += units;
        System.out.println(getEnrollMessage(courseCode));
    }

    protected String getEnrollmentError(int units){ return null; }
    protected String getCourseLabel(String courseCode, int units){
        return courseCode + " (" + units + "u)";
    }
    protected abstract String getEnrollMessage(String courseCode);

    // ---- drop ----
    public void dropCourse(String courseCode){
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                totalUnits -= courseUnits.remove(i);   // FIX: subtract actual units
                System.out.println(getDropMessage(courseCode));
                return;
            }
        }
        String notFound = getCourseNotFoundMessage(courseCode);
        if (notFound != null) {
            System.out.println(notFound);
        }
    }

    protected abstract String getDropMessage(String courseCode);

    protected String getCourseNotFoundMessage(String courseCode){
        return getDropMessage(courseCode);
    }

    // ---- payment ----
    public void processPayment(double amount){
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        if (requiresPositivePayment() && amount > getBalance() + 0.001) {
            System.out.println("[ERROR] Payment exceeds outstanding balance.");
            return;
        }
        balance -= amount;
        System.out.println(getPaymentMessage(amount));
    }

    protected boolean requiresPositivePayment(){ return false; }
    protected abstract String getPaymentMessage(double amount);

    // ---- clearance ----
    public void approveClearance(){
        if (isEligibleForClearance()) {
            cleared = true;
            System.out.println(getClearedMessage());
        } else {
            cleared = false;
            System.out.println(getHoldMessage());
        }
    }

    protected boolean isEligibleForClearance(){ return balance <= 0; }
    protected abstract String getClearedMessage();
    protected abstract String getHoldMessage();

    // ---- listing ----
    public abstract String getListingLine();

    // ---- benefit ----
    public String getBenefitPrompt() {
        return "Enter discount rate (e.g., 0.20 for 20%): ";
    }
    public abstract void applyBenefit(double value);

    // ---- special attribute ----
    public String getSpecialUpdatePrompt() { return null; }
    public void updateSpecialAttribute(String newValue) { }

    // FIX: declare abstract methods used by the menu / subclasses
    public abstract double calculateAmountDue();
    public abstract void issueRecord();
}