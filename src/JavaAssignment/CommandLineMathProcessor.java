
package JavaAssignment;
import java.util.Scanner;

public class CommandLineMathProcessor {
    public static void main(String[] args) {
     
        if (args.length < 3) {
            Scanner sc = new Scanner(System.in);
            System.out.println("No arguments found in settings. Please type 3 numbers here:");
            args = new String[3];
            for (int i = 0; i < 3; i++) {
                System.out.print("Enter number " + (i + 1) + ": ");
                args[i] = sc.next();
            }
        }

        // Logic for your assignment
        for (String val : args) {
            int n = Integer.parseInt(val);
            
            if (isPrime(n)) {
                System.out.println("\n>>> " + n + " is PRIME. Table:");
                for (int i = 1; i <= 10; i++) {
                    System.out.print((n * i) + " ");
                }
                System.out.println();
            } else {
                double result = n / 10.0;
                System.out.println("\n>>> " + n + " is NOT PRIME. Result (n/10): " + result);
            }
        }
    }

    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
        
    }
}
