package interviewPrograms;

public class Validation {
    public static boolean emailValidation(String s)
    {
        int ct = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch=='@')
            {
                ct++;
            }
        }
        if (ct!=1 || s.charAt(0)=='@'|| s.charAt(s.length()-1)=='@'||s.charAt(0)=='.'|| s.charAt(s.length()-1)=='.')
        {
            return false;
        }
        String[] words = s.split("@");
        if (words[0].charAt(words[0].length()-1)=='.')
        {
            return false;
        }
        boolean isLowerOrNum = true;
        if (words[0].contains(".."))
        {
            return false;
        }
        for (int i = 0; i < words[0].length(); i++) {
            char ch = words[0].charAt(i);
            if (ch>='A'&&ch<='Z')
            {
                return false;
            } else if ((ch!='.') && (ch<'a'||ch>'z')&& (ch<'0'||ch>'9')) {
                isLowerOrNum = false;
            }

        }
        boolean isValidEmail = false;
        if (words[1].equals("gmail.com")||words[1].equals("yahoo.com"))
        {
            isValidEmail = true;
        }
        return isLowerOrNum&&isValidEmail;
    }
    public static boolean passwordValidation(String s)
    {
        boolean isUpper = false , isLower = false , isDigit = false , isSpecial = false , isSpace = true;
        if (s.length()<8 || s.length()>16){
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch>='A'&&ch<='Z')
            {
                isUpper = true;
            } else if (ch>='a'&&ch<='z') {
                isLower=true;
            } else if (ch>='0'&&ch<='9') {
                isDigit=true;
            } else if (ch==' ') {
                isSpace = false;
            } else {
                isSpecial=true;
            }
        }
        return isUpper&&isLower&&isDigit&&isSpecial&&isSpace;
    }
    public static boolean validateNumber(String s)
    {
        if (s.length()!=10){
            return false;
        }
        char ch = s.charAt(0);
        if (ch!='9'&&ch!='8'&&ch!='7'&&ch!='6')
        {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            if (ch1<'0'||ch1>'9')
            {
                return false;
            }

        }
        return true;
    }

    public static void main(String[] args) {
        String s = "8459309278";
        String pass = "Jayash@424";
        String email = "jayashbhelkar424@gmail.com";
        System.out.println(emailValidation(email));
        System.out.println(passwordValidation(pass));
        System.out.println(validateNumber(s));
    }
}
