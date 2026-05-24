package oopInterface;

public class judger extends Person{
    public judger(){}
    public judger(int age ,String name){
        super(name,age);
    }

    public void teach(){
        System.out.println("教学");
    }
}
