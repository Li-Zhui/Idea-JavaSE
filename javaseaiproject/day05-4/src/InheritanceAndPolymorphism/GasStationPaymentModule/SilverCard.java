package InheritanceAndPolymorphism.GasStationPaymentModule;
//3.创建银卡类继承Card类
public class SilverCard extends Card{

    public SilverCard(String carId, String name, String phone, double balance)
    {
        super(carId, name, phone, balance);
    }
    //银卡支付打九折。所以重写消费方法。
    @Override
    public void pay(double price) {
        System.out.println("检测到银卡用户，您的消费为九折");
        price *= 0.9;
        System.out.println("优惠后价格为：" + price);
        setBalance(getBalance() - price);
        System.out.println("您的余额为：" + getBalance());
    }

}
