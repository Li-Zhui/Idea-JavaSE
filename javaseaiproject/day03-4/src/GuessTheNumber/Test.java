package GuessTheNumber;

import java.util.Random;
//告诉程序去JDK那个包里找Random
import java.util.Scanner;

public class Test {
    public static void main(String[] args){

    guess();

    }

    public static void guess(){

        /*int num = (int)(Math.random() * 100) + 1;
        第一种生成随机数方法：
        强转两次（Math.random()是java的内置功能
        即内置方法，会返回【0--1）的随机小数）
        *100保证至少存在整数位或0
        （int）保证是一个整数**/

        //方式二：
        Random random = new Random();
        int luckNumber = random.nextInt(100) + 1;
        //输入100实际上不包含100，计算机大多包前不包后

        //定义一个死循环让用户一直猜数
        Scanner sc = new Scanner(System.in);
        while (true){

            System.out.println("请输入您猜的数字");
            int guessNumber = sc.nextInt();

            if(guessNumber == luckNumber){
                System.out.println("恭喜您猜对了");
                break;
            } else if (guessNumber < luckNumber) {
                System.out.println("您猜小了");
            } else {
                System.out.println("您猜大了");

            }
        }


    }

}
