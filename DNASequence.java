package interviewPrograms;

public class DNASequence {
	public static void main(String[] args) {
		String n = "000001001011101010010110011";
		System.out.println(generateDNA(n));
	}
	public static String generateDNA(String s)
	{	
		if(s.length()%3!=0)
		{
			return "It IS Not A Valid DNA Sequence";
		}
		for(int i = 0 ; i < 3 ; i++ )
		{
			if(s.charAt(i)!='0')
			{
				return "It IS Not A Valid DNA Sequence";
			}
		}
		if(s.length()>3)
		{
			String tempAns = "";
			String temp = "";
			for (int i = 3; i < s.length(); i++) {
				char ch = s.charAt(i);
				if(temp.length()<3)
				{
					temp+=ch;
				}
				else
				{
						tempAns+=generateCharacter(temp);
						temp = "";
						temp+=ch;
				}
			}
			tempAns+=generateCharacter(temp);
			return tempAns;
		}
		return "It IS Not A Valid DNA Sequence";

	}
	public static char generateCharacter(String s)
	{
		switch (s) {
		case "001": return 'C';
		
		case "010" : return 'G';
		
		case "011" : return 'A';
		
		case "101" : return 'T';
		
		case "110" : return 'T';

		default:
			return 'x';
		}
	}
}
