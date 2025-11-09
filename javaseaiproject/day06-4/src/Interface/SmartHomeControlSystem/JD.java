package Interface.SmartHomeControlSystem;
//家具
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JD implements Switch{
    //家电商标。
    private String name;
    //状态：开或关。(可以用枚举，也可以用布尔值）
    boolean status; //默认是false。

    @Override
    public void press()
    {
        System.out.println("开关被按下");
        status = !status;
        System.out.println(name + "开关：" + status);
    }
}
