package TWO_POINTER;

import java.util.Stack;

public class PROBLEM_NO_27 {
    public static void main(String [] args){
        int [] height1={0,1,0,2,1,0,1,3,2,1,2,1};
        int []height2={4,2,0,3,2,5};
        System.out.println(waterHold_approach_01(height1));
        System.out.println(waterhold_approach_02(height2));
    }

    public static int waterHold_approach_01(int [] height){
        int left=0;
        int right= height.length-1;
        int leftmax=0;
        int rightmax=0;
        int result=0;
        while(left<right){
            if(height[left]<height[right]){
                if(height[left]>leftmax){
                    leftmax=height[left];
                }
                else{
                    result+=leftmax-height[left];
                }
                left++;
            }
            else{
                if(height[right]>rightmax){
                    rightmax=height[right];
                }
                else {
                    result+=rightmax-height[right];
                }
                right--;
            }
        }
        return result;
    }

    public static int waterhold_approach_02(int [] height){
        int leftMax=height[0];
        Stack<Integer> rightMax= new Stack<>();
        rightMax.push(height[height.length-1]);

        for(int i= height.length-2;i>=2;i--){
            int temp=Math.max(rightMax.peek(),height[i]);
            rightMax.push(temp);

        }
        int totalWater=0;
        for(int i=1;i< height.length-1; i++){
            int minimum=Math.min(rightMax.peek(),leftMax);
            int temp=minimum-height[i];
            totalWater+=Math.max(0,temp);

            rightMax.pop();
             leftMax=Math.max(leftMax,height[i]);
        }
        return totalWater;
    }
}
