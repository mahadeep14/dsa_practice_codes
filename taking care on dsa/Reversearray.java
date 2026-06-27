public class Reversearray {
    public static int[] reverse(int []nums,int start,int end){
      while(start<end){
        int temp=nums[start];
        nums[start]=nums[end];
        nums[end]=temp;
        start++;
        end--;
      }
      return nums;
    }
    public static void main(String[] args) {
      
      int []nums={3,55,45,54};
      int []result=reverse(nums,0,nums.length-1);
        System.out.println("The reversed array is:");
        for(int i=0;i<result.length;i++){
            System.out.print(result[i]+" ");
        }

    } 
}
