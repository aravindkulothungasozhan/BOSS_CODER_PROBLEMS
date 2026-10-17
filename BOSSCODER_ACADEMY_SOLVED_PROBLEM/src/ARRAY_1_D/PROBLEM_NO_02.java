package ARRAY_1_D;
import java.util.Arrays;
import java.util.HashMap;

public class PROBLEM_NO_02 {
    public static void main(String [] args){
        int [] nums={2,7,11,15};
        int target=9;
        System.out.println(Arrays.toString(result_array_approach_01(nums,target)));
        System.out.println(Arrays.toString(result_array_approach_02(nums, target)));

    }
    public static int [] result_array_approach_01(int [] nums,int target){
        for(int i=0;i<nums.length;i++){
            for(int j=1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{};
    }

    public static int [] result_array_approach_02(int []nums, int target){
        HashMap<Integer,Integer>map= new HashMap();
        for(int i=0;i<nums.length;i++){
            int complement=target-nums[i];
            if(map.containsKey(complement)){
                return new int [] {map.get(complement),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{};
    }

}
