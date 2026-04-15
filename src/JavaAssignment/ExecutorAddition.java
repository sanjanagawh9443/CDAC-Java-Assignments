
package JavaAssignment;

import java.util.*;
import java.util.concurrent.*;

// Task to calculate addition of 3 numbers
class AdditionTask implements Callable<Integer> {
    private int num1, num2, num3;

    public AdditionTask(int num1, int num2, int num3) {
        this.num1 = num1;
        this.num2 = num2;
        this.num3 = num3;
    }

    @Override
    public Integer call() throws Exception {
        return num1 + num2 + num3;
    }
}

public class ExecutorAddition {
    public static void main(String[] args) {
        // Create an ExecutorService with a thread pool of size 5
        ExecutorService executor = Executors.newFixedThreadPool(5);
        
        // List to store Future objects
        List<Future<Integer>> futureList = new ArrayList<>();
        
        System.out.println("Submitting tasks to add 51 numbers (3 at a time)...");

        // Logic: 51 numbers total / 3 per task = 17 tasks
        int currentNumber = 1;
        for (int i = 0; i < 17; i++) {
            int n1 = currentNumber++;
            int n2 = currentNumber++;
            int n3 = currentNumber++;
            
            // Submit task and store the Future
            Future<Integer> future = executor.submit(new AdditionTask(n1, n2, n3));
            futureList.add(future);
        }

        int finalTotal = 0;
        try {
            // Retrieve results from all Futures
            for (Future<Integer> future : futureList) {
                finalTotal += future.get(); // get() waits for the thread to finish
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        } finally {
            // Shutdown the executor service
            executor.shutdown();
        }

        System.out.println("Total Addition of 51 numbers is: " + finalTotal);
    }
}
