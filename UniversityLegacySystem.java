import java.util.ArrayList;
import java.util.Scanner;

public class UniversityLegacySystem {

    private static ArrayList<UniversityMember> database = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initializeDatabase();

        boolean running = true;
        while (running) {
            showMenu();
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": listRecords(); break;
                case "2": registerNewPerson(); break;
                case "3": enrollCourse(); break;
                case "4": dropCourse(); break;
                case "5": assessAndApplyGrant(); break;
                case "6": processPayment(); break;
                case "7": viewRecordAndClearance(); break;
                case "8": updateSpecialAttribute(); break;
                case "0":
                    running = false;
                    System.out.println("Shutting down University Legacy System...");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }

    private static void initializeDatabase() {
        database.add(new RegularUndergrad("U001", "Alice Smith", "BS Computer Science"));
        database.add(new GraduateStudent("G001", "Bob Johnson", "AI in Healthcare"));
        database.add(new InternationalExchangeStudent("E001", "Charlie Lee", "Tokyo University", "ACTIVE"));
        database.add(new TeachingAssistant("T001", "Diana Prince", "IT202"));
        database.add(new ExternalAuditor("A001", "Ethan Hunt", "TechCorp Inc."));
    }

    private static void showMenu() {
        System.out.println("\n=======================================================");
        System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (LEGACY v1)  ");
        System.out.println("=======================================================");
        System.out.println("1. List All Registered Records");
        System.out.println("2. Register New Person");
        System.out.println("3. Enroll Course");
        System.out.println("4. Drop Course");
        System.out.println("5. Assess Tuition / Billing & Apply Grant");
        System.out.println("6. Process Payment");
        System.out.println("7. View Official Record & Check Clearance");
        System.out.println("8. Special Administrative Update");
        System.out.println("0. Exit System");
        System.out.print("Select option: ");
    }

    private static void listRecords() {
        System.out.println("\n======= Registered Records =======");
        if (database.isEmpty()) {
            System.out.println("[INFO] No records found.");
            return;
        }
        for (int i = 0; i < database.size(); i++) {
            System.out.println(i + ": " + database.get(i).getListingLine());
        }
        System.out.println("==================================");
    }

    private static void registerNewPerson() {
        System.out.println("\n======= Register New Person =======");
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.println("Select Type of Member:");
        System.out.println("1. Regular Undergraduate");
        System.out.println("2. Graduate Student");
        System.out.println("3. International Exchange Student");
        System.out.println("4. Teaching Assistant");
        System.out.println("5. External Auditor");
        System.out.print("Choice: ");
        String type = scanner.nextLine();

        UniversityMember newMember = createMember(type, id, name);
        if (newMember != null) {
            database.add(newMember);
            System.out.println("[INFO] New member registered successfully.");
        } else {
            System.out.println("[ERROR] Invalid member type selected.");
        }
    }

    private static UniversityMember createMember(String type, String id, String name) {
        switch (type) {
            case "1":
                System.out.print("Enter Program: ");
                return new RegularUndergrad(id, name, scanner.nextLine());
            case "2":
                System.out.print("Enter Thesis Title: ");
                return new GraduateStudent(id, name, scanner.nextLine());
            case "3":
                System.out.print("Enter Home University: ");
                String homeUni = scanner.nextLine();
                System.out.print("Enter Status (ACTIVE/INACTIVE): ");
                return new InternationalExchangeStudent(id, name, homeUni, scanner.nextLine());
            case "4":
                System.out.print("Enter Course Code: ");
                return new TeachingAssistant(id, name, scanner.nextLine());
            case "5":
                System.out.print("Enter Company Name: ");
                return new ExternalAuditor(id, name, scanner.nextLine());
            default:
                return null;
        }
    }

    private static void enrollCourse() {
        UniversityMember member = selectMember(indexPrompt());
        if (member == null) return;
        System.out.print("Course Code (e.g., IT202): ");
        String code = scanner.nextLine();
        System.out.print("Units: ");
        int units;
        try {
            units = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid unit value.");
            return;
        }
        member.enrollCourse(code, units);
    }

    private static void dropCourse() {
        UniversityMember member = selectMember(indexPrompt());
        if (member == null) return;
        System.out.print("Course Code to Drop (e.g., IT202): ");
        String code = scanner.nextLine().trim();
        if (code.isEmpty()) {
            System.out.println("[ERROR] Course code cannot be empty.");
            return;
        }
        member.dropCourse(code);
    }

    private static void assessAndApplyGrant() {
        UniversityMember member = selectMember(indexPrompt());
        if (member == null) return;

        double initialDue = member.calculateAmountDue();
        System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);

        System.out.print("Apply Grant/Discount? (y/n): ");
        if (scanner.nextLine().equalsIgnoreCase("y")) {
            System.out.print(member.getBenefitPrompt());
            double val;
            try {
                val = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Invalid value.");
                return;
            }
            member.applyBenefit(val);
            // Recompute after benefit so any class's calculation is reflected
            System.out.println("[ASSESSMENT] Updated Amount: PHP " + member.calculateAmountDue());
        }
    }

    private static void processPayment() {
        UniversityMember member = selectMember(indexPrompt());
        if (member == null) return;

        System.out.print("Enter Payment Amount (PHP): ");
        double amt;
        try {
            amt = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid amount.");
            return;
        }
        member.processPayment(amt);
    }

    private static void viewRecordAndClearance() {
        UniversityMember member = selectMember(indexPrompt());
        if (member == null) return;
        member.issueRecord();
        member.approveClearance();
    }

    private static void updateSpecialAttribute() {
        UniversityMember target = selectMember("Enter Record Index to modify special attribute: ");
        if (target == null) return;

        String prompt = target.getSpecialUpdatePrompt();
        if (prompt == null) {
            System.out.println("[INFO] This record has no special attribute to update.");
            return;
        }
        System.out.print(prompt);
        target.updateSpecialAttribute(scanner.nextLine());
        System.out.println("Updated successfully.");
    }

    private static String indexPrompt() {
        return "Enter Record Index (0 to " + (database.size() - 1) + "): ";
    }

    private static UniversityMember selectMember(String prompt) {
        System.out.print(prompt);
        int idx;
        try {
            idx = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        if (idx < 0 || idx >= database.size()) {
            System.out.println("[ERROR] Invalid index.");
            return null;
        }
        return database.get(idx);
    }
}