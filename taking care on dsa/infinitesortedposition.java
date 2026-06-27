public class infinitesortedposition {
    public static int findposition(int []nums,int target){
        int start=0;
        int end=1;
        while(target>nums[end]){
            int newstart=end+1;
            end=end+(end-start+1)*2;
            start=newstart;

        }
        return binarysearch(nums,target,start,end);
    }
    public static int binarysearch(int []nums,int target,int start,int end){
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target<nums[mid]){
                end=mid-1;
            }
            else if(target>nums[mid]){
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int []nums={3,5,7,9,10,90,100,130,140,160,170};
        int target=10;
        int result=findposition(nums,target);
        if(result==-1){
            System.out.println("Element not found");
        }
        else{
            System.out.println("Element found at index: "+result);
        }
    }
}