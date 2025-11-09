package InheritanceAndPolymorphism.GasStationPaymentModule;
//1.避免重复代码过多，定义金银卡的父类：卡类。用来封装用户的数据。
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//lombok在使用时必须得让idea开启自动生成代码的支持：setting => Annotat(注解) => enable => Anotations Processing
@Data  //添加getter和setter方法
@AllArgsConstructor //添加有参构造
@NoArgsConstructor //添加无参构造

//@data注解可以自动生成getter和setter方法。无参构造，toString方法等。
public class Card {
    private String carId;
    private String name;
    private String phone;
    private double balance;
    //balance:余额。

    //存储金额。
    public void store(double money){
        balance += money;
    }

    //消费金额。
    public void pay(double money){
        balance -= money;
    }

}
