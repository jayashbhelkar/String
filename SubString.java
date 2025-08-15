package stringMethods;

public class SubString {
	public static String sub(String s , int start , int end)
	{
		if (start<end && start > 0 && end < s.length()) {
			String ans ="";
			for (int i = start; i < end; i++) {
				 ans += s.charAt(i);
			}
			return ans;
		}
		return s;
	}
	public static void main(String[] args) {
		String s = "JayashPredeepBhelkar";
		
		System.out.println(sub(s, 6, 13));
	}
}
