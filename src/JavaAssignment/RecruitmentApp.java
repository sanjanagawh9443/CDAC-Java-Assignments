
package JavaAssignment; 

import java.util.*;

// Renamed to RecruitBot to avoid conflict with "Student" class
class RecruitBot {
    int sid;
    String name;
    String bdate;
    String degree;
    double marks;

    public RecruitBot(int sid, String name, String bdate, String degree, double marks) {
        this.sid = sid;
        this.name = name;
        this.bdate = bdate;
        this.degree = degree;
        this.marks = marks;
    }

    // Required for Map key recognition
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof RecruitBot)) return false;
        RecruitBot that = (RecruitBot) o;
        return sid == that.sid;
    }

    @Override
    public int hashCode() {
        return Objects.hash(sid);
    }

    @Override
    public String toString() {
        return "[ID: " + sid + " | Name: " + name + " | Degree: " + degree + " | Marks: " + marks + "]";
    }
}

public class RecruitmentApp {
    // Map storing RecruitBot as Key and List of Skills as Value
    static Map<RecruitBot, List<String>> applicantMap = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Recruitment Menu ---");
            System.out.println("1. Add Applicant\n2. Add Skill\n3. Delete Applicant\n4. Delete Skill\n5. Search by Skill\n6. Search by Degree\n7. Exit");
            System.out.print("Select Option: ");
            
            if (!sc.hasNextInt()) {
                sc.next(); // Clear invalid input
                continue;
            }
            
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addApplicant(); break;
                case 2: addSkill(); break;
                case 3: deleteApplicant(); break;
                case 4: deleteSkill(); break;
                case 5: searchSkill(); break;
                case 6: searchDegree(); break;
                case 7: System.out.println("Exiting..."); System.exit(0);
                default: System.out.println("Invalid Choice!");
            }
        }
    }

    static void addApplicant() {
        System.out.print("Enter ID, Name, BirthDate, Degree, Marks: ");
        RecruitBot rb = new RecruitBot(sc.nextInt(), sc.next(), sc.next(), sc.next(), sc.nextDouble());
        applicantMap.put(rb, new ArrayList<>());
        System.out.println("Applicant added successfully.");
    }

    static void addSkill() {
        System.out.print("Enter Applicant ID: ");
        int id = sc.nextInt();
        RecruitBot rb = findById(id);
        if (rb != null) {
            System.out.print("Enter Skill Name: ");
            applicantMap.get(rb).add(sc.next());
            System.out.println("Skill added.");
        } else {
            System.out.println("Applicant not found.");
        }
    }

    static void deleteApplicant() {
        System.out.print("Enter ID to delete: ");
        int id = sc.nextInt();
        RecruitBot rb = findById(id);
        if (rb != null) {
            applicantMap.remove(rb);
            System.out.println("Applicant removed.");
        }
    }

    static void deleteSkill() {
        System.out.print("Enter ID and Skill to remove: ");
        int id = sc.nextInt();
        String skill = sc.next();
        RecruitBot rb = findById(id);
        if (rb != null) {
            if (applicantMap.get(rb).remove(skill)) {
                System.out.println("Skill deleted.");
            } else {
                System.out.println("Skill not found for this applicant.");
            }
        }
    }

    static void searchSkill() {
        System.out.print("Enter Skill to find: ");
        String skill = sc.next();
        applicantMap.forEach((bot, skills) -> {
            if (skills.contains(skill)) System.out.println(bot + " Skills: " + skills);
        });
    }

    static void searchDegree() {
        System.out.print("Enter Degree to find: ");
        String degree = sc.next();
        for (RecruitBot rb : applicantMap.keySet()) {
            if (rb.degree.equalsIgnoreCase(degree)) {
                System.out.println(rb + " Skills: " + applicantMap.get(rb));
            }
        }
    }

    // Helper logic to find the object by ID since ID is our unique key
    static RecruitBot findById(int id) {
        for (RecruitBot rb : applicantMap.keySet()) {
            if (rb.sid == id) return rb;
        }
        return null;
    }
}
