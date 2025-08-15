package interviewPrograms;

public class CommonChar {
	
	    public static int longestCommonSubsequence(String text1, String text2) {
	        int ct = 0;
	        for(int i = 0 ; i< text1.length() ; i++)
	        {
	            char ch = text1.charAt(i);
	            for(int j = 0 ; j< text2.length(); j++)
	            {
	                char ch2 = text2.charAt(j);
	                if(ch==ch2)
	                {
	                    ct++;
	                }
	            }
	        }
	        return ct;
	    }
	    
	    public static void main(String[] args) {
			String s1 = "ezupkr";
			String s2 = "ubmrapg";
			System.out.println(longestCommonSubsequence(s1, s2));
		}
	
}
