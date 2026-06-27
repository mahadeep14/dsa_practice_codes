public class arrEx3{
	public static Boolean isdivideby3(String s){
		int remainder =0;
		for(char c: s.toCharArray()){
		remainder =(remainder*2+(c-'0'))%3;
		}
		return remainder ==0;	
	}

	public static void main(String []args){

	String r ="10001111";
	System.out.println(isdivideby3(r));
	}
}