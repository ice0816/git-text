package com.sicau.oopDemo2;

public class Sheep extends Animal{
    public Sheep(){}
    public Sheep(int age ,String name){
        super(name,age);
    }
    @Override
    public void eat(){
        System.out.println("山羊正在吃草");
    }
}
