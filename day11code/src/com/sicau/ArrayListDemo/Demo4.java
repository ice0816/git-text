package com.sicau.ArrayListDemo;

import java.util.ArrayList;
import java.util.Scanner;

public class Demo4 {
    public static void main(String[] args){
        ArrayList<User> list = new ArrayList<>();
        User u1 = new User(1,1,1);
        User u2 = new User(2,2,2);
        User u3= new User(3,3,3);

        list.add(u1);
        list.add(u2);
        list.add(u3);

        Scanner sc = new Scanner(System.in);
        int temp = sc.nextInt();
        for(int i = 0;i < list.size();i ++){
            if(temp == list.get(i).getId()){
                System.out.println("true");
                break;
            }
        }
    }
}
