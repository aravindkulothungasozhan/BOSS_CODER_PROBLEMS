package TWO_POINTER;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;



public class PROBLEM_NO_30 {
    public static void main(String [] args){
        int []nums={1,2,3,4,5};
        int k=4;
        int x=3;
        System.out.println(Arrays.toString(Answer(nums,k,x)));

    }
    public static int []Answer(int []arr,int k, int x){
        List<Integer> result= new ArrayList<>();
        int []answer=new int [k];
        int []nums=new int [arr.length];
        int []value=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            value[i] =Math.abs(nums[i]-x);
            nums[i]=value[i];
        }

        for(int i=0;i<k;i++){
            answer[i]=nums[i];
        }
        return nums;
    }
}
