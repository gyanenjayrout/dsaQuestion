package OverlApping;

import java.util.*;

public class MergeIntervals {
	
	public static void main(String[] args) {
	     int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
	     
	     int [][]merged =merge(intervals);
	     int[][] merged2 = merged(intervals);
	     
	     for(int [] interval:merged)
	     {
	    	 System.out.println(Arrays.toString(interval));
	     }
	     
	     
	}

	private static int [][] merged(int[][] intervals) {
		return intervals;
		// TODO Auto-generated method stub
		
	}

	private static int[][] merge(int[][] intervals) {
	    if (intervals.length <= 1) return intervals;

	    // Step 1: Sort by start time
	    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);

	    List<int[]> result = new ArrayList<>();
	    int[] current = intervals[0];

	    for (int i = 1; i < intervals.length; i++) {
	        int[] next = intervals[i];

	        if (next[0] <= current[1]) {
	            // Merge: overlapping
	            current[1] = Math.max(current[1], next[1]);
	        } else {
	            // No overlap, push current to result
	            result.add(current);
	            current = next;
	        }
	    }

	    // Add the last interval
	    result.add(current);

	    return result.toArray(new int[result.size()][]);
	}
}

/*
 * 📌 Explanation:
If you have:


int[][] intervals = {
    {1, 3},
    {2, 6},
    {8, 10}
};
Then:

Code	                 What it Means	               Value
intervals[0]	       First row (int[])	          {1, 3}
intervals[0][0]	       First row, 1st col	            1
intervals[0][1]	       First row, 2nd col          	3
 

📌 Explanation:

result is a List<int[]> — for example, after merging intervals.

.toArray(new int[result.size()][]) converts the list into a 2D array (int[][]).
🔍 Why do we need new int[result.size()][]?

This helps Java know what type of array it should create.

    result.size() → number of rows.

    [] → each row is an int[] (like {1, 3}).
*/