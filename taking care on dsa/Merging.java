public class Merging {
    public static void main(String[] args) {
        
        int[]arr1 = {23,45,67,89,12};
        int[]arr2={87,56,34,90};
        int []newarr= new int[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++){
            newarr[i]=arr1[i];
        }
        for(int i=0;i<arr2.length;i++){
            newarr[arr1.length+i]=arr2[i];
        }
        for(int i:newarr){
            System.out.print(i+" ");
        }
    }
}
