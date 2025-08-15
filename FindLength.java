package stringMethods;

public class FindLength {
	public static int findLength(String s)
	{
		int length = 0;
		
		try {
			while (true) {
				s.charAt(length++);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return length-1;
	}
	public static void main(String[] args) {
		String s = "JAyash";
		System.out.println(findLength(s));
		System.out.println(s.length());
	}
}
