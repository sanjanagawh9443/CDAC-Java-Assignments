
package JavaAssignment;
import java.util.ArrayList;
import java.util.List;

// 1. Base Class (Entity)
class AbcEntity {
    int id;
    
    String name, email;

    public AbcEntity(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
}

// 2. Vendor Class (Renamed to AbcVendor)
class AbcVendor extends AbcEntity {
    String phone;
    List<String> products;

    public AbcVendor(int id, String name, String email, String phone, List<String> products) {
        super(id, name, email);
        this.phone = phone;
        this.products = products;
    }
}

// 3. Customer Base Class (Renamed to AbcCustomer)
class AbcCustomer extends AbcEntity {
    String creditClass, plan;
    double discounts;

    public AbcCustomer(int id, String name, String email, String creditClass, double discounts, String plan) {
        super(id, name, email);
        this.creditClass = creditClass;
        this.discounts = discounts;
        this.plan = plan;
    }
}

// 4. Individual Customer (extends AbcCustomer)
class AbcIndividual extends AbcCustomer {
    String phoneNumber;

    public AbcIndividual(int id, String name, String email, String cc, double d, String p, String ph) {
        super(id, name, email, cc, d, p);
        this.phoneNumber = ph;
    }
}

// 5. Company Customer (extends AbcCustomer)
class AbcCompany extends AbcCustomer {
    String relManager;
    double creditLine;
    List<String> extensions;
    List<String> phoneNumbers;

    public AbcCompany(int id, String name, String email, String cc, double d, String p, 
                      String rm, double cl, List<String> ext, List<String> nums) {
        super(id, name, email, cc, d, p);
        this.relManager = rm;
        this.creditLine = cl;
        this.extensions = ext;
        this.phoneNumbers = nums;
    }
}

// 6. Main Execution Class
public class AbcTelSystem {
    public static void main(String[] args) {
        // --- Vendor Example ---
        List<String> prodList = new ArrayList<>();
        prodList.add("Routers");
        prodList.add("Switch");
        AbcVendor v = new AbcVendor(501, "Cisco Systems", "sales@cisco.com", "12345", prodList);

        // --- Individual Customer Example ---
        AbcIndividual ind = new AbcIndividual(101, "Divya", "divya@mail.com", "A+", 5.0, "Monthly Plan", "9876543210");

        // --- Company Customer Example ---
        List<String> extList = new ArrayList<>(); extList.add("101"); extList.add("102");
        List<String> numList = new ArrayList<>(); numList.add("022-123"); numList.add("022-456");
        
        AbcCompany comp = new AbcCompany(201, "Google Inc", "admin@google.com", "Premium", 15.0, "Enterprise Plan", 
                                         "Mr. Rahul", 500000.0, extList, numList);

        // Display Output
        System.out.println("--- ABCTel System Details ---");
        System.out.println("Vendor: " + v.name + " | Products: " + v.products);
        System.out.println("Individual Cust: " + ind.name + " | Phone: " + ind.phoneNumber);
        System.out.println("Company Cust: " + comp.name + " | Manager: " + comp.relManager);
    }
}
