package MATH;

import java.util.HashMap;
import java.util.Map;

public class PROBLEM_NO_188 {
    public static void main(String [] args){
        int []nums_1 = {1,2,3,1,1,3};
        int []nums_2={1,1,1,1};
        int [] nums_3={1,2,3};
        PROBLEM_NO_188 obj=new PROBLEM_NO_188();

        System.out.println(obj.NumIdentialPair_Approach_01(nums_1));
        System.out.println(obj.NumIdentialPair_Approach_02(nums_1));
    }
    public int NumIdentialPair_Approach_01(int [] nums){
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j< nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
        }
        return count;
    }
    public int NumIdentialPair_Approach_02(int [] nums){
        int count=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            int pair= map.getOrDefault(num,0);
            count=count+pair;
            map.put(num,pair+1);
        }
        return count;
    }
}
