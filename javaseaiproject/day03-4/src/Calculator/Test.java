package Calculator;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("请输入第一个数");
        double first = sc.nextDouble();

        System.out.println("请您输入第二个数");
        double second = sc.nextDouble();

        System.out.println("请输入运算字符");
        String ch = sc.next();

        double result = calc(first,second,ch);
        System.out.println("运算结果为：" + result);
    }

    public static double calc(double num1,double num2,String operator){
        double result = 0;
        if("+".equals(operator)){
            result = num1 + num2;
        } else if ("-".equals(operator)) {
            result = num1 - num2;
        } else if ("*".equals(operator)) {
            result = num1 * num2;
        } else if ("/".equals(operator)){
            if(num2 == 0){
                System.out.println("除数不能为0！！！");
                result = 0;
            }else {
                result = num1 / num2;
            }
        } else {
            System.out.println("运算符非法，请重新输入");
        }
        return result;
    }
}
