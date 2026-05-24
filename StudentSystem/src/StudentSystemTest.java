import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class StudentSystemTest {

    public static void main(String[] args){
        ArrayList<Student> list = new ArrayList<Student>();
        while(true){
            System.out.println("--------------------欢迎来到黑马学生系统-------------------");
            System.out.println("1:添加学生");
            System.out.println("2:删除学生");
            System.out.println("3:修改学生");
            System.out.println("4:查询学生");
            System.out.println("5:退出");
            System.out.println("请输入你的选择");
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();
            switch(choose){
                case "1":
                    addStudent(list);
                    break;
                case "2":
                    deleteStudent(list);
                    break;
                case "3":
                   reviseStudent(list);
                    break;
                case "4":
                    checkStudent(list);
                    break;
                case "5":
                    System.out.println("退出");
                    System.exit(0);
                default :
                    System.out.println("输入不合法请重新输入");
            }
        }


    }
    public static void addStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        String sid;
        System.out.println("请输入学生id");
        while(true){
          sid = sc.next();
          boolean flag = contain(sid,list);
        if(flag){
            System.out.println("id重复请重新输入");
        }else{
            break;
        }
      }
            System.out.println("请输入学生姓名");
            String sname = sc.next();
            System.out.println("请输入学生年龄");
            int sage = sc.nextInt();
            System.out.println("请输入学生住址");
            String saddress = sc.next();
            Student stu  = new Student(sid,sname,sage,saddress);
            list.add(stu);
        System.out.println("学生添加成功" );

    }
    public static boolean contain(String id ,ArrayList<Student> list){
            if(getIndex(id,list) >= 0){
                return true ;
            }
        return false;
        }


    public static int getIndex(String id , ArrayList<Student> list){
        for (int i = 0; i < list.size(); i++) {
            Student stu1 = list.get(i);
            String sid = stu1.getId();
            if(sid.equals(id)){
                return i;
            }
        }
        return -1;
    }
    public static void deleteStudent(ArrayList<Student> list){
        //得到id之后与集合中的id进行比较若是相等就直接删除该学生的信息
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的学生id");
        String id = sc.next();
        int index = getIndex(id,list);
        if(index >= 0){//说明id存在
            list.remove(index);
        }else{
            System.out.println("id不存在  请添加后删除");
        }
    }
    public static void  reviseStudent(ArrayList<Student> list){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要修改的学生id");
        String id = sc.next();
        int index = getIndex(id,list);
        if(index < 0){
            System.out.println("该学生id不存在  请添加后在修改");
        }else{
            Student stu = list.get(index);
            Scanner sc1 = new Scanner(System.in);
            System.out.println("请输入修改后的名字");
            String name = sc1.next();
            stu.setName(name);
            System.out.println("请输入修改后的年龄");
            int age = sc1.nextInt();
            stu.setAge(age);
            System.out.println("请输入修改后的住址");
            String address = sc1.next();
            stu.setAddress(address);
            System.out.println("修改完成");

        }
    }
    public static void checkStudent(ArrayList<Student> list){
      if(list.size() == 0){
          System.out.println("现在还没有学生");
      }else{
          System.out.println("id\t\t姓名\t年龄\t住址");
          for (int i = 0; i < list.size(); i++) {
              Student stu = list.get(i);
              System.out.println(stu.getId()+"\t" + stu.getName() + "\t" + stu.getAge() + "\t" + stu.getAddress());
          }
      }
    }

}

