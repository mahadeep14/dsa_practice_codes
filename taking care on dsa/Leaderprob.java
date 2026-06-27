// class Leaderprob {
//     public static int []Leader(int []nums){
//         int count=0;
        
//         for(int i=0;i<nums.length;i++){
//             boolean isLeader =true;
//           for(int j=i+1;j<nums.length;j++){
//               if(nums[j]>nums[i]){
//                   isLeader=false;
//                   break;
//               }
//           }
//            if(isLeader){
//                count++;
//            }
//         }
//         int[]arr=new int[count];
//         int index=0;
//         for(int i=0;i<nums.length;i++){
//             boolean isLeader=true;
//             for(int j=i+1;j<nums.length;j++){
//                 if(nums[j]>nums[i]){
//                     isLeader=false;
//                     break;
//                 }
//             }
//             if(isLeader){
//                 arr[index++]=nums[i];
//             }
            
//         }
//         return arr;
//     }
//     public static void main(String[] args) {
//            int []nums={32,56,45,54,5,8,66}; 
//            Leaderprob obj =new Leaderprob();
//            int[]result =obj.Leader(nums);
//            for(int i=0;i<result.length;i++){
//            System.out.println(result[i]);
//            }
//     }
// }


//optimsed code

import java.util.*;

public class Leaderprob{
    public static int[]Leader(int[]nums){
        List<Integer> list=new ArrayList<>();
        
        for (int i = 0; i < nums.length; i++) {
        boolean isLeader = true;

        for (int j = i + 1; j < nums.length; j++) {
            if (nums[j] > nums[i]) {
                isLeader = false;
                break;
            }
        }
        
        if(isLeader){
            list.add(nums[i]);
        }
    }
       int[] arr = new int[list.size()];
    for (int i = 0; i < list.size(); i++) {
        arr[i] = list.get(i);
    }

    return arr;
} 
public static void main(String[] args){
    int[]nums={44,55,324,242,124,442,44};
     
     int[]result=Leader(nums);
     for(int i=0;i<result.length;i++){
         System.out.println(result[i]);
     }
}
}