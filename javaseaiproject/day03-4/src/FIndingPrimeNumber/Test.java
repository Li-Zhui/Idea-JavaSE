package FIndingPrimeNumber;
//判断 101 ~ 200 之间有多少个素数，并输出所有素数。
//除了 1 和自身外，不能被其他正整数整除整除的数叫素数。
public class Test {
    public static void main(String[] args) {
        for (int i = 101; i <= 200; i++) {
            //判断101到200之间的数字是否为素数是一个独立功能，独立功能最好封装成一个方法。
            if (isPrime(i)) {
                System.out.println(i);
            }
        }
    }

    public static boolean isPrime(int number) {
        //在【2，开方根数】之间，如果有一个数能整除，则不是素数。
        for (int i = 2; i <= Math.sqrt(number); i++) {
            //整除可以等价于取余为 0 .
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }
}