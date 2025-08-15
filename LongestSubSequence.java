package interviewPrograms;

public class LongestSubSequence {
	public static void subSequence(String s)
	{
		char[] s1 = s.toCharArray();
		int max = 0;
		char ch = s1[0];
		int ct = 0;
		
		for (int i = 0; i < s1.length-1; i++) {
			if (s1[i]==s1[i+1]) {
				ct++;
			}
			else {
				if (ct>max) {
					max = ct;
					ch = s1[i];
				}
				ct = 0;
			}
		}
		if (ct>max) {
			max = ct;
			ch = s1[s1.length-1];
		}
		System.out.println(ch+" Is Repeated "+max+" Times");
	}
	public static void main(String[] args) {
		String s = "aajjjjjjjabbbbbajjjjj";
		subSequence(s);
	}
}
