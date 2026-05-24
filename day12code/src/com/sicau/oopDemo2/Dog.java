package com.sicau.oopDemo2;

public class Dog extends Animal{


    public Dog(){}
    public Dog(int age ,String name){
        super(name,age);
    }
    @Override
    public void eat(){
        System.out.println("狗在吃骨头");
    }
}
