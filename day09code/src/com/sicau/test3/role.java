package com.sicau.test3;
import java.util.Random;
public class role {
    //基本属性
    private String name;
    private int blood;
    //空参构造
    public role(){};
    public  role(String name,int blood){
        this.name = name;
        this.blood = blood;
    }
    //set和get方法
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setBlood(int blood){
        this.blood = blood;
    }
    public int getBlood(){
        return this.blood;
    }
    //方法
    //攻击
    public void attack(role r2){
        //r1攻击r2
        //攻击造成的血量伤害
        Random r = new Random();
        int attackBlood = r.nextInt(20) + 1;
        int  remain = r2.getBlood() - attackBlood;
        remain = remain < 0 ? 0 : remain;
        //改变血量
        r2.setBlood(remain);
        System.out.println(this.getName() +"举起拳头打了" + r2.getName() +",造成了"+ attackBlood +
                "点伤害，" +r2.getName() +"还剩"+r2.getBlood() );


    }

}
