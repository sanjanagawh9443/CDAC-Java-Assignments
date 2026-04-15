
package JavaAssignment;

import java.util.*;

// Player Class
class Player {
    int playerId;
    String pName;
    String speciality;

    public Player(int playerId, String pName, String speciality) {
        this.playerId = playerId;
        this.pName = pName;
        this.speciality = speciality;
    }
}

// Team Class
class Team {
    int teamId;
    String tName;
    String coachName;
    ArrayList<Player> players = new ArrayList<>();

    public Team(int teamId, String tName, String coachName) {
        this.teamId = teamId;
        this.tName = tName;
        this.coachName = coachName;
    }
}

// Product Class
class Product {
    int id;
    String name;
    String type;
    double price;

    public Product(int id, String name, String type, double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
    }

    public double calculateTax() {
        if (type.equalsIgnoreCase("perishable")) {
            return 0.05 * price;
        } else {
            return (0.15 * price) + 100;
        }
    }
}

// Main Class containing all logic
public class AssignmentSolution {
    static ArrayList<Team> teams = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Part 1: Quick demonstration of Product Tax Calculation
        System.out.println("--- Product Tax Calculation Demo ---");
        Product p1 = new Product(101, "Milk", "perishable", 50);
        Product p2 = new Product(102, "Chair", "nonperishable", 1000);
        System.out.println(p1.name + " Tax: " + p1.calculateTax());
        System.out.println(p2.name + " Tax: " + p2.calculateTax());

        // Part 2: IPL Team Management Menu
        while (true) {
            System.out.println("\n--- IPL Team Management ---");
            System.out.println("1. Add Team\n2. Delete Team\n3. Delete Player\n4. Display Batsmen\n5. Search Speciality\n6. Add Player\n7. Modify Coach\n8. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1: addTeam(); break;
                case 2: deleteTeam(); break;
                case 3: deletePlayer(); break;
                case 4: displayBySpec("Batsman"); break;
                case 5: 
                    System.out.print("Enter speciality: ");
                    displayBySpec(sc.next()); 
                    break;
                case 6: addPlayer(); break;
                case 7: modifyCoach(); break;
                case 8: System.exit(0);
            }
        }
    }

    static void addTeam() {
        System.out.print("Enter Team ID, Name, Coach Name: ");
        teams.add(new Team(sc.nextInt(), sc.next(), sc.next()));
        System.out.println("Team added!");
    }

    static void deleteTeam() {
        System.out.print("Enter Team ID to delete: ");
        int id = sc.nextInt();
        teams.removeIf(t -> t.teamId == id);
    }

    static void addPlayer() {
        System.out.print("Enter Team ID to add player to: ");
        int tid = sc.nextInt();
        for (Team t : teams) {
            if (t.teamId == tid) {
                System.out.print("Enter Player ID, Name, Speciality: ");
                t.players.add(new Player(sc.nextInt(), sc.next(), sc.next()));
                return;
            }
        }
        System.out.println("Team not found!");
    }

    static void deletePlayer() {
        System.out.print("Enter Player ID to delete: ");
        int pid = sc.nextInt();
        for (Team t : teams) {
            t.players.removeIf(p -> p.playerId == pid);
        }
        System.out.println("Player deleted (if existed).");
    }

    static void displayBySpec(String spec) {
        System.out.println("Displaying players with speciality: " + spec);
        for (Team t : teams) {
            for (Player p : t.players) {
                if (p.speciality.equalsIgnoreCase(spec)) {
                    System.out.println(p.pName + " from team " + t.tName);
                }
            }
        }
    }

    static void modifyCoach() {
        System.out.print("Enter Team ID and New Coach Name: ");
        int tid = sc.nextInt();
        String name = sc.next();
        for (Team t : teams) {
            if (t.teamId == tid) { t.coachName = name; return; }
        }
    }
}
