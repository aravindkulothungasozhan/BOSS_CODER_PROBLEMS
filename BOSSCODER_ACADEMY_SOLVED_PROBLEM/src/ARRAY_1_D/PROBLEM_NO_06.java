package ARRAY_1_D;

import java.util.ArrayList;
import java.util.Collections;

public class PROBLEM_NO_06 {
    public static void main(String [] args){
        int [] nums={12,5,7,23};
        int a=6;
        int b=20;
        System.out.println(GCD_approach_01(nums));
        System.out.println(GCD_approach_02(nums));
        System.out.println(LCM_approach_01(nums));
        System.out.println(LCM_approach_02(a,b));
        System.out.println(LCM_approach_03(a,b));



    }
    public static int GCD_approach_01(int []nums){
        if (Max_array(nums) == Min_array(nums)) {
            return Max_array(nums);
        }
        ArrayList<Integer> list1= new ArrayList<>();
        for(int i=1;i<=Max_array(nums);i++){
            if(Max_array(nums)%i==0){
                list1.add(i);
            }
        }
        ArrayList<Integer> list2= new ArrayList<>();
        for(int i=1;i<=Min_array(nums);i++){
            if(Min_array(nums)%i==0){
                list2.add(i);
            }
        }
        list1.retainAll(list2);
        int Final_GCD= Collections.max(list1);
        return Final_GCD;
    }
    public static int Max_array(int [] nums){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>max){
                max=nums[i];
            }
        }
        return max;
    }
    public static int Min_array(int [] nums){
        int min=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<min){
                min=nums[i];
            }
        }
        return min;
    }

    public static int GCD_approach_02(int [] nums){
        // best approach for find the min and max in the array
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int arr:nums){
            if(arr>max){
                max=arr;
            }
            if(arr<min){
                min=arr;
            }
        }
        int result=Euclidean_algo(min,max);
        return result;
    }
    // Using Elclidean algorithm for finding gcd
    public static int gcdOfTwo(int a, int b){
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static int Euclidean_algo(int min, int max){
        while (max != 0) {
            int temp = max;
            max = min % max;
            min = temp;
        }
        return min;
    }

    // find the LCM of an array
    public static int LCM_approach_01(int []nums){
        int result=nums[0];
        for(int i=1;i<nums.length;i++){
            result=Find_LCM(result,nums[i]);

        }
        return result;
    }
    public static int Find_LCM(int a, int b){
        return a*b/gcd(a,b);
    }
    public static int gcd(int a, int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }

    public static int LCM_approach_02(int a, int b){
        ArrayList<Integer> list1= new ArrayList<>();
        for(int i=1;i<=b;i++){
            int mul1=i*a;
            list1.add(mul1);
        }
        ArrayList<Integer>list2= new ArrayList<>();
        for(int i=1;i<=a;i++){
            int mul2=i*b;
            list2.add(mul2);
        }
        list1.retainAll(list2);
        int final_lcm=Collections.min(list1);
        return final_lcm;

    }


        public static int LCM_approach_03(int a, int b) {
            return a / G_C_D(a, b) * b;
        }

        public static int G_C_D(int a, int b) {
            return b == 0 ? a : G_C_D(b, a % b);
        }

    }




