package stringMethods;

public class ToggleChange {
	public static String toUpper(String s)
	{
		String ans = "";
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch>='a'&&ch<='z') {
				ans += (char)(ch-32);
			}
			else {
				ans += ch;
			}
		}
		return ans;
	}
	public static String toLower(String s)
	{
		String ans = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch>='A'&&ch<='Z') {
				ans += (char)(ch+32);
			} else {
				ans += ch;
			}
		}
		return ans;
	}
	public static String changeToggle(String s)
	{
		String ans = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch>='a'&&ch<='z') {
				ans += (char)(ch-32);
			}
			else if (ch>='A'&&ch<='Z') {
				ans += (char)(ch+32);
			}
			else {
				ans += ch;
			}
		}
		return ans;
	}
	public static void main(String[] args) {
		String input = "AbCdEfGhIj";

        System.out.println("Original String:   " + input);
        System.out.println("To Lowercase:      " + toLower(input));
        System.out.println("To Uppercase:      " + toUpper(input));
        System.out.println("Toggle Case:       " + changeToggle(input));
	}
}
