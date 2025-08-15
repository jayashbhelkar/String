package stringMethods;

public class Contains {
	public static boolean contains2(String s , String t)
	{
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i)==t.charAt(0)) {
				int j = 0 , k = i;
				for (;j < t.length();) {
					if (s.charAt(k)==t.charAt(j)) {
						j++;
						k++;
					} else {
						break;
					}
				}
				if (j==t.length()) {
					return true;
				}
			}
		}
		return false;
	}
	public static boolean contains1(String s , String t)
	{
		int check = 0;
		for (int i = 0; i < s.length(); i++) {
			if (check<t.length() && s.charAt(i)==t.charAt(check)) {
				check++;
				if (check==t.length()) {
					return true;
				}
			} else {
//				if (check==t.length()) {
//					return true;
//				}
				if (check>0) {
					i=i-check;
					check=0;
				}
			}
		}
		return check==t.length();
	}
	public static void main(String[] args) {
		String s ="ssspss";
		System.out.println(contains1(s, "spss"));
		System.out.println(contains2(s, "spss"));
		System.out.println(s.contains("spss"));
	}
}
