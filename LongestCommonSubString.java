package interviewPrograms;

public class LongestCommonSubString {
	public static void longSubString(String s1 , String s2)
	{
		String ans = "";
		int max = 0;
		for (int i = 0; i < s1.length(); i++) {
			int k = i;
			String temp = "";
			for (int j = 0; j < s2.length(); j++) {
				if (k < s1.length()&&s1.charAt(k) == s2.charAt(j)) {
					temp += s2.charAt(j);
				
						k++;
					
					
				} else {
					if (temp.length()>0 && temp.length()>max) {
						max = temp.length();
						ans = temp;
						j -= temp.length();
					}
					temp = "";
					k = i;
				}
			}
			if (temp.length()>0 && temp.length()>max) {
				max = temp.length();
				ans = temp;
			}
			
		}
		
		System.out.println(ans+" Is The Longest Common SubString Having Length "+max);
	}
	public static void main(String[] args) {
		String s1 = "ABABABABAAAABB";
		String s2 = "ABABAAABBA";
		longSubString(s1, s2);
	}
}
