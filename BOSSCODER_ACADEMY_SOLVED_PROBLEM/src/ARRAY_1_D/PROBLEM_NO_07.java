package ARRAY_1_D;

import java.util.ArrayList;
import java.util.List;

public class PROBLEM_NO_07 {
    public static void main(String [] args){
        int left=1;
        int right=22;
        int number=3;
//        System.out.println(Self_Dividing_Number(left, right));
//        System.out.println(Self_Divide_Number_approach_01(left,right));
//        System.out.println(Perfect_Number_approach_02(number));
//        System.out.println(Perfect_Number_Range_approach_03(left,right));
        System.out.println(Perfect_Number_approach_04(number));
    }
    public static List<Integer>Self_Dividing_Number(int left, int right){
        List <Integer> list= new ArrayList<>();
        for(int i=left;i<=right;i++){
            if(divisor(i)){
                list.add(i);
            }
        }
        return list;

    }
    private static boolean divisor(int num){
        while(num>0){
            int digit= num%10;
            if(digit==0 || num % digit !=0){
                return false;
            }
            num=num/10;
        }
        return true;
    }


    // what if they ask count total self divising number in the range

    public static int Self_Divide_Number_approach_01(int start, int end){
        int count=0;
        for(int i=start;i<=end;i++){
            if(divisor(i)){
                count++;
            }
        }
        return count;
    }

    // CHECK WHETHER THE GIVEN NUMBER IS PERFECT NUMBER OR NOT RETURN IT IN BOOLEAN
    public static boolean Perfect_Number_approach_02(int number ){
        int store=0;
        for(int i=1;i<number;i++){
            if(number%i==0){
                store=store+i;
            }
        }
        if(store==number){
            return true;
        }
        else{
            return false;
        }
    }

    // CHECK WHETHER GIVEN NUMBER IS PERFECT_NUMBER OR NOT IN THE PARTICULAR RANGE
    public static List<Integer>Perfect_Number_Range_approach_03(int start, int left){
        List <Integer> list= new ArrayList<>();
        for(int i=start;i<=left;i++){
            if(Perfect_Number(i)){
                list.add(i);

            }
        }
        return list;
    }
    private  static boolean Perfect_Number(int number){
        int store =0;
        for(int i=1;i<number;i++){
            if(number%i==0){
                store=store+i;
            }
        }
        if(store== number){
            return true;
        }
        else{
            return false;
        }

    }

    // PRINT THE FIRST 3 PERFECT NUMBER
    public static List<Integer>Perfect_Number_approach_04(int number){
        int count=0;
        int num=1;
        List <Integer>list= new ArrayList<>();
        while (count<number){
            if(Perfect_Number(num)){
                list.add(num);
                count++;
            }
            num++;

        }
        return list;

    }



}
