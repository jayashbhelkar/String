package interviewPrograms;

public class Anagram {
	public static boolean isAnagram1(String s1 , String s2)
	{
		if (s1.length()==s2.length()) {
			int[] ar = new int[127];
			for (int i = 0; i < s1.length(); i++) {
				ar[s1.charAt(i)]++;
				ar[s2.charAt(i)]--;
			}
			for (int i = 0; i < ar.length; i++) {
				if (ar[i]!=0) {
					return false;
				}
			}
			return true;
		}
		return false;
	}
	public static boolean isAnagram(String s1 , String s2) {
		if (s1.length()==s2.length()) {
			int[] ar1 = new int[127];
			int[] ar2 = new int[127];
			
			for (int i = 0; i < s1.length(); i++) {
				ar1[s1.charAt(i)]++;
				ar2[s2.charAt(i)]++;
			}
			
			for (int i = 0; i < ar1.length; i++) {
				if (ar1[i] != ar2[i]) {
					return false;
				}
			}
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		String s1= "Hello";
		String s2= "hello";
		
		System.out.println(isAnagram(s1, s2));
		System.out.println(isAnagram1(s1, s2));
	}
}
