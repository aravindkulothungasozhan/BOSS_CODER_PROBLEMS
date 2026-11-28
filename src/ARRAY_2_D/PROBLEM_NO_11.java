package ARRAY_2_D;

import java.util.Arrays;

public class PROBLEM_NO_11 {
    public static void main(String [] args){
        int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}};
        System.out.println(Arrays.deepToString(transpose(matrix)));
    }
    public static int [][] transpose(int [][] nums){
        int row=nums.length;
        int column=nums[0].length;

        int [] [] result = new int [column][row];
        for(int i=0;i<row;i++){
            for(int j=0;j<column;j++){
                result[j][i]=nums[i][j];
            }
        }
        return result;
    }
}
