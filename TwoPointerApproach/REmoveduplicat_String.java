package TwoPointerApproach;

public class REmoveduplicat_String {
	
	public static void main(String[] args) {
		String str = "abbbccddd";
		String removeDuplicate = removeDuplicate(str);
		
		System.out.println(removeDuplicate);
		
	}
	
	public static String removeDuplicate(String s) {
		
		  if (s.length() == 0) return s; // Edge case: Empty string
		StringBuilder str = new StringBuilder();
		str.append( s.charAt(0));
		
		for(int i=1;i<s.length();i++)
		{
			if(s.charAt(i)!=s.charAt(i-1))
			{
				str.append(s.charAt(i));
			}
		}
		
		return str.toString();
	
	}

}
