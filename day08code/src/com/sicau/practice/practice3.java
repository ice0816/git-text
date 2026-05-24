package com.sicau.practice;
import java.util.Random;
public class practice3 {
    public static void main(String[] args) {
        char[] chrs = new char[52];
        for (int i = 0; i < chrs.length; i++) {
            if (i <= 25) {
                //添加小写字母
                chrs[i] = (char) (97 + i);
            } else {
                chrs[i] = (char) (65 + i - 26);
            }
        }
        String result = "";
        Random r = new Random();
        for(int i = 0; i < 4;i++ ){
            int randomIndex = r.nextInt(chrs.length);
            result = result + chrs[randomIndex];
        }
        int randomNumber = r.nextInt(10);
        result = result + randomNumber;
        System.out.println(result);

    }
    //生成随机的五位数验证码前四个为字母最后一位是数字
    //若要从一堆数据里面随机抽取拍一个数据可以先将这堆数据放进数组然后生成随机索引抽取
    //ACLL表里面a是97  A是65

}
