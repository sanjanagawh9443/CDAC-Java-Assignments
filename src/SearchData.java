
public class SearchData {

    public static int searchData(int[] a, int num) {
        for (int i = 0; i < a.length; i++) {
            if (num == a[i]) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] myNumbers = {10, 20, 30, 40, 50};
        int findMe = 30;
        
        int result = searchData(myNumbers, findMe);
        
        if (result != -1) {
            System.out.println("Number " + findMe + " found at index: " + result);
        } else {
            System.out.println("Number " + findMe + " not found in the array.");
        }
    }
}
