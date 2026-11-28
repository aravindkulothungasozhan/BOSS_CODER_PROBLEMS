package ARRAY_1_D;

import java.util.Arrays;

public class PROBLEM_NO_08 {
    public static void main(String [] args){
        int []arr = {2, 4, 1, 3, 5};
        System.out.println(inversionCount(arr));
        //System.out.println(inversionCount_MergeSort(arr));

    }

    //Brute-Force Approach
    public static int inversionCount(int [] nums){
        int count=0;
        for(int i=0;i<nums.length-1;i++){
            for(int j=i;j< nums.length;j++){
                if(nums[i]>nums[j]){
                    count++;
                }
            }
        }
        return count;
    }

    //MergeSort is the best way to solve problem
//    public static int inversionCount_MergeSort(int [] nums,int start,int end) {
//        if(end-start<=1){
//            return 0;
//        }
//        int count=0
//        int mid=start(end-start)/2;
//        count+=inversionCount_MergeSort(nums, start, mid);
//        count+=inversionCount_MergeSort(nums,mid,end);
//
//
//    }

}
