package stringMethods;

import java.util.Arrays;

public class String1 {
	public static void main(String[] args) {
		
		String s = "jayash pradeep bhelkar";
		
		// Get character at index 6
		System.out.println(s.charAt(6));
		
		// Get Unicode (ASCII) value of character at index 6
		System.out.println(s.codePointAt(6));
		
		// Get Unicode (ASCII) value of character before index 6
		System.out.println(s.codePointBefore(6));
		
		// Count the number of characters between index 0 and 8
		System.out.println(s.codePointCount(0, 9));
		
		// Compare two strings lexicographically
		System.out.println("Vinay".compareTo("Vijay")); // Positive
		System.out.println("Vijay".compareTo("Vinay")); // Negative
		
		// Compare strings ignoring case
		System.out.println("vijay".compareToIgnoreCase("vInay"));
		
		// Concatenate two strings
		System.out.println("hi".concat("hello"));
		
		// Check if string contains a specific sequence
		System.out.println(s.contains("pradeep"));
		
		// Check if string matches exactly (with same sequence)
		System.out.println("jayash".contentEquals("jayash"));
		
		// Check if string ends with specific suffix
		System.out.println(s.endsWith("bhelkar"));
		
		// Check if string starts with specific prefix
		System.out.println(s.startsWith("jayash"));
		
		// Convert string into byte array (ASCII values)
		byte[] ar = s.getBytes();
		System.out.println(Arrays.toString(ar));
		
		// Indent string by adding 4 spaces at the beginning
		System.out.println(s.indent(4));
		
		// Get index of first occurrence of 'y'
		System.out.println(s.indexOf('y'));
		
		// Get index of first 'a' after index 7
		System.out.println(s.indexOf("a", 7));
		
		// Get index where "yash" starts
		System.out.println(s.indexOf("yash"));
		
		// Check if string is blank (ignoring spaces)
		System.out.println("     ".isBlank());
		
		// Check if string is empty (spaces are considered content)
		System.out.println(" ".isEmpty());
		
		// Get index of last occurrence of 'a'
		System.out.println(s.lastIndexOf("a"));
		
		// Get length of the string
		System.out.println(s.length());
		
		// Repeat the string 4 times
		System.out.println("JayaPachu".repeat(4));
		
		// Replace all occurrences of 'a' with '@'
		System.out.println(s.replace('a' , '@'));
		
		// Replace the word "jayash" with "jaya"
		System.out.println(s.replace("jayash", "jaya"));
		
		// Split a string into array of words
		String s1 = "I love Pachu";
		String[] words = s1.split(" ");
		System.out.println(Arrays.toString(words));
		
		// Strip (trim) spaces from both ends
		System.out.println("    Jaya    ".strip());
		
		// Get substring from index 6 to end
		System.out.println(s.substring(6));
		
		// Get substring from index 0 to 5 (end index excluded)
		System.out.println(s.substring(0 , 6));
		
		// Convert string to char array
		char[] ch = s.toCharArray();
		System.out.println(Arrays.toString(ch));
		
		// Convert string to uppercase
		System.out.println(s.toUpperCase());
	}
}
