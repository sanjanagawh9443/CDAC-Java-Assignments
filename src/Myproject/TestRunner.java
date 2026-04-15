package Myproject;


public class TestRunner {
    public static void main(String[] args) {
        // --- 1D Array (ArrayService) को टेस्ट करना ---
        System.out.println("--- 1D Array Test ---");
        int[] arr1D = new int[3];
        ArrayService.acceptData(arr1D); // ArrayService का मेथड कॉल किया
        ArrayService.displayData(arr1D);
        System.out.println("\n1D Sum: " + ArrayService.findSum(arr1D));

        // --- 2D Array (Array2DService) को टेस्ट करना ---
        System.out.println("\n--- 2D Array Test ---");
        int[][] arr2D = new int[2][2];
        Array2DService.acceptData(arr2D); // Array2DService का मेथड कॉल किया
        Array2DService.displayData(arr2D);
        System.out.println("2D Max: " + Array2DService.findMax(arr2D));
    }
}
