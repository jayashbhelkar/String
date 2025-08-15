package stringMethods;

public class LargestCharacterFromString {
	public static void main(String[] args) {
		
		String s = "hifWGuybegyUEYG";
		
		char max = Character.MIN_VALUE;
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if (ch>max) {
				max = ch;
			}
		}
		System.out.println("Largest character: " + max);
		System.out.println("ASCII value: " + (int) max);
	}
}
