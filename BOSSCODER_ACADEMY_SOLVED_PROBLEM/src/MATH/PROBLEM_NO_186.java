package MATH;

public class PROBLEM_NO_186 {
    public static void main(String [] args){
        int [] nums_1={2,5,6,9,10};
        int [] nums_2={7,5,6,8,3};
        int [] nums_3={3,3};
        PROBLEM_NO_186 obj=new PROBLEM_NO_186();

        System.out.println(obj.findGCD_Approach_01(nums_1));
    }
    public int findGCD_Approach_01(int [] nums){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int num:nums){
            if(num>max){
                max=num;
            }
            if(num<min){
                min=num;
            }
        }
        return gcd(min,max);
    }
    public static int gcd(int max, int min){
        while(max!=0){
            int temp=max;
            max=max%min;
            min=temp;
        }
        return min;
    }

//   public int findGCD_Approach_02(int []nums){
//
//   }
}


