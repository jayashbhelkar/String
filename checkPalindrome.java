package stringMethods;

public class checkPalindrome {
	public static boolean isPalindrome(String s)
	{
		int i;
		for (i = 0; i < s.length()/2; i++) {
			if (s.charAt(i) != s.charAt(s.length()-1-i)) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		String s = "nitin";
		System.out.println(s);
		System.out.println(isPalindrome(s));
		System.out.println(ReverseString.isPalindrome(s));
	}
}
