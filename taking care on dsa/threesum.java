
class Main {
    public static int[] threesum(int[] nums,int target) {
       for(int i=0;i<nums.length;i++){
           for(int j=i+1;j<nums.length;j++){
               for(int k=j+1;k<nums.length;k++){
                   if(nums[i]+nums[j]+nums[k]==target){
                       return new int[]{i,j,k};
                   }
               }
           }}
           return new int[]{};
       
       
    }
    public static void main(String []args){
        int[] nums={3,45,6,43,5,54,55,9};
        int target=14;
        Main obj = new Main();
        int[] result= obj.threesum(nums,target);
        System.out.println(result[0]+","+result[1]+","+result[2]);
    }
}