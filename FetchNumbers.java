package interviewPrograms;

public class FetchNumbers {
	    public static int sumOfNum(String s)
	    {
	        int sum = 0;
	        for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);
	            if (ch>='0' && ch<='9'){
	                sum+=(ch-48);
	            }
	        }
	        return sum;
	    }
	    public static int findNumbers(String s){
	        String ans = "";
	        for (int i = 0; i < s.length(); i++) {
	            char ch = s.charAt(i);
	            if (ch>='0' && ch<='9'){
	                ans+=ch;
	            }
	        }
	        return Integer.parseInt(ans);
	    }

	    public static void main(String[] args) {
	        String s = "ab1cd2vf4!@#13";
	        System.out.println(findNumbers(s));
	        System.out.println(sumOfNum(s));
	    }
	}
