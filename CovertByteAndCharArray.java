package stringMethods;

import java.util.Arrays;

public class CovertByteAndCharArray {
	public static byte[] convertByte(String s)
	{
		byte[] ar = new byte[s.length()];
		
		for (int i = 0; i < s.length(); i++) {
			ar[i] = (byte)s.charAt(i);
		}
		return ar;
	}
	public static char[] convertChar(String s)
	{
		char[] ch = new char[s.length()];
		
		for (int i = 0; i < s.length(); i++) {
			ch[i] = s.charAt(i);
		}
		return ch;
	}
	public static void main(String[] args) {
		String s = "Jayash Pradeep Bhelkar";
		
		System.out.println(Arrays.toString(convertChar(s)));
		System.out.println(convertChar(s));
		System.out.println(Arrays.toString(s.toCharArray()));
		System.out.println();
		System.out.println(Arrays.toString(convertByte(s)));
		System.out.println(Arrays.toString(s.getBytes()));
	}
}
