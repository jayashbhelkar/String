package interviewPrograms;

public class FindMissingAlphabhet {
	public static void main(String[] args) {
		int[] a = {1, 2, 3,4,5, 6, 7, 8, 9, 23,24,11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 2, 3, 7};
		System.out.println(findAlpha(a));

	}
	public static char findAlpha(int[] a)
	{
		int sum = 0;
		a = removeDup(a);
		for (int i = 0; i < a.length; i++) {
			sum+=a[i];
		}
		int missNo = 351-sum;
		
		return (char)(missNo+64);
	}
	public static int[] removeDup(int[] a)
	{
		int[] freq = new int[a.length];
		int rep = 0;
		
		for (int i = 0; i < a.length; i++) {
			int ct = 0;
			if(freq[i]!=-1)
			{
				for (int j = i+1; j < a.length; j++) {
					if(a[i]==a[j])
					{
						ct++;
						rep++;
						freq[j]=-1;
					}
				}
				freq[i]= ct;
			}
		}
		int[] ans = new int[a.length-rep];
		for(int i = 0 , j = 0 ; i < a.length ; i++)
		{
			if(freq[i]!=-1)
			{
				ans[j++] = a[i];
			}
		}
		return ans;
	}
}
