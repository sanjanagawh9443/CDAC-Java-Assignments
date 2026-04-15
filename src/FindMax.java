
public class FindMax {
	
	public static int findMax(int[] a) {
		int max = a[0];
		for (int i = 0; i < a.length; i++) {
			if (a[i]>max) {
				max=a[i];
			}
		}
			return max;
	}
		 public static void main(String[] args) {
		        int[] arr = {10, 50, 30};
		        System.out.println("Max is: " + findMax(arr));
		 }
}
