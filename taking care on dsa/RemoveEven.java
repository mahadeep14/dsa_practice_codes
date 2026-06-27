public class RemoveEven {
    public static int []RemoveEv(int []nums){
       int oddcount=0;
       for(int i=0;i<nums.length;i++){
        if(nums[i]%2!=0){
            oddcount++;
        }
    }
        int []oddarr=new int[oddcount];
        int ind=0;
        for(int j=0;j<nums.length;j++){
            if(nums[j]%2!=0){
                oddarr[ind]=nums[j];
                ind++;
            }

        }
        return oddarr;
       }  
    
    
    
    public static void main(String[]args){
        int []nums={32,55,66,77,88,99};
       RemoveEven re=new RemoveEven();
       int []result=re.RemoveEv(nums);
         System.out.println("The odd numbers are:");
            for(int i=0;i<result.length;i++){
                System.out.print(result[i]+" ");
            }
    }
}

