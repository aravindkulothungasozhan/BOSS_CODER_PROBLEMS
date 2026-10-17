package SORTING;

import java.util.Arrays;
import java.util.PriorityQueue;

public class PROBLEM_NO_41 {
    public static void main(String [] args){
        int [] nums1={3,2,3,1,2,4,5,5,6};
        int k1=4;
        nums1=Merge_Sort(nums1);
        System.out.println(nums1[nums1.length-k1]);

        System.out.println(Kth_Largest_element_Array(nums1,k1));

    }
    public static int[] Merge_Sort(int []nums){
        if(nums.length==1){
            return nums;
        }
        int mid= nums.length/2;
        int [] left_part=Merge_Sort(Arrays.copyOfRange(nums,0,mid));
        int [] right_part=Merge_Sort(Arrays.copyOfRange(nums,mid,nums.length));

        return merge(left_part,right_part);
    }
    public static int [] merge(int []left, int []right){
        int [] result= new int [left.length+ right.length];
        int i=0,j=0,k=0;
        while(i< left.length && j< right.length) {
            if (left[i] < right[j]) {
                result[k] = left[i];
                i++;
            } else {
                result[k] = right[j];
                j++;
            }
            k++;
        }
        while(i< left.length){
            result[k]=left[i];
            i++;
            k++;
        }
        while (j< right.length){
            result[k]=right[j];
            j++;
            k++;
        }
        return result;
    }

    // it is the best approach to solve the sorting created new array and transfer back to it when sorting complete
    public static void Merge_Inplace(int [] nums,int start,int end){
        if(end-start==1){
            return;
        }
        int mid = start+(end-start)/2;
        Merge_Inplace(nums,start,mid);
        Merge_Inplace(nums,mid,end);

        Merge_Inplace(nums,start,mid,end);
    }
    public static void  Merge_Inplace(int [] nums, int start, int mid ,int end ) {
        int[] result = new int[end - start];
        int i = start;
        int j = mid;
        int k = 0;
        while (i < mid && j < end) {
            if (nums[i] < nums[j]) {
                result[k] = nums[i];
                i++;
            } else {
                result[k] = nums[j];
                j++;
            }
            k++;
        }
        while (i < mid) {
            result[k] = nums[i];
            i++;
            k++;
        }
        while (j < end) {
            result[k] = nums[j];
            j++;
            k++;
        }
        for (int l = 0; l < result.length; l++) {
            nums[start + l] = result[l];
        }
    }

    public static int Kth_Largest_element_Array(int []nums,int k){
        PriorityQueue<Integer>result=new PriorityQueue<>();
        for(int i=0;i<nums.length;i++){
            result.add(nums[i]);
            if(result.size()>k){
                result.poll();
            }
        }
        return result.peek();
    }

}
