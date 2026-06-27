public class Deletion {
    public static void main(String[] args) {
        int[]arr={23,45,67,89,12};
        int deleteindex=2;
        int [] newarr=new int[arr.length-1];
        for(int i=0;i<deleteindex;i++){
            newarr[i]=arr[i];   
        }
        for(int i=deleteindex;i<newarr.length;i++){
            newarr[i]=arr[i+1];
        }
        for(int i:newarr){
            System.out.print(i+" ");
        }
    }
}
