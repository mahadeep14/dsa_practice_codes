public class Inserting {
    public static void main(String[] args) {

        int[] arr = {45, 23, 67, 75};
        int insertvalue = 20;
        int insertindex = 2;

        int[] newarr = new int[arr.length + 1];

        // copy before index
        for (int i = 0; i < insertindex; i++) {
            newarr[i] = arr[i];
        }

        // insert value
        newarr[insertindex] = insertvalue;

        // copy after index
        for (int i = insertindex + 1; i < newarr.length; i++) {
            newarr[i] = arr[i - 1];
        }

        // print result
        for (int i : newarr) {
            System.out.print(i + " ");
        }
    }
}