package com.sicau.faceDemo;

import java.util.ArrayList;
import java.util.StringJoiner;

public class ArrayUtil {
    private ArrayUtil(){}
    public static void printArr(ArrayList<Integer> list){
         StringJoiner sj = new StringJoiner("["," ,","]");
        for (int i = 0; i < list.size(); i++) {
           String temp = list.get(i).toString();
           sj.add(temp);
        }
        System.out.println(sj);

    }
}
