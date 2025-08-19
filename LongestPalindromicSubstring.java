package interviewPrograms;

public class LongestPalindromicSubstring {
	public static void main(String[] args) {
		String s = "CABABA";
		System.out.println(longPalindrom(s));
	}
	public static String longPalindrom(String s)
	{
		s = addSpaces(s);
		int max = 0;
		String longPal = "";
		
		int i = 0 , j = 0 , k = 0;
		
		while (i < s.length()) {
//			System.out.println(i+" "+j);
			if (j>0 && k < s.length()-1 ) {
				if (s.charAt(j-1)==s.charAt(k+1)) {
					j--;
					k++;
				}
				else if (k-j>0) {
					String temp = s.substring(j, k+1).replace(" ", "");
//					System.out.println(temp);
					if (temp.length()>max) {
						max = temp.length();
						longPal = temp;
					}
					i++;
					j=k=i;
				}
				else {
					i++;
					j=k=i;
				}				
			} 
			else {
				if (k-j>0) {
					String temp = s.substring(j, k+1).replace(" ", "");
					if (temp.length()>max) {
						max = temp.length();
						longPal = temp;
					}
					
				}
				i++;
				j=k=i;
			}
		}
		return longPal.trim();
	}
	public static String addSpaces(String s)
	{
		String ans = "";
		for(int i = 0 ; i < s.length() ; i++)
		{
			ans+=s.charAt(i)+" ";
		}
		return ans.trim();
	}
}
