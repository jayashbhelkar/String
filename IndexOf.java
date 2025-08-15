package stringMethods;

public class IndexOf {
	public static int findIndex(String s , char ch)
	{
		int i;
		for ( i = 0; i < s.length(); i++) {
			if (s.charAt(i) == ch) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] s1) {
		String s = "Hipopotomus";
		System.out.println(s);
		System.out.println(findIndex(s, 't'));
		System.out.println(s.indexOf('t'));
	}
}
