
package JavaAssignment;

import java.util.*;

public class CityTreeMap {
    // TreeMap automatically sorts cities alphabetically
    static TreeMap<String, List<String>> cityMap = new TreeMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- City Tree Management System ---");
            System.out.println("1. Add New City & Trees (Check if exists)");
            System.out.println("2. Find List of Trees for a City");
            System.out.println("3. Delete a Particular City");
            System.out.println("4. Display All Cities and Trees (Iterator/ForEach)");
            System.out.println("5. Add a New Tree to an Existing City");
            System.out.println("6. Find All Cities where a Tree exists");
            System.out.println("7. Exit");
            System.out.print("Select Option: ");
            
            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            switch (choice) {
                case 1: addEntry(); break;
                case 2: findTrees(); break;
                case 3: deleteCity(); break;
                case 4: displayAll(); break;
                case 5: addNewTreeToCity(); break;
                case 6: searchCityByTree(); break;
                case 7: System.out.println("Exiting..."); System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }

    // Q7 - Point 3: Add new entry + Check existence
    static void addEntry() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();
        if (cityMap.containsKey(city)) {
            System.out.println("Error: City already exists!");
            return;
        }
        System.out.print("Enter tree names (comma separated): ");
        String[] trees = sc.nextLine().split(",");
        // Using ArrayList so the list can be modified later (Point 5)
        cityMap.put(city, new ArrayList<>(Arrays.asList(trees)));
        System.out.println("City and trees stored.");
    }

    // Q7 - Point 1: Find trees for a city
    static void findTrees() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();
        if (cityMap.containsKey(city)) {
            System.out.println("Trees in " + city + ": " + cityMap.get(city));
        } else {
            System.out.println("City not found.");
        }
    }

    // Q7 - Point 2: Delete a city
    static void deleteCity() {
        System.out.print("Enter City Name to delete: ");
        String city = sc.nextLine();
        if (cityMap.remove(city) != null) {
            System.out.println("City deleted successfully.");
        } else {
            System.out.println("City not found.");
        }
    }

    // Q7 - Point 4: Display using Iterator and ForEach
    static void displayAll() {
        System.out.println("\n--- [Using Iterator] ---");
        Iterator<Map.Entry<String, List<String>>> it = cityMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, List<String>> entry = it.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\n--- [Using ForEach] ---");
        cityMap.forEach((city, trees) -> System.out.println(city + " -> " + trees));
    }

    // Q8 - Point 5: Add a new tree to existing list
    static void addNewTreeToCity() {
        System.out.print("Enter City Name: ");
        String city = sc.nextLine();
        if (cityMap.containsKey(city)) {
            System.out.print("Enter new tree name to add: ");
            String newTree = sc.nextLine();
            cityMap.get(city).add(newTree.trim());
            System.out.println("Tree added to " + city);
        } else {
            System.out.println("City does not exist.");
        }
    }

    // Q8 - Point 6: Search cities by tree name
    static void searchCityByTree() {
        System.out.print("Enter Tree name to search: ");
        String searchTree = sc.nextLine().trim();
        boolean found = false;
        System.out.println("Cities containing '" + searchTree + "':");
        
        for (Map.Entry<String, List<String>> entry : cityMap.entrySet()) {
            for (String tree : entry.getValue()) {
                if (tree.trim().equalsIgnoreCase(searchTree)) {
                    System.out.println("- " + entry.getKey());
                    found = true;
                    break; 
                }
            }
        }
        if (!found) System.out.println("No cities found with this tree.");
    }
}
