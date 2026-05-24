package oopInterface;

public class sportsman extends Person{
    public sportsman(){}
    public sportsman(int age,String name){
        super(name,age);
    }
    public void Study(){
        System.out.println("学习");
    }
}
