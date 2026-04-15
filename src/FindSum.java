

// Find Sum of all Numbers within Array:
public class FindSum {
	
	public static int findSum(int[] a) {
		int sum = 0;
		for (int i = 0; i < a.length; i++) {
			sum = sum+a[i];
			
		}
		return sum;
	}
public static void main (String args[]) {
	int[] numbers = {10,20,30,40,50};
	int total = findSum(numbers);
	System.out.println("The total sum is: " + total);
 }
}
