package ARRAY_1_D;

public class PROBLEM_NO_09 {
    public static void main(String [] args){
        int[] nums = new int[]{1, 3, 2, 3, 1};
        System.out.println(ReversePair_01(nums));
        System.out.println(ReversePair_02(nums));
    }

    private static int ReversePair_02(int [] nums){
        return MergeSort(nums,0,nums.length);
    }

    public  static int MergeSort(int[] nums, int start, int end) {
        if(end-start<=1){
            return 0;
        }
        int mid=start+(end-start)/2;
        int count=0;
         count+=MergeSort(nums,start,mid);
         count+=MergeSort(nums,mid, end);

         int p=mid;
         for(int i=start;i<mid;i++){
             while(p<end && (long)nums[i]>nums[p]*2L){
                 p++;
             }
             count+=p-mid;
         }

         MergesortInplace(nums,start,mid,end);
         return count;
    }

    private static void MergesortInplace(int[] nums, int start, int mid, int end) {
        int [] mix= new int[end-start];
        int k=0;
        int i=start;
        int j=mid;

        while(i<mid && j<end){
            if(nums[i]<nums[j]){
                mix[k]=nums[i];
                i++;

            }
            else{
                mix[k]=nums[j];
                j++;
            }
            k++;

        }
        while(i<mid){
            mix[k]=nums[i];
            k++;
            i++;
        }
        while(j<end){
            mix[k]=nums[j];
            j++;
            k++;
        }
        for(int l=0;l<mix.length;l++){
            nums[start+l]=mix[l];
        }
    }









    private static int  ReversePair_01(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j< nums.length;j++){
                if(nums[i]>2*nums[j]){
                    count++;
                }
            }
        }
        return count;
    }


}
