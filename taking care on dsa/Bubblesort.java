public class Bubblesort {
    public static void main(String [] args){
        int [] arr ={45,54,34,32,78,90,89};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    int x =arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=x;
                }
            }
        }
        for(int i:arr){
            System.out.print(i+" ");
        }

    }
}
