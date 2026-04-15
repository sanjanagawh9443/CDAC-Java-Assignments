
/*
package model;

import java.util.List;

public class TestRunner {
    public static void main(String[] args) {
        // 1. Create an instance of your DAO implementation
        VehicleDao dao = new VehicleDaoImpl();

        // 2. Fetch all vehicles using your method
        List<Vehicle1> vehicles = dao.findAll();

        // 3. Print each vehicle's info to the console
        System.out.println("--- All Vehicles ---");
        for (Vehicle1 v : vehicles) {
            v.displayInfo(); // This calls the method you wrote in Vehicle1.java
        }
    }
}*/

package model;

import java.util.List;

public class TestRunner {
    public static void main(String[] args) {
        // 1. Initialize the Service (which uses the DAO)
        VehicleService service = new VehicleServiceImpl();

        // 2. Call the service to get the list
        List<Vehicle1> vehicleList = service.getAll();

        // 3. Print the output
        System.out.println("======= Vehicle Inventory =======");
        if (vehicleList.isEmpty()) {
            System.out.println("No vehicles found.");
        } else {
            for (Vehicle1 v : vehicleList) {
                // If you have a toString() in Vehicle1, this will print the details
                System.out.println(v); 
            }
        }
        System.out.println("=================================");
    }
}

