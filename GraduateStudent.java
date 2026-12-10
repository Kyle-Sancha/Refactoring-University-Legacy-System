public class GraduateStudent extends UniversityMember implements Grant {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
    }

    public void registerToSystem(){
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    public String getListingLine() {
        return "[GRAD] " + getId() + " - " + getFullName() + " (Thesis: " + thesisTopic + ")";
    }

    protected String getEnrollmentError(int units) {
        if (getTotalUnits() + units > 12) {
            return "[ERROR] Grad max unit load (12) exceeded for " + getFullName();
        }
        return null;
    }
    protected String getEnrollMessage(String courseCode){
         return "[ENROLL] Added grad course " + courseCode + " to " + getFullName();
         }
    protected String getDropMessage(String courseCode){ 
        return "[DROP] Dropped grad course " + courseCode;
    }
    protected String getCourseNotFoundMessage(String courseCode){
         return "[WARN] Grad course not found"; // change null to  warning message
    }

    public double calculateAmountDue(){
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (getTotalUnits() * ratePerUnit) + labAndLibraryFee;
        setBalance(Math.max(gross - researchGrant, 0));
        return getBalance();
    }

    protected boolean requiresPositivePayment(){ 
        return true; 
    }
    protected String getPaymentMessage(double amount){
        return "[BILLING] Grad payment of PHP " + amount + " received. Remaining: PHP " + getBalance();
    }

    public String getBenefitPrompt(){ 
        return "Enter flat research grant in PHP: "; 
    }
    public void applyBenefit(double value){
         applyGrant(value); 
    }

    public void applyGrant(double amount){
        this.researchGrant = amount;
        System.out.println("[GRANT] Applied research grant of PHP " + amount + " to " + getFullName());
    }

    public void issueRecord(){
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    protected String getClearedMessage(){
         return "[CLEARANCE] Grad student " + getFullName() + " is CLEARED.";
    }
    protected String getHoldMessage(){ 
        return "[CLEARANCE] HOLD: Balance remaining PHP " + getBalance();
    }


    public String getSpecialUpdatePrompt(){ 
        return "New Thesis Topic: ";
     }
    public void updateSpecialAttribute(String newValue){
         this.thesisTopic = newValue;
     }
}
