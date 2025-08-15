package stringMethods;

public class ReplaceFirstOccurrence {
    public static String replaceFirstOccurrence(String s, char oldChar, char newChar) {
        char[] ch = s.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (ch[i] == oldChar) {
                ch[i] = newChar;
                return new String(ch); 
            }
        }
        return new String(ch);
    }

    public static void main(String[] args) {
        String s = "jayash";
        System.out.println("Original String:   " + s);
        System.out.println("After Replacement: " + replaceFirstOccurrence(s, 'a', 'e'));
    }
}
