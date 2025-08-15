package stringMethods;

public class SortString {
	public static void main(String[] args) {
		String s ="jihgfedcba";
		System.out.println(s);
		System.out.println(sortString(s));
	}
	public static String sortString(String s)
	{
		byte[] ar = s.getBytes();
		
		bubbleSort(ar);
		String ans = new String(ar);
		return ans;
	}
	public static void bubbleSort(byte[] a)
	{
		for (int i = 0; i < a.length-1; i++) {
			for (int j = 0; j < a.length-1-i; j++) {
				if (a[j]>a[j+1]) {
					byte temp = a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
	}
}
