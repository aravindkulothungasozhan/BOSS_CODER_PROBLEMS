package SORTING;

import java.util.Arrays;

public class PROBLEM_NO_39 {
    public static void main(String [] agrs){
        int [] nums={3,6,9,10,2,5,8,1,4,7};
//        System.out.println(Arrays.toString(Bubble_Sort_approach_01(nums)));
//        System.out.println(Arrays.toString(Bubble_Sort_approach_02(nums)));
//        System.out.println((Arrays.toString(Selection_Sort_approach_03(nums))));
//        System.out.println(Arrays.toString(Reverse_array_approach_04(nums)));
        System.out.println(Arrays.toString(Insertion_Sort_approach_05(nums)));

    }
    // when compare to approach_02 and approach_01 is good
    public static int []Bubble_Sort_approach_01(int []nums){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(nums[j]>nums[j+1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }

    // this approach is not good because it iterate the entire array for n times
    public static int []Bubble_Sort_approach_02(int [] nums){
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=1;j<i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        return nums;
    }

    public static int []Selection_Sort_approach_03(int []nums){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            int mid_index=i;
            for(int j=i+1;j<n;j++) {
                if (nums[j] < nums[mid_index]) {
                    mid_index = j;
                }
            }
                int temp=nums[mid_index];
                nums[mid_index]=nums[i];
                nums[i]=temp;

            }
        return nums;
        }

        // Problem_01 after sorting arrange the array in reverse order

    public static int[] Reverse_array_approach_04(int [] nums){
        Bubble_Sort_approach_02(nums);
        int n= nums.length;
        for(int i=0;i<n;i++){
            for(int j=0;j<n-1-i;j++){
                int temp=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=temp;
            }
        }
        return nums;
    }

    public static int [] Insertion_Sort_approach_05(int [] nums){
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(nums[j-1]>nums[j]){
                    int temp=nums[j-1];
                    nums[j-1]=nums[j];
                    nums[j]=temp;
                }
                else{
                    break;
                }
            }
        }
        return nums;
    }


    }


