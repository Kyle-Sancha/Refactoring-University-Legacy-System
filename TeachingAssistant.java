public class TeachingAssistant extends UniversityMember implements Stipend {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse){
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    public void registerToSystem(){
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
    }

    public String getListingLine(){
        return "[TA] " + getId() + " - " + getFullName() + " (Assisting: " + assignedCourse + ")";
    }

    protected String getEnrollMessage(String courseCode){ 
        return "[ENROLL] TA " + getFullName() + " enrolled in " + courseCode;
    }
    protected String getDropMessage(String courseCode){ 
        return "[DROP] TA dropped " + courseCode; 
    }

    public double calculateAmountDue(){
        double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
        setBalance(grossTuition - monthlyStipend);
        return getBalance();
    }

    protected String getPaymentMessage(double amount){
        return "[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + getBalance();
    }

    public double getMonthlyStipend(){
         return monthlyStipend;
   }
    public String getBenefitPrompt(){
         return "Enter stipend adjustment rate (e.g. 0.1 for 10% increase): ";
    }
    public void applyBenefit(double value){
         adjustStipend(value); 
    }

    public void adjustStipend(double rate){
        monthlyStipend += (monthlyStipend * rate);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    public void issueRecord(){
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getCourses() + " | Net Ledger: PHP " + getBalance());
    }

    protected String getClearedMessage(){
         return "[CLEARANCE] TA " + getFullName() + " cleared.";
    }
    protected String getHoldMessage(){
         return "[CLEARANCE] HOLD: TA owes PHP " + getBalance();
    }

    public String getSpecialUpdatePrompt(){ 
        return "New Monthly Stipend: "; 
    }
    public void updateSpecialAttribute(String newValue){
         this.monthlyStipend = Double.parseDouble(newValue);
    }
}
