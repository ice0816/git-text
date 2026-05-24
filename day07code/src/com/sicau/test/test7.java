package com.sicau.test;

public class test7 {
    public static void main(String[] args){
        int [] arr = {1,2,3,4,5,6,7,8,9};
        int[] arr2 = copyRange(arr,1,5);
        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }
    }
    public static int[] copyRange(int[] arr,int from,int to){
        int length = to - from;
        int[] arr1 = new int[length] ;
        int j = 0;
        for(int i = from;i < to;i++){
            arr1[j] = arr[i];
            j++;
        }
        return arr1;

    }
}
