package SORTING;

import java.util.Arrays;

public class PROBLEM_N0_38 {
    public static void main(String [] args){
        int [] nums1={1, 2, 5, 4, 0};
        int [] nums2={2, 4, 5, 0, 1};

//        System.out.println(Sort_Equal_approach_01(nums1,nums2));
//        System.out.println(Sort_Equal_approach_02(nums1, nums2));
//        Merge_Sort_Inplace(nums1,0, nums1.length);
//        System.out.println(Arrays.toString(nums1));

        nums1=Merge_Sort(nums1);
        System.out.println(Arrays.toString(nums1));
    }

    public static boolean Sort_Equal_approach_01(int []a, int []b){
        if(a.length != b.length){
            return false;
        }
        return Arrays.equals(Insertion_Sort(a),Selection_Sort(b));
    }

    //don't use inbuild function arrays.equals use the for loop to compare and return it
    public static boolean Sort_Equal_approach_02(int []a, int []b){
        if(a.length != b.length){
            return false;
        }
        int [] SortedA=Insertion_Sort(a);
        int [] SortedB= Insertion_Sort(b);

        for(int i=0;i< SortedA.length;i++){
            if(SortedA[i] != SortedB[i]){
                return false;
            }
        }
        return true;
    }

    public static int [] Bubble_sort(int [] nums){
        int n= nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-1-i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        return nums;
    }

    public static int [] Selection_Sort(int []nums){
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            int mid_index=i;
            for(int j=i+1;j<n;j++){
                if(nums[j]<nums[mid_index]){
                    mid_index=j;
                }
            }
            int temp=nums[mid_index];
            nums[mid_index]=nums[i];
            nums[i]=temp;

        }
        return nums;
    }

    public static int [] Insertion_Sort(int []nums){

        for (int i=0;i<nums.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(nums[j-1]>nums[j]){
                    Swapp(nums,j,j-1);
                }
                else{
                    break;
                }
            }
        }
        return nums;
    }


//    public static int [] Merge_Sort(int [] nums){
//
//    }


    public static void Swapp(int []nums, int a , int b){
        int temp=nums[a];
        nums[a]= nums[b];
        nums[b]= temp;
    }


    public static void Merge_Sort_Inplace(int [] nums,int start,int end){
        if(end-start==1){
            return;
        }
        int mid = start+(end-start)/2;
        Merge_Sort_Inplace(nums,0,mid);
        Merge_Sort_Inplace(nums,mid,end);

        Merge_Sort_Inplace(nums,start,mid,end);
    }
    public static void Merge_Sort_Inplace(int [] nums, int start, int mid , int end ){
        int [] result= new int [end-start];
        int i=start;
        int j=mid;
        int k=0;
        while(i<mid && j<end ){
            if (nums[i]<nums[j]){
                result[k]=nums[i];
                i++;
            }
            else{
                nums[k]=nums[j];
                j++;
            }
            k++;
        }
        while(i<mid){
            result[k]=nums[i];
            i++;
            k++;
        }
        while(j<end){
            result[k]=nums[j];
            j++;
            k++;
        }
        for(int l=0;l< result.length;l++){
            nums[start+l]=result[l];
        }
    }

    public static int [] Merge_Sort(int []nums){
        if(nums.length==1){
            return nums;
        }
        int mid = nums.length/2;

        int []left_Part=Merge_Sort(Arrays.copyOfRange(nums,0,mid));
        int []right_Part=Merge_Sort(Arrays.copyOfRange(nums,mid,nums.length));

        return Merge(left_Part,right_Part);
    }
    public static int [] Merge(int []left,int []right){
        int []result= new int [left.length+ right.length];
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
            while(j< right.length){
                result[k]=right[j];
                j++;
                k++;
            }
            return result;
        }

    }

