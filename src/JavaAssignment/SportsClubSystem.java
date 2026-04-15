
package JavaAssignment;
import java.util.Scanner;
import java.util.ArrayList;

class Person {
    static int counter = 100;
    int id;
    String name, mobile, email;

    public Person(String name, String mobile, String email) {
        this.id = ++counter; // ID Autogeneration
        this.name = name;
        this.mobile = mobile;
        this.email = email;
    }
}

class Employee extends Person {
    String dept, designation, doj;

    public Employee(String name, String mobile, String email, String dept, String desig, String doj) {
        super(name, mobile, email);
        this.dept = dept;
        this.designation = desig;
        this.doj = doj;
    }
    public double calculateSalary() { return 0; }
}

class SalariedEmployee extends Employee {
    double basic;
    public SalariedEmployee(String n, String m, String e, String d, String dg, String doj, double basic) {
        super(n, m, e, d, dg, doj);
        this.basic = basic;
    }
    @Override
    public double calculateSalary() {
        return basic + (0.10 * basic) + (0.15 * basic) - (0.12 * basic);
    }
}

class ContractEmployee extends Employee {
    double hrs, rate;
    public ContractEmployee(String n, String m, String e, String d, String dg, String doj, double hrs, double rate) {
        super(n, m, e, d, dg, doj);
        this.hrs = hrs;
        this.rate = rate;
    }
    @Override
    public double calculateSalary() { return hrs * rate; }
}

class Vendor extends Employee {
    int noOfEmp;
    double amount;
    public Vendor(String n, String m, String e, String d, String dg, String doj, int no, double amt) {
        super(n, m, e, d, dg, doj);
        this.noOfEmp = no;
        this.amount = amt;
    }
    @Override
    public double calculateSalary() { return amount + (amount * 0.18); }
}

class Member extends Person {
    String type;
    double amtPaid;
    public Member(String n, String m, String e, String type, double amt) {
        super(n, m, e);
        this.type = type;
        this.amtPaid = amt;
    }
}

public class SportsClubSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> empList = new ArrayList<>();
        ArrayList<Member> memList = new ArrayList<>();

        // Testing Data 
        empList.add(new SalariedEmployee("Sanjana", "999", "ram@xyz.com", "IT", "Manager", "01-01-2024", 50000));
        empList.add(new ContractEmployee("Shyam", "555", "sh@xyz.com", "Sports", "Coach", "02-01-2024", 40, 500));

        int choice;
        do {
            System.out.println("\n--- SPORTS CLUB MENU ---");
            System.out.println("1. Display Salaried/Contract Employees\n2. Search by ID\n3. Search by Name\n4. Display All Employees\n5. Salary by Designation\n6. Dept Wise (Top 5)\n7. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter type (1.Salaried 2.Contract): ");
                    int type = sc.nextInt();
                    for (Employee e : empList) {
                        if (type == 1 && e instanceof SalariedEmployee) System.out.println(e.id + " " + e.name);
                        if (type == 2 && e instanceof ContractEmployee) System.out.println(e.id + " " + e.name);
                    }
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    for (Employee e : empList) if (e.id == sid) System.out.println("Found: " + e.name);
                    break;
                case 3:
                    System.out.print("Enter Name: ");
                    String sname = sc.next();
                    for (Employee e : empList) if (e.name.equalsIgnoreCase(sname)) System.out.println("Found ID: " + e.id);
                    break;
                case 4:
                    for (Employee e : empList) System.out.println(e.id + " | " + e.name + " | " + e.designation);
                    break;
                case 5:
                    System.out.print("Enter Designation: ");
                    String desig = sc.next();
                    for (Employee e : empList) {
                        if (e.designation.equalsIgnoreCase(desig))
                            System.out.println(e.name + " Net Salary: " + e.calculateSalary());
                    }
                    break;
                case 6:
                    System.out.print("Enter Dept: ");
                    String dpt = sc.next();
                    int count = 0;
                    for (Employee e : empList) {
                        if (e.dept.equalsIgnoreCase(dpt) && count < 5) {
                            System.out.println(e.name);
                            count++;
                        }
                    }
                    break;
            }
        } while (choice != 7);
    }
    
}
