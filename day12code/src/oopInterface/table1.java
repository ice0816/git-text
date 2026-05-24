package oopInterface;

public class table1 extends sportsman implements speakEnglish{

    public table1(){}
    public table1(int age,String name){
        super(age,name);
    }
    @Override
    public void Study(){
        System.out.println("学习打乒乓球");
    }

    @Override
    public void speak() {
        System.out.println("说英语");
    }
}
