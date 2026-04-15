
package JavaAssignment;

import java.io.*;
import java.util.*;

// Class to store shared product information
class ProductInfo {
    int id;
    String name;
    int qty;
    double price;

    public ProductInfo(int id, String name, int qty, double price) {
        this.id = id;
        this.name = name;
        this.qty = qty;
        this.price = price;
    }
}

// Shared Buffer for Inter-thread Communication
class SharedBuffer {
    private ProductInfo product;
    private boolean available = false;

    public synchronized ProductInfo get() {
        while (!available) {
            try { wait(); } catch (InterruptedException e) {}
        }
        available = false;
        notify();
        return product;
    }

    public synchronized void put(ProductInfo product) {
        while (available) {
            try { wait(); } catch (InterruptedException e) {}
        }
        this.product = product;
        available = true;
        notify();
    }
}

class Producer extends Thread {
    SharedBuffer buffer;
    String inputFile = "productdata.dat";

    Producer(SharedBuffer buffer) { this.buffer = buffer; }

    public void run() {
        // Ensure file exists before reading
        File file = new File(inputFile);
        if (!file.exists()) {
            System.out.println("Producer: Creating missing input file...");
            try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
                pw.println("1,Shoes,2,3000");
                pw.println("2,Laptop,1,45000");
                pw.println("3,Shirt,5,1200");
            } catch (IOException e) { System.out.println(e.getMessage()); }
        }

        try (BufferedReader br = new BufferedReader(new FileReader(inputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    ProductInfo p = new ProductInfo(
                        Integer.parseInt(data[0].trim()), 
                        data[1].trim(), 
                        Integer.parseInt(data[2].trim()), 
                        Double.parseDouble(data[3].trim())
                    );
                    buffer.put(p);
                    System.out.println("Producer: Read " + p.name);
                }
            }
            buffer.put(null); // Signal termination
        } catch (IOException | NumberFormatException e) {
            System.out.println("Producer Error: " + e.getMessage());
        }
    }
}

class Consumer extends Thread {
    SharedBuffer buffer;
    String outputFile = "productamount.dat";

    Consumer(SharedBuffer buffer) { this.buffer = buffer; }

    public void run() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(outputFile))) {
            while (true) {
                ProductInfo p = buffer.get();
                if (p == null) break; 

                // Calculation: (qty * price) + (10% of price)
                double amount = (p.qty * p.price) + (0.10 * p.price);
                
                String record = p.id + ":" + p.name + ":" + p.qty + ":" + p.price + ":" + amount;
                bw.write(record);
                bw.newLine();
                System.out.println("Consumer: Calculated amount for " + p.name);
            }
            System.out.println("Consumer: Calculations written to " + outputFile);
        } catch (IOException e) {
            System.out.println("Consumer Error: " + e.getMessage());
        }
    }
}

public class ProducerConsumerApp {
    public static void main(String[] args) {
        SharedBuffer buffer = new SharedBuffer();
        Producer p = new Producer(buffer);
        Consumer c = new Consumer(buffer);
        
        p.start();
        c.start();
    }
}
