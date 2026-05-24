package oopInterface;

public class table2 extends judger implements speakEnglish{
    public table2(){}
    public table2(int age,String name){
        super(age,name);
    }
    @Override
    public void teach(){
        System.out.println("教学打乒乓球");
    }
    @Override
    public void speak() {
        System.out.println("说英语");
    }
}
