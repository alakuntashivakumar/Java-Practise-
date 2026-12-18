package javabasic;

public class Rec9 {

	public static void main(String[] args) {
		
String str="Shiva";
int i=str.length()-1;
 stringRev(i,str);
	}
	private static void stringRev(int i, String str) {

		if(i==0) {
			System.out.print(str.charAt(i));
			return;
		}
			System.out.print(str.charAt(i));
			 stringRev(i-1,str);
		
			
		
	}

}
