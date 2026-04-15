
package JavaAssignment;
import java.util.Scanner;

class Friend {
    int id;
    String name, lastname, mobno, email, bdate, address;
    String[] hobbies; 

    public Friend(int id, String name, String lastname, String[] hobbies, String mobno, String email, String bdate, String address) {
        this.id = id;
        this.name = name;
        this.lastname = lastname;
        this.hobbies = hobbies;
        this.mobno = mobno;
        this.email = email;
        this.bdate = bdate;
        this.address = address;
    }

    public void displayFriend() {
        System.out.println("ID: " + id + " | Name: " + name + " " + lastname);
        System.out.println("Hobbies: " + String.join(", ", hobbies));
        System.out.println("Contact: " + mobno + " | Email: " + email);
        System.out.println("B'day: " + bdate + " | Address: " + address);
        System.out.println("-----------------------------------");
    }
}

public class FriendManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many friends details do you want to enter? ");
        int count = sc.nextInt();
        Friend[] friends = new Friend[count];

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Enter Details for Friend " + (i + 1) + " ---");
            System.out.print("ID: "); int id = sc.nextInt();
            sc.nextLine(); // Buffer clear
            System.out.print("First Name: "); String name = sc.nextLine();
            System.out.print("Last Name: "); String lname = sc.nextLine();
            
            System.out.print("Enter hobbies (comma separated, e.g. Music,Cricket): ");
            String hobbyInput = sc.nextLine();
            String[] hobbies = hobbyInput.split(",");

            System.out.print("Mobile No: "); String mob = sc.nextLine();
            System.out.print("Email: "); String mail = sc.nextLine();
            System.out.print("Birth Date: "); String bdate = sc.nextLine();
            System.out.print("Address: "); String addr = sc.nextLine();

            friends[i] = new Friend(id, name, lname, hobbies, mob, mail, bdate, addr);
        }

        int choice;
        do {
            System.out.println("\n--- FRIEND MENU ---");
            System.out.println("1. Display All Friends\n2. Search by ID\n3. Search by Name\n4. Search by Hobby\n5. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    for (Friend f : friends) f.displayFriend();
                    break;
                case 2:
                    System.out.print("Enter ID: ");
                    int sid = sc.nextInt();
                    for (Friend f : friends) if (f.id == sid) f.displayFriend();
                    break;
                case 3:
                    System.out.print("Enter Name: ");
                    String sname = sc.nextLine();
                    for (Friend f : friends) if (f.name.equalsIgnoreCase(sname)) f.displayFriend();
                    break;
                case 4:
                    System.out.print("Enter Hobby: ");
                    String shobby = sc.nextLine();
                    for (Friend f : friends) {
                        for (String h : f.hobbies) {
                            if (h.trim().equalsIgnoreCase(shobby)) {
                                f.displayFriend();
                                break;
                            }
                        }
                    }
                    break;
            }
        } while (choice != 5);
        sc.close();
    }
}
