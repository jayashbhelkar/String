package interviewPrograms;

public class SplitReverse {
	public static void main(String[] args) {
		String s = "I, evoL? ihcaP!";
		System.out.println(s);
		System.out.println(splitRevString(s));
	}
	public static String splitRevString(String s)
	{
		String ans = "";
		s = s.trim();
		String temp = "";
		for(int i = 0 ; i < s.length() ; i++)
		{
			char ch = s.charAt(i);
			if(ch!=' ')
			{
				temp+=ch;
			}
			else
			{
				String rev = reverse(temp);
				if(rev.length()>0)
				{
					ans= ans +reverse(temp)+" ";
				}
				temp = "";
			}
		}
		String rev = reverse(temp);
		if(rev.length()>0)
		{
			ans= ans +reverse(temp)+" ";
		}
		return ans.trim();
	}
	public static String reverse(String s)
	{
		String ans = "";
		if (s.length()>0) {
			char ch = s.charAt(s.length()-1);
			if(ch>='a' && ch<='z' || ch>='A' && ch<='Z')
			{
				for(int i = 0 ; i < s.length() ; i++)
				{
					ans = s.charAt(i)+ans;
				}
				return ans;
			}
			for(int i = 0 ; i < s.length()-1 ; i++)
			{
				ans = s.charAt(i)+ans;
			}
			return ans+ch;
		}
		return ans;
		
	}
}
