package calc;
/**This class is meant for 
 * adding two integers and for concatinating
 *  two strings. 
 *  Author:Gowthami GOsula*/

public class add {
	/**this method returns addition of two integers as result.  */
	public static int addition(int a,int b){
		return a+b;
	}
	
		/**this method returns concatenation result of two strings.*/
		
public static String addition(String s1,String s2){
	return s1+s2;
}
	public static void main(String args[]) {
		System.out.println(addition(5,2));
		System.out.println(addition("chintu","Mythili"));
		
	}

}
