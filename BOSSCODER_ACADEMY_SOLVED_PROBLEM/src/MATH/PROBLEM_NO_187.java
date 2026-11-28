package MATH;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PROBLEM_NO_187 {
    public static void main(String [] args){
        int left=1;
        int right=22;
        PROBLEM_NO_187 obj=new PROBLEM_NO_187();

        System.out.println(obj.SelfDividingNumber(left,right));
    }
    public List<Integer> SelfDividingNumber(int left,int right){
        List<Integer>list=new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(selfdivide(i)){
                list.add(i);
            }
        }
        return list;
    }
    private boolean selfdivide(int nums){
        int n=nums;
        while(n>0){
            int digit=n%10;
            if(digit==0||nums%digit!=0){
                return false;
            }
            n=n/10;

        }
        return true;
    }
}
