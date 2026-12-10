public class InternationalExchangeStudent extends UniversityMember implements Discount {
    private String homeUniversity;
    private String visaStatus;

    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus){
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
    }

    public void registerToSystem(){
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    public String getListingLine(){
        return "[EXCHANGE] " + getId() + " - " + getFullName() + " (" + homeUniversity + ")";
    }

    protected String getEnrollmentError(int units){
        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            return "[ERROR] Cannot enroll. Visa is not ACTIVE.";
        }
        return null;
    }
    protected String getEnrollMessage(String courseCode){ 
        return "[ENROLL] Exchange student enrolled in " + courseCode; 
    }
    protected String getDropMessage(String courseCode){ 
        return "[DROP] Removed " + courseCode + " from exchange record.";
    }

    public double calculateAmountDue(){
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        setBalance(adminFee + foreignStudentSurcharge);
        return getBalance();
    }

    protected String getPaymentMessage(double amount){
        return "[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + getBalance();
    }

    public void applyBenefit(double value){ 
        applyDiscount(value);
    }

    public void applyDiscount(double rate){
        setBalance(getBalance() - (7500.0 * rate));
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    public void issueRecord(){
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + getCourses() + " | Due: PHP " + getBalance());
    }

    protected boolean isEligibleForClearance(){
        return getBalance() <= 0 && visaStatus.equalsIgnoreCase("ACTIVE");
    }
    protected String getClearedMessage(){
         return "[CLEARANCE] Exchange student cleared for departure/exams.";
    }
    protected String getHoldMessage(){
         return "[CLEARANCE] HOLD: Check balance or visa status.";
    }

    public String getSpecialUpdatePrompt(){
         return "New Visa Status: "; 
    }
    public void updateSpecialAttribute(String newValue){ 
        this.visaStatus = newValue;
    }
}
