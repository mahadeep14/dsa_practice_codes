import java.util.*;

public class arrEx5 {

    public static HashSet<String> Arrfind(int[] arr) {
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));

        HashSet<String> set = new HashSet<>();//to avoid duplicates

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == 0) {
                    int min = Math.min(arr[i], arr[j]);
                    int max = Math.max(arr[i], arr[j]);

                    set.add("[" + min + "," + max + "]");
                }
            }
        }
        return set;
    }

    public static void main(String[] args) {
        int[] arr5 = {4, -8, 6, -4, -6, 5};
        System.out.println(Arrfind(arr5));
    }
}