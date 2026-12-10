public class RegularUndergrad extends UniversityMember implements Discount {
    private String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program){
        super(id, fullName);
        this.program = program;
    }

    public void registerToSystem(){
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }

    public String getListingLine(){
        return "[UNDERGRAD] " + getId() + " - " + getFullName() + " (" + program + ")";
    }

    protected String getEnrollmentError(int units){
        if (getTotalUnits() + units > 24) {
            return "[ERROR] Max unit load (24) exceeded for " + getFullName();
        }
        return null;
    }
    protected String getEnrollMessage(String courseCode){
         return "[ENROLL] Added " + courseCode + " to " + getFullName(); 
    }
    protected String getDropMessage(String courseCode){ 
        return "[DROP] Dropped " + courseCode + " for " + getFullName();
    }
    protected String getCourseNotFoundMessage(String courseCode){
         return "[WARN] Course not found.";
 }

    public double calculateAmountDue(){
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (getTotalUnits() * ratePerUnit) + miscFee;
        setBalance(gross - (gross * discountRate));
        return getBalance();
    }

    protected boolean requiresPositivePayment(){ 
        return true;
     }
    protected String getPaymentMessage(double amount){
        return "[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + getBalance();
    }

    public void applyBenefit(double value){ 
        applyDiscount(value);
    }

    public void applyDiscount(double rate){
        this.discountRate = rate;
        System.out.println("[GRANT] Applied " + (rate * 100) + "% discount to " + getFullName());
    }

    public void issueRecord(){
        System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    protected String getClearedMessage(){
         return "[CLEARANCE] " + getFullName() + " is CLEARED for exams.";
     }
    protected String getHoldMessage(){
         return "[CLEARANCE] HOLD: " + getFullName() + " still owes PHP " + getBalance();
     }
}
