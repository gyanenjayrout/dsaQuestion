package OverlApping;

import java.util.Arrays;
import java.util.PriorityQueue;

public class MeetingRoomsII  {
	public static void main(String[] args) {
        int[][] intervals = {
            {0, 30},
            {5, 10},
            {15, 20}
        };

        int result = minMeetingRooms(intervals);
        System.out.println("Minimum number of meeting rooms: " + result);
    }

	private static int minMeetingRooms(int[][] intervals) {
		// TODO Auto-generated method stub
		
	   if(intervals.length==0) return 0;
	   
	   Arrays.sort(intervals , (a,b)->Integer.compare(a[0], b[0]));
	   
	   PriorityQueue<Integer> minheap = new PriorityQueue<>();
	   
	   minheap.add(intervals[0][1]);
	   
	   for(int i=1;i<intervals.length;i++)
	   {
		   if(intervals[i][0]>=minheap.peek())
		   {
			   minheap.poll();
		   }
		   
		   minheap.offer(intervals[i][0]);
	   }
		return minheap.size();
	}
}
/*
 * ✅ WHY Min-Heap?
You need to track end times of ongoing meetings.

A Min-Heap helps you always know the earliest meeting to end.

If the current meeting starts after or at the same time as the earliest end time → reuse that room.

Else → need a new room.

🧠 KEY IDEA:
Push end times into a min-heap, and remove them when a meeting room gets free.


 */
