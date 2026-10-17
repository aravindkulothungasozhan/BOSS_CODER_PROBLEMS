package SORTING;
import java.util.*;

public class PROBLEM_NO_42 {
    public static void main(String [] args){
        int []nums={5,4,3,2,1};
        int [] arr={1, 5, 2, 2, 2, 5, 4};
        int k=3;
        int [] nums1={1, 10, 5, 2};
//        System.out.println(Absoulte_Difference_Two_Element(nums));
//        System.out.println(Pair_With_Target_Difference(arr,k));
//        System.out.println(Arrays.toString(Remove_Duplicate_In_Array_Approach_HashSet(arr)));
//        System.out.println(Arrays.toString(Remove_Duplicate_In_Array_Approach_TwoPointer(arr)));
//        System.out.println(Maximize_Adjacent_Difference_After_One_Swap(nums1));
//          nums=Merge_Sort_InBuild_Approach_01(nums);
//          System.out.println(Arrays.toString(nums));

        Merge_Sort_Inplace_Approach_02(nums,0, nums.length);
        System.out.println(Arrays.toString(nums));

    }
    public static int [] Insertion_Sort(int []nums){
        for(int i=0;i<nums.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(nums[j-1]>nums[j]){
                    int temp=nums[j];
                    nums[j]=nums[j-1];
                    nums[j-1]=temp;
                }
                else{
                    break;
                }
            }
        }
        return nums;
    }

    public static int []Merge_Sort_InBuild_Approach_01(int [] nums){
        if(nums.length==1){
            return nums;
        }

        int mid= nums.length/2;

        int []left_Part= Merge_Sort_InBuild_Approach_01(Arrays.copyOfRange(nums,0,mid));
        int []right_Part=Merge_Sort_InBuild_Approach_01(Arrays.copyOfRange(nums,mid,nums.length));

        return merge(left_Part,right_Part);
    }
    public static int []merge(int []start,int []end ){
        int []result= new int [start.length + end.length];
        int i=0,j=0,k=0;
        while(i<start.length && j<end.length){
            if(start[i]<end[j]){
                result[k]=start[i];
                i++;
            }
            else{
                result[k]=end[j];
                j++;
            }
            k++;
        }
        while(i< start.length){
            result[k]=start[i];
            i++;
            k++;
        }
        while(j< end.length){
            result[k]=end[j];
            j++;
            k++;

        }
        return result;
    }

    public static void Merge_Sort_Inplace_Approach_02(int [] nums,int start,int end){
        if(end-start==1){
            return;
        }
        int mid=start+(end-start)/2;
        Merge_Sort_Inplace_Approach_02(nums,start,mid);
        Merge_Sort_Inplace_Approach_02(nums,mid,end);

        Merge_Sort_Inplace_Approach_02(nums,start,mid,end);
    }
    public static void Merge_Sort_Inplace_Approach_02(int []nums,int start,int mid,int end){
        int []result= new int [end-start];
        int i=start;
        int j=mid;
        int k=0;

        while(i<mid && j<end){
            if(nums[i]<nums[j]){
                result[k]=nums[i];
                i++;
            }
            else{
                result[k]=nums[j];
                j++;
            }
            k++;
        }
        while (i<mid){
            result[k]=nums[i];
            i++;
            k++;
        }
        while(j<end){
            result[k]=nums[j];
            j++;
            k++;
        }
        for(int x=0;x< result.length;x++){
            nums[start+x]=result[x];
        }
    }
    public static List<List<Integer>>Absoulte_Difference_Two_Element(int []nums){
        Insertion_Sort(nums);
        int min=Integer.MAX_VALUE;
        for(int i=0;i< nums.length-1;i++){
            min=Math.min(min,nums[i+1]-nums[i]);
        }

        List<List<Integer>>result= new ArrayList<>();
        for(int i=0;i< nums.length-1;i++){
            if(nums[i+1]-nums[i]==min){
                result.add(Arrays.asList(nums[i],nums[i+1]));
            }
        }
        return result;
    }


    public static List<List<Integer>> Pair_With_Target_Difference(int [] nums,int k){
        nums=Remove_Duplicate_In_Array_Approach_HashSet(nums);
        List<List<Integer>>Result= new ArrayList<>();
        for(int i=0;i<nums.length-1;i++) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[j] - nums[i] == k) {
                    Result.add(Arrays.asList(nums[i], nums[j]));
                }
            }
        }
        return Result;
    }
    public static int [] Remove_Duplicate_In_Array_Approach_HashSet(int [] nums){
        Set<Integer> list= new HashSet<>();
        for(int arr:nums){
            list.add(arr);
        }
        int [] result= new int[list.size()];
        int k=0;
        for(int num:list){
            result[k++]=num;
        }
        return result;
    }




    public static int [] Remove_Duplicate_In_Array_Approach_TwoPointer(int []nums) {
    if(nums.length==0){
        return new int[0];
    }
    Insertion_Sort(nums);
    ArrayList<Integer> list= new ArrayList<>();
    list.add(nums[0]);
    int unique=0;
    for(int i=1;i<nums.length;i++){
        if(nums[unique] != nums[i]){
            list.add(nums[i]);
            unique=i;
        }
    }
    int [] result= new int[list.size()];
    for(int i=0;i<list.size();i++){
        result[i]=list.get(i);
    }
    return result;

    }


    public static int Maximize_Adjacent_Difference_After_One_Swap(int [] nums){
        //Insertion_Sort(nums);
        int max=Integer.MIN_VALUE;

            for(int j=1;j< nums.length;j++){
                 max=Math.max(max,nums[j]-nums[j-1]);
            }

        return max;

    }



}
