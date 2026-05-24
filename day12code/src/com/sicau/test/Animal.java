package com.sicau.test;

public class Animal {
    private int age;
    private String color;

    public Animal(){}
    public Animal(int age , String color){
        this.age = age;
        this.color = color;
    }

    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void eat(String somthing){
        System.out.println("正在吃" + somthing);
    }
}
