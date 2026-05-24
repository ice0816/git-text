package com.sicau.oopDemo2;

public class Frog extends Animal{

    public Frog(){}
    public Frog(int age,String name){
        super(name,age);
    }
    @Override
    public void eat(){
        System.out.println("青蛙正在吃虫子");
    }
}
