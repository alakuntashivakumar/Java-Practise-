package javabasic;

public class Rec13 {

	public static boolean[] map=new boolean[26];
	public static void removeDupli(String str,int idx,String newString) {
		
		if(idx==str.length()) {
			System.out.println(newString);
			return;
			
		}
		
		char currChar=str.charAt(idx);
		
		if(map[currChar-'a']==false) {
			newString+=currChar;
			map[currChar-'a']=true;
			removeDupli(str,idx+1,newString);
		}else {
			removeDupli(str,idx+1,newString);
		}
	}
	public static void main(String[] args) {
removeDupli("aabbcdda",0,"");
	}

}
