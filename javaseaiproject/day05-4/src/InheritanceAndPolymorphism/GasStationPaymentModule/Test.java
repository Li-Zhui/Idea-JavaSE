package InheritanceAndPolymorphism.GasStationPaymentModule;

/*某加油站为了吸引更多车主，推出了如下活动：
    车主可以办理金卡和银卡/。
    卡片信息包括：车牌号码，车主姓名，电话号码，卡片余额。
    金卡办理时入存金额必须 >= 5000 元，银卡办理时必须 >= 2000 元。
    银卡支付时享受 9 折优惠；
    金卡支付时享受 8 折优惠，金卡消费满 200 元可以提供打印免费洗车票的服务。
    请使用面向对象编程，完成该加油站支付机的存款和消费程序。
 */

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        //4.创建一个金卡和银卡对象，交给一个独立的业务（支付机）来完成：存款，消费。
        GoldenCard gc = new GoldenCard("陕AGC001", "张三", "13800000001", 1000);
        SilverCard sc = new SilverCard("陕ASC001", "李四", "13800000002", 1000);
        payMachine(gc);
        payMachine(sc);

    }

    /*支付机有些复杂，此处用方法代替对象处。
    支付机：用一个方法来刷卡。
     */

    //因为支付机即可能接到金卡也可能接到银卡，所以参数用Card来接(多态）。
    public static void payMachine(Card c) {
        System.out.println("请刷卡。\n请您输入消费的金额：");
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        if(price > c.getBalance()){
            System.out.println("您的余额不足");
            return;
        } else {
            c.pay(price);
        }
    }
}
