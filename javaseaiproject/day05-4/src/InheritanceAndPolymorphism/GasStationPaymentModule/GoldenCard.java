package InheritanceAndPolymorphism.GasStationPaymentModule;
//2.创建金卡类.
public class GoldenCard extends Card{

    public GoldenCard(String carId, String name, String phone, double balance) {
        super(carId, name, phone, balance);
    }
    //金卡八折，所以重写消费方法。
    @Override
    public void pay(double price) {
        System.out.println("检测到金卡用户，您的消费为八折");
        price *= 0.8;
        System.out.println("优惠后价格为：" + price);
        setBalance(getBalance() - price);

        //打印车票功能是消费功能的延伸，所以放在这里。
        if(price >= 200){
            printTicket();
        } else {
            System.out.println("您消费不满 200 元，不能免费打印洗车票");
        }

        System.out.println("您的余额为：" + getBalance());
    }

    //消费 >= 200 元，打印洗车票。
    public void printTicket(){
        System.out.println("请打印洗车票");
    }
}
