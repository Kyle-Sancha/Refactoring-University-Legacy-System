public class ExternalAuditor extends UniversityMember implements Discount {
    private String organization;

    public ExternalAuditor(String id, String fullName, String organization){
        super(id, fullName);
        this.organization = organization;
    }

    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    public String getListingLine() {
        return "[AUDITOR] " + getId() + " - " + getFullName() + " (" + organization + ")";
    }

    protected String getCourseLabel(String courseCode, int units){
        return courseCode + " [AUDIT]";
    }
    protected String getEnrollMessage(String courseCode){
        return "[AUDIT] Added " + courseCode + " to audit list.";
    }
    protected String getDropMessage(String courseCode){
        return "[AUDIT] Removed " + courseCode;
    }
    protected String getCourseNotFoundMessage(String courseCode){
        return "[WARN] Audit course not found.";
    }

    public double calculateAmountDue(){
        setBalance(getCourses().size() * 2000.0);
        return getBalance();
    }

    protected String getPaymentMessage(double amount) {
        return "[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + getBalance();
    }

    public void applyBenefit(double value){ applyDiscount(value); }

    public void applyDiscount(double rate){
        setBalance(getBalance() - (getBalance() * rate));
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    public void issueRecord(){
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + getCourses());
    }

    protected String getClearedMessage(){
        return "[CLEARANCE] Library/Campus pass ACTIVE";
    }
    protected String getHoldMessage(){
        return "[CLEARANCE] Library/Campus pass SUSPENDED";
    }
}