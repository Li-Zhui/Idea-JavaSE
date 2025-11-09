package CalculationOfPhysicalHealthIndex;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //"输出的数据".sout 加回车（快捷写法）
        System.out.println("请输入您的身高");
        double height = sc.nextDouble();

        System.out.println("请输入您的体重");
        double weight = sc.nextDouble();

        System.out.println("请输入您的性别");
        String sex = sc.next();

        System.out.println("请输入您的年龄");
        int age = sc.nextInt();

        double bmi = calcBMI(height,weight);
        System.out.println("您的BmI值是：" + bmi);

        double bmr = calcBMR(height,weight,sex,age);
        System.out.println("您的BMR值是：" + bmr);
    }


    public static double calcBMI(double height,double weight){
        return weight / (height * height);
    }


    public static double calcBMR(double height,double weight,String sex,int age){
        double bmr = 0;
        if("男".equals(sex)){
            bmr = 13.7 * weight + 5 * height - 6.8 * age + 88.6;
        } else {
            bmr = 9.6 * weight + 1.8 * height - 4.7 * age +447.6;
        }
        return bmr;
    }
}
