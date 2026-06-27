import java.util.*;

public class arrEx1 {

    public static int maxsubarr(int[] arr) {
        int currentarr = arr[0];
        int maxarr = arr[0];

        for (int i = 1; i < arr.length; i++) {
            currentarr = Math.max(arr[i], arr[i] + currentarr);
            maxarr = Math.max(maxarr, currentarr);
        }

        return maxarr; 
	
    }

    public static void main(String[] args) {

        int[] arr2 = {2, 3, -8, 7, -1, 2, 3};

        System.out.println(maxsubarr(arr2));
    }
}