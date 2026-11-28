package ARRAY_1_D;

import java.util.Arrays;

public class PROBLEM_NO_05 {
    public static void main(String[] args) {
        int[] nums1 = {1};
        int[] nums2 = {2, 3};
        System.out.println(Median_array(nums1, nums2));
        System.out.println(Arrays.toString(merge_array(nums1,nums2)));
        System.out.println(Arrays.toString(reverse_result_approach(nums1,nums2)));
       // System.out.println(Arrays.toString(result_descending_order(nums1,nums2)));
        System.out.println(Arrays.toString(reversed_array(reverse_result_approach(nums1,nums2))));
    }

    public static double Median_array(int[] nums1, int[] nums2) {

        int k = 0;
        int i = 0;
        int j = 0;
        int[] result = new int[nums1.length + nums2.length];
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] < nums2[j]) {
                result[k] = nums1[i];
                i++;

            } else {
                result[k] = nums2[j];
                j++;

            }
            k++;
        }
        while (i < nums1.length) {
            result[k] = nums1[i];
            i++;
            k++;
        }
        while (j < nums2.length) {
            result[k] = nums2[j];
            j++;
            k++;

        }

        return Median_01(result);

    }

    public static double Median_01(int[] result) {
        int store = 0;
        double median;
        int length = result.length;
        for (int i = 0; i < result.length; i++) {
            store = store + result[i];
        }

         median = (double) (store / result.length);
        return median;
    }

    public static double Median_02(int[] result) {
        double median;
        if (result.length % 2 == 0) {
            int mid= result.length/2;
            int answer=result[mid]+result[mid-1];
            median=(double)(answer/ 2);

        } else {
            median=result[result.length/2];


        }
        return median;
    }
    public static int[] reversed_array(int [] array){
        int [] reverse= new int [array.length];
        int k=0;
        for(int i=array.length-1;i>=0;i--){
            reverse[k]=array[i];
            k++;
        }
        return reverse;
    }

    // merge two array and store in new array in sorted order
    public static int [] merge_array(int []nums1, int []nums2){
        int i=0,j=0,k=0;
        int[] result=new int[nums1.length+nums2.length];
        while(i<nums1.length && j<nums2.length) {
            if (nums1[i] < nums2[j]) {
                result[k] = nums1[i];
                i++;
            } else {
                result[k] = nums2[j];
                j++;

            }
            k++;
        }
            while(i<nums1.length){
                result[k]=nums1[i];
                i++;
                k++;
            }
            while(j<nums2.length){
                result[k]=nums2[j];
                j++;
                k++;
            }
            return result;
        }

        //store values in reverse order in new array

       public static int[] reverse_result_approach(int []nums1,int[] nums2){
        int i=nums1.length-1;
        int j=nums2.length-1;

        int []result=new int[nums1.length+nums2.length];
        int k= result.length-1;
        while(i>=0 && j>=0) {
            if (nums1[i] > nums2[j]) {
                result[k] = nums1[i];
                i--;
            } else {
                result[k] = nums2[j];
                j--;
            }
            k--;

        }
        while(i>=0){
            result[k]=nums1[i];
            i--;
            k--;
        }
        while(j>=0){
            result[k]= nums2[j];
            j--;
            k--;
        }
        return result;
       }
//       public static int [] sortDescending(int [] nums1){
//           // learn sorting and code here
//
//
//       }
//       // store values in new array with descending order
//    public static int[] result_descending_order(int []nums1,int []nums2){
//        nums1=nums1.clone();
//        nums2=nums2.clone();
//        sortDescending(nums1);
//        sortDescending(nums2);
//        int i=0,j=0,k=0;
//        int [] result= new int [nums1.length+ nums2.length];
//        while(i<nums1.length && j<nums2.length) {
//            if (nums1[i] < nums2[j]) {
//                result[k] = nums2[j];
//                j++;
//            } else {
//                result[k] = nums1[i];
//                i++;
//            }
//            k++;
//        }
//        while(j<nums2.length){
//            result[k]=nums2[j];
//            j++;
//            k++;
//
//        }
//        while (i<nums1.length){
//            result[k]=nums1[i];
//            i++;
//            k++;
//        }
//        return result;



    }











