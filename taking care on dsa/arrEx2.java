import java.util.*;

public class arrEx2{
	public static int missingnum(int []arr){
			
		int n = arr.length+1;
	    int	expectsum=n*(n+1)/2;
            int   actualsum=0;
	for(int num:arr){
	actualsum+=num;
	}
	return expectsum -actualsum;
}
public static void main(){
	int []arr1={2,5,6,4,1};
	System.out.println(missingnum(arr1));
	}
}