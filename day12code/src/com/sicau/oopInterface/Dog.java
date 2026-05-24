package com.sicau.oopInterface;

public class Dog extends Animal implements swim{
    public Dog() {
    }

    public Dog(int age, String name) {
        super(age, name);
    }

    @Override
    public void eat() {
        System.out.println("狗在吃骨头");
    }

    @Override
    public void swim() {
        System.out.println("狗会狗刨");
    }
}
