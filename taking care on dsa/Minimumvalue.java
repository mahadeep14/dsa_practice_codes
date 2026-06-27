class Minimumvalue{
    public static int minimum(int []nums){
        int min =nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        Minimumvalue obj =new Minimumvalue();
        int [] nums ={32,43,55,3,9};
        int result =obj.minimum(nums);
        System.out.println(result);
    }
}