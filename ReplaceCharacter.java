package stringMethods;

public class ReplaceCharacter {
	public static void main(String[] args) {
		String s ="piyushi";
		System.out.println("Original String:   " + s);
	    System.out.println("After Replacing:   " + replaceChar(s, 'i', 'e'));
		
	}
	public static String replaceChar(String s , char old , char naya)
	{
		String ans = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch == old) {
				ans += naya;
			} else {
				ans += ch;
			}
		}
		return ans;
	}
}
