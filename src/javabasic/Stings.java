package javabasic;

public class Stings {
	public static void main(String args[]) {
		
		/*String str="Tony";
		String ln="Starkkk";
String fn=str +" "+ ln; //concatenation,   str length(),charAt()
for(int i=0;i<fn.length();i++) {
	if(i==3) {
	System.out.print(fn.charAt(i));
}
}  */
		
	/*	String str="wello";
		String str1="Hello"	;
	if(str.compareTo(str1)==0) {
		System.out.print("equal");
	}
		else {
			System.out.print("Not equal");
		}
		
		*/
		
		String sentence="My name is tony stark";
		String str=sentence.substring(11,sentence.length())
				;
		System.out.print(str);
	}
	
}
