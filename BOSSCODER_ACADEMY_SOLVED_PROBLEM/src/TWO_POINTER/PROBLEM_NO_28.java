package TWO_POINTER;

import java.util.ArrayList;
import java.util.Arrays;

public class PROBLEM_NO_28 {
    public static void main(String [] args){

        int [] nums1={2,7,11,15};
        int target1=9;
        System.out.println(Arrays.toString((sorted_Array(nums1,target1))));

        int []nums2={2,3,4};
        int targer2=6;
        System.out.println(Arrays.toString(sorted_Array(nums2,targer2)));

        int [] nums3={-1,0};
        int target3=-1;
        System.out.println(Arrays.toString(sorted_Array(nums3,target3)));

    }
    public static int[] sorted_Array(int [] nums,int target){
        int left=0;
        int right=nums.length-1;
        while(left<right){
            int sum=nums[left]+nums[right];
            if(sum==target){
                return new int [] {left+1,right+1};
            }
            else if(sum<target){
                left++;
            }
            else{
                right--;
            }
        }
        return new int []{};
    }
}
