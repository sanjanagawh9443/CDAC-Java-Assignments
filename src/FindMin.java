
public class FindMin {

	public static int findMin(int a[]) {
		int min = 0;
		for (int i = 0; i<a.length; i++) {
			if (a[i]>min) {
				min=a[i];
			}
		}
			return min;
		}
	public static void main(String[] args) {
        int[] arr = {10, 50, 30};
        System.out.println("Min is: " + findMin(arr));
	}
}


