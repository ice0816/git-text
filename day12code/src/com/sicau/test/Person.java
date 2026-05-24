package com.sicau.test;

public class Person {
    private int age ;
    private String name;

    public Person(){}
   public Person(int age,String name){
        this.age = age ;
        this.name = name;
   }

   public void setAge(int age){
        this.age = age;
   }
   public int getAge(){
        return age;
   }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    public void keepPet(Animal a,String something){
       if(a instanceof Dog d){
           System.out.println("年龄为"+getAge()+"的"+getName()+"养了一只"+d.getAge()+"岁的"+d.getColor()+"颜色的动物");
           d.eat(something);
       }else if (a instanceof Cat c){
           System.out.println("年龄为"+getAge()+"的"+getName()+"养了一只"+c.getAge()+"岁的"+c.getColor()+"颜色的动物");
       }
    }
}
