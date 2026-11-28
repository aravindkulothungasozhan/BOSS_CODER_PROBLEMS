package SORTING;

public class PROBLEM_NO_44 {
    public static void main(String [] args){
        int [] nums1={4,3,2,1,0};
        int [] nums2={1,0,2,3,4};

        System.out.println(Max_Chunks(nums1));
        System.out.println(Max_Chunks(nums2));

    }
    public static int Max_Chunks(int [] nums){
        int count=0;
        int max=Integer.MIN_VALUE;
        for (int i = 0; i < nums.length ; i++) {
            max=Math.max(max,nums[i]);
            if(max==i){
                count++;
            }
        }
        return count;
    }
}
