
package JavaAssignment;

import java.util.Vector;
import java.util.Enumeration;

public class VectorEnumerationDemo {
    public static void main(String[] args) {
        // Create a Vector to store Strings
        Vector<String> fruits = new Vector<>();

        // Adding elements to the Vector
        fruits.add("Mango");
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Grapes");

        System.out.println("--- Navigating Vector using Enumeration ---");

        // 1. Get the Enumeration object from the vector
        Enumeration<String> en = fruits.elements();

        // 2. Use hasMoreElements() and nextElement() to navigate
        while (en.hasMoreElements()) {
            String fruit = en.nextElement();
            System.out.println("Fruit Name: " + fruit);
        }
    }
}
