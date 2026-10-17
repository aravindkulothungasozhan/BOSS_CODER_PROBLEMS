package ARRAY_1_D;

import java.util.Arrays;

// LEETCODE PROBLEM NO: 1351
public class PROBLEM_NO_03 {
    public static void main(String[] args) {
        int[][] grid = {{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1, -1, -2, -3}};
        System.out.println(Count_Negative_approach_01(grid));
        System.out.println(Count_Negative_approach_02(grid));
        System.out.println(Count_Negative_approach_03(grid));
        System.out.println(Arrays.toString(result_array_01(grid)));
        System.out.println(Arrays.deepToString(result_array_02(grid)));
    }

    public static int Count_Negative_approach_01(int[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] < 0) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int Count_Negative_approach_02(int[][] grid) {
        int count = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int sum : grid[i]) {
                if (sum < 0) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int Count_Negative_approach_03(int [][]grid){
         int m=grid.length;
         int n=grid[0].length;

         int count=0;
         int row=m-1;
         int col=0;
         while(row>=0 && col<n){
             if(grid[row][col]<0){
                 count=count+(n-col);
                 row--;
             }
             else{
                 col++;
             }
         }
         return count;
    }

    // what if they what to return total negative values in the particular array
    //int [][] grid={{4,3,2,-1},{3,2,1,-1},{1,1,-1,-2},{-1,-1,-2,-3}}; Answer: [1,1,2,4]

    public static int[] result_array_01(int[][] grid) {
        int[] result = new int[grid.length];
        for (int i = 0; i < grid.length; i++) {
            int count = 0;
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] < 0) {
                    count++;
                }
            }
            result[i] = count;
        }
        return result;
    }

    // what if they want to return the 2d array with negative values
    //int [][] grid={{4,3,2,-1},{3,2,1,-1},{1,1,-1,-2},{-1,-1,-2,-3}}; Answer: [[-1],[-1],[-1,-2],[-1,-1,-2,-3]]

    public static int[][] result_array_02(int [][]grid){
        int [][] result=new int [grid.length][];
        for(int i=0;i< grid.length;i++){
            //count total negative in the row
            int count=0;
            for(int j=0;j< grid[i].length;j++){
                if(grid[i][j]<0){
                    count++;
                }
            }
            // update negative in the row
            result[i]=new int[count];

            int k=0;
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]<0){
                    result[i][k]=grid[i][j];
                    k++;
                }
            }
        }
        return result;
    }


}
