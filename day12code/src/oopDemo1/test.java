package oopDemo1;

public class test {
    public static void main(String[] args ){
        Manager m = new Manager("heima001","张三",15000,8000);
        System.out.println(m.getId() + "," + m.getName() + "," +m.getSalary() +"," + m.getBonus());
        m.work();
        System.out.println("------------------------------");
        cook c = new cook();
        c.setId("heima002");
        c.setName("李四");
        c.setSalary(8000.0);
        System.out.println(c.getId() + "," + c.getName() + "," +c.getSalary() );
        c.work();
    }
}
