package stringMethods;

public class ReverseString {
	public static void main(String[] args) {
		String s = "nitin";
		System.out.println(s);
		System.out.println(reverse(s));
		System.out.println(isPalindrome(s));
	}
	public static String reverse(String s)
	{
		String rev = "";
		for (int i = s.length()-1; i >= 0; i--) {
			rev = rev +  s.charAt(i);; 
		}
		return rev;
	}
	public static boolean isPalindrome(String s)
	{
		return s.equals(reverse(s));
	}
}
