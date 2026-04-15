public class DigitSums {
    public static int getDigitAddition(int num) {
        int sum = 0;
        while (num != 0) {
            sum = sum + (num % 10);
            num = num / 10;
        }
        return sum;
    }

    private static int[] getDigitSums(int[] b) {
        int[] arr = new int[b.length];
        for (int i = 0; i < b.length; i++) {
            arr[i] = getDigitAddition(b[i]);
        }
        return arr;
    }

    public static void main(String[] args) {
        int[] input = {12, 34, 56};
        int[] results = getDigitSums(input);
        for (int n : results) {
            System.out.print(n + " ");
        }
    }
}
