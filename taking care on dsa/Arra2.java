public class Arra2 {
    public static void main(String []args){
        int [] arr ={45, 23, 67,75};
        int insertvalue=20;
        int insertindex=2;
        for(int i:arr){
            System.out.println(i);
        }
        System.out.println();
        int [] newarr=new int[arr.length+1];
        for(int j=0;j<arr.length;j++){
            newarr[j]=arr[j];
        }
        newarr[insertindex]=insertvalue;
       for(int i=insertindex+1;i<newarr.length;i++){
        newarr[i]=arr[i-1];
       }
    }
}
