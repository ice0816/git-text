package oopDemo1;

public class Employee {
    private String id;
    private String name;
    private double salary;

    public Employee(){}
    public Employee(String id,String name,double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void setId(String id){
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getId(){
        return id;
    }


    public void work(){
        System.out.println("员工正在工作");
    }
    public void eat(){
        System.out.println("员工正在吃饭");
    }
}
