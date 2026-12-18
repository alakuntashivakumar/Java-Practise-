package javabasic;

public class Rec10 {
	public static int first=-1;
	public static int last=-1;
	
	public static void findOcc(String str, int idx,char element) {
		
		if(idx==str.length()) {
			System.out.println(first);
			System.out.println(last);
			return;
		}
		
		char currChar=str.charAt(idx);
		
		if(currChar==element) {
			if(first==-1) {
				first=idx;
			}
			else {
				last=idx;
			}
		}
		findOcc(str,idx+1,element);
	}

	public static void main(String[] args) {
findOcc("abaacdehaav",0,'a');
	}

}
