package ARRAY_1_D;

import java.util.Arrays;
// LEETCODE PROBLEM NO : 1672
public class PROBLEM_NO_01 {
    public static void main(String [] args){
        int [][] accounts={{1,5},{7,3},{3,5}};
        System.out.println(max_wealth_approach_01(accounts));
        System.out.println(max_welath_approach_02(accounts));
        System.out.println(index_position(accounts));
        System.out.println(Arrays.toString(return_array(accounts)));
    }
    public static int max_wealth_approach_01(int[][]accounts ){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<accounts.length;i++){
            int rowsum=0;
            for(int j=0;j<accounts[i].length;j++){
                rowsum=rowsum+accounts[i][j];

            }
            if(rowsum>max){
                max=rowsum;
            }
        }
        return max;
    }


    public static int max_welath_approach_02(int[][] accounts){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<accounts.length;i++){
            int rowsum=0;
            for(int sum:accounts[i]){
                rowsum=rowsum+sum;
            }
            if(rowsum>max){
                max=rowsum;
            }
        }
        return max;
    }

    // what if they what to return its index position

    public static int index_position(int [][] accounts){
        int max=Integer.MIN_VALUE;
        int index=-1;
        for(int i=0;i< accounts.length;i++){
            int rowsum=0;
            for(int j=0;j<accounts[i].length;j++){
                rowsum=rowsum+accounts[i][j];
                if(rowsum>max){
                    max=rowsum;
                    index=i;
                }
            }
        }
        return index;
    }

    // what if they what to return the array it
    public static int [] return_array(int [][]accounts){
        int max=Integer.MIN_VALUE;
        int index=-1;
        for(int i=0;i<accounts.length;i++){
            int rowsum=0;
            for(int j=0;j<accounts[i].length;j++){
                rowsum=rowsum+accounts[i][j];
                if(rowsum>max){
                    max=rowsum;
                    index=i;
                }
            }
        }
        return accounts[index];
    }
}
