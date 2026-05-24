package com.sicau.StringDemo;
import java.util.Scanner;
public class StringDemo2 {
    public static void main(String[] args){
        //佰拾万仟佰拾元
        //键盘录入一个金额,判断是否合法
        int money;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入金额");
        while(true){
            money = sc.nextInt();
            if(money > 0){
            String result = getBigNumber(money);
               result = getResult(result);
                System.out.println(result);
                break;
            }else{
                System.out.println("金额不合法 请重新输入");
            }
        }

    }
    public static String getBigNumber(int money){
        //查表法
        String [] arr = {"零","壹","贰","叁","肆","伍","陆","柒","捌","玖"};
        //获取这个数字的每一位
        String result = "";
        while(money > 0){
            int ge = money % 10;
            money = money / 10;
            result = arr[ge] + result;
        }
        int count = 7 - result.length();
        while(count > 0){
            result = "零" + result;
            count--;
        }
        return result;
    }
    public static String getResult(String str){
        String [] arr = {"佰","拾","万","仟","佰","拾","元"};
        //遍历数组  然后遍历字符串  最后进行拼接操作
        String result = "";
        for (int i = 0; i < arr.length; i++) {
            result = result + str.charAt(i) + arr[i] ;
        }
        return result;
    }

}
