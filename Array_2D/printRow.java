package Array_2D;

import java.util.Arrays;

public class printRow {
public static void main(String[] args) {
	int[][] matrix = {
		    {1, 2, 3},
		    {4, 5, 6},
		    {7, 8, 9}
		};

		int[] row = matrix[1];  // This gives you {4, 5, 6}

		System.out.println(Arrays.toString(row)); // Output: [4, 5, 6]
}
}
