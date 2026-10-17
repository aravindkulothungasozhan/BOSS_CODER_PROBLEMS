package TWO_POINTER;

public class PROBLEM_NO_26 {
    public static void main(String [] args){
        int [] height1={1,8,6,2,5,4,8,3,7};
        int [] height2={1,1};

        System.out.println(Max_Water_Hold(height1));
        System.out.println(Max_Water_Hold(height2));
    }
    public static int Max_Water_Hold(int [] height){
        int left=0;
        int right = height.length-1;
        int waterhold=0;
        while(left<right){
            int currentSum=Math.min(height[left],height[right])*(right-left);
            waterhold=Math.max(waterhold,currentSum);
            if(height[left]<height[right]) left++;
            else right--;
        }
        return waterhold;
    }
}
