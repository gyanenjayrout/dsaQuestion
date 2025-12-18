package String;
import java.util.*;
public class mostCommonWord {
	public static void main(String[] args) {
		String paragraph = "Bob hit a ball, the hit BALL flew far after it was hit.";
		String [] banned = {"hit"};
		
		String mostCommonWord = mostCommonWord(paragraph,banned);
		
		System.out.println(mostCommonWord);
		
		
		
	}
	
	public static String mostCommonWord(String paragraph, String[] banned) {
		String words []  = paragraph.toLowerCase().split("\\W+");
		
		//**: The `\\W+` splits the string by any non-word characters such as spaces, commas, and exclamation marks. 
		Map<String , Integer> wrdcount =  new HashMap<>();
		
		
		Set<String > bannaedSet =  new HashSet<>(Arrays.asList(banned));
		
		int maxcount  =0;
		String cmmword = "";
		for(String word : words)
		{
			if( !bannaedSet.contains(word))
			{
				int count  = wrdcount.getOrDefault(word, 0)+1;
				
				wrdcount.put(word, count);
				
				if(count> maxcount)
				{
					maxcount = count;
					cmmword = word;
				}
			}
		}
		
		
		return cmmword;
		
		
		
	}
	/*
	public static String mostCommonWord(String paragraph, String[] banned) {
		
		
		String [] words = paragraph.toLowerCase().replaceAll("[^a-zA-Z ]", " ").split("\\s+");
		
		Set<String > bannedset   =  new HashSet<>(Arrays.asList(banned));
		
		HashMap<String, Integer> wrdcont = new HashMap<>();
		
		for(String word: words)
		{
			if(!bannedset.contains(word))
			{
				wrdcont.put(word, wrdcont.getOrDefault(word, 0)+1);
			}
		}
		
		int maxcount = 0;
		String cmmonword = "";
		
		for(Map.Entry<String, Integer> entry :  wrdcont.entrySet())
		{
			if(entry.getValue()>maxcount)
			{
				maxcount = entry.getValue();
				cmmonword = entry.getKey();
			}
		}
		return cmmonword;
	}
	*/

}
