package javabasic;

public class Rec11 {

	public static boolean sortOrNot(int[] numb,int idx) {
		
		if(idx==numb.length-1) {
			return true;
		}
		
		if(numb[idx]<numb[idx+1]){
			return 	sortOrNot(numb,idx+1);
				}else {
					return false;
				}
	}
	public static void main(String[] args) {
		int numb[]= {1,2,3,4,5};
System.out.println(sortOrNot(numb,0));
	}

}
