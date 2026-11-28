package ARRAY_2_D;

public class PROBLEM_NO_10 {
    public static void main(String [] args){
        int[][] mat_1 = new int[][]{{1, 0, 0}, {0, 0, 1}, {1, 0, 0}};
        int[][] mat_2= new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}};
        //System.out.println(numSpecial(mat_1));
        System.out.println(numSpecial(mat_2));
    }
    public static int numSpecial(int [] [] nums){
        int count=0;
        for(int i=0;i<nums.length;i++) {
            for (int j = 0; j < nums[i].length; j++) {
                if (nums[i][j] == 1) {
                    boolean special = true;


                    //check by row wise
                    for (int k = 0; k < nums[i].length; k++) {
                        if (k != j && nums[i][k] == 1) {
                            special = false;
                            break;
                        }
                    }

                    // check by column wise
                    for (int k = 0; k < nums.length; k++) {
                        if (k != i && nums[k][j] == 1) {
                            special = false;
                            break;
                        }
                    }
                    if (special) {
                        count++;
                    }
                }
            }
        }
        return count;
    }
}
