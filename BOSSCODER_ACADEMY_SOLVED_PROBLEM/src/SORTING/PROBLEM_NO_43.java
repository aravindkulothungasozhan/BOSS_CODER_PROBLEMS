package SORTING;

import java.util.Arrays;
import java.util.PriorityQueue;

public class PROBLEM_NO_43 {
    public static void main(String [] args){
        int [][]points={{3,3},{5,-1},{-2,4}};
        int k1=2;

        int [][]result=heap(points,k1);
        System.out.println(Arrays.deepToString(result));
    }

    public static int[][]heap(int [][]nums,int k){
        PriorityQueue<int []>maxheap= new PriorityQueue<>((a,b)->Integer.compare(b[0]*b[0]+b[1]*b[1],a[0]*a[0]+a[1]*a[1]));

        for(int []arr:nums){
            maxheap.add(arr);
            if(maxheap.size()>k){
                maxheap.poll();
            }
        }
        int [][]result= new int[k][];
        for(int i=0;i<k;i++){
            result[i]=maxheap.poll();
        }
        return result;
    }
}
