package interviewPrograms;

public class Permutation {
	public static void main(String[] args) {
		String s = "abc";
		char[] a = s.toCharArray();
		creatPermutation(a, 0);
	}
	public static void creatPermutation(char[] a, int refIndex)
	{
		if(refIndex==a.length-1)
		{
			System.out.println(new String(a));
			return;
		}
		for(int i = refIndex ; i < a.length ; i++)
		{
			swap(a, i, refIndex);
			creatPermutation(a, refIndex+1);
			swap(a, refIndex, i);
		}
	}
	public static void swap(char[] a , int index , int refIndex)
	{
		char temp = a[index];
		a[index] = a[refIndex];
		a[refIndex] = temp;
	}
}
