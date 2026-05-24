package oopInterface;

public class basket2 extends judger{
    public basket2(){}
    public basket2(int age ,String name){
        super(age,name);
    }

    @Override
    public void teach(){
        System.out.println("教打篮球");
    }
}
