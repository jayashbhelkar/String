package interviewPrograms;

import java.util.Arrays;

public class PasswordValidation {
	public static void main(String[] args) {
		String password [] = {"iliketoCode" ,"teaMakemehappy" , "abracaDabra" , "passWord" , "blackcoffeeIsthebest" };
		System.out.println(Arrays.toString(password));
		System.out.println(Arrays.toString(validation(password)));
	}
	public static String[] validation(String[] password)
	{
		String[] ans = new String[password.length];
		for (int i = 0; i < password.length; i++) {
			if(password[i].length()<6)
			{
				ans[i] = "Weak";
				continue;
			}
			if(contains(password[i]))
			{
				ans[i] = "Weak";
				continue;
			}
			if (!validPass(password[i])) {
				ans[i] = "Weak";
				continue;
			}
			
			ans[i] = "Strong";
			
		}
		return ans;
	}
	public static boolean contains(String s)
	{
		String dictonary [] = {"coffee", "coding" , "happy" };
		for (int j = 0; j < dictonary.length; j++) {
			int check = 0;
			for (int i = 0; i < s.length(); i++) {
				if (check<dictonary[j].length() && s.charAt(i)==dictonary[j].charAt(check)) {
					check++;
					if (check == dictonary[j].length()) {
						return true;
					}
				} else {
					if(check>0)
					{
						i = i - check;
						check = 0;
					}
				}
			}
			if( check==dictonary[j].length())
			{
				return true;
			}

		}
		return false;
	}
	public static boolean validPass(String s)
	{
		boolean isUpper = false , isLower = false;
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(ch>='A'&&ch<='Z')
			{
				isUpper = true;
			}
			else if (ch>='a' && ch<='z') {
				isLower =  true;
			}
		}
		return isUpper&&isLower;
	}
}
