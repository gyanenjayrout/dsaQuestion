package TwoPointerApproach;
import java.util.*;

public class Trapping_RainWater {

    public static void main(String[] args) {
//       Scanner sc = new Scanner(System.in);
//       
//       int T = sc.nextInt();  // Number of test cases
//       while (T-- > 0) {
//           int B = sc.nextInt();  // Number of buildings
//           int[] heights = new int[B];
//           
//           for (int i = 0; i < B; i++) {
//               heights[i] = sc.nextInt();
//           }
//           
//           System.out.println(trapRainWater(heights));
//       }
//       sc.close();
    	
    	int [] arr = {0,1,0,2,1,0,1,3,2,1,2,1};
    	
    	long height = trapRainWater(arr);
    	
    	System.out.println(height);
   }

   public static long trapRainWater(int[] heights) {
       int [] leftbar = new int[heights.length];
      int maxwater =0;
       int []rightbar = new int[heights.length];
       int n = heights.length;
       leftbar[0] = heights[0];
       
       rightbar[n-1] = heights[n-1];
       
       for(int i=1;i<heights.length;i++)
       {
    	   leftbar[i] = Math.max(leftbar[i-1], heights[i]);
       }
       
       for(int i=n-2;i>=0;i--)
       {
    	   rightbar[i] = Math.max(rightbar[i+1], heights[i]);
       }
       
       
       for(int i=0;i<heights.length;i++)
       {
    	   maxwater = maxwater+Math.min(leftbar[i], rightbar[i])-heights[i];
       }
       return maxwater;
   }
}
/*2
3
4 2 1
6
1 1 5 4 3 2
 */
