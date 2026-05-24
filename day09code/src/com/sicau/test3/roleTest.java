package com.sicau.test3;

public class roleTest {
    public static void main(String[] args){
        //创建两个角色
    role r1 = new role("冰川",100);
    role r2 = new role("肖妍",100);
    while(true){
        r1.attack(r2);
        r2.attack(r1);
        if(r1.getBlood() == 0){
            System.out.println(r2.getName() + "K.Ol了" + r1.getName());
            break;
        }else if(r2.getBlood() == 0){
            System.out.println(r1.getName() + "K.Ol了" + r2.getName());
            break;
        }
    }
    }
}
