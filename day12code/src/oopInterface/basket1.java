package oopInterface;

public class basket1 extends sportsman{
    public basket1(){}
    public basket1(int age ,String name){
        super(age,name);
    }

    @Override
    public void Study(){
        System.out.println("学习打篮球");
    }
}
