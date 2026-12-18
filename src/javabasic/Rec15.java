package javabasic;

import java.util.HashSet;

public class Rec15 {
	
	public static void uniqSub(String str,int idx,String newString,HashSet<String> set){
		
		if(idx==str.length()) {
			if(set.contains(newString)) {
				return;
			}else {
				System.out.println(newString);
				set.add(newString);
				return;
			}
		}
		
		char currChar = str.charAt(idx);
		
		//tp be
		uniqSub(str,idx+1,newString+currChar,set);
		
		//not to be
		uniqSub(str,idx+1,newString,set);
	}

	public static void main(String[] args) {
		HashSet<String> set=new HashSet<>();
uniqSub("aaa",0," ",set);
	}

}
