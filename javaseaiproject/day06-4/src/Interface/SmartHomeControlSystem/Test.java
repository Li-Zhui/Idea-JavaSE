package Interface.SmartHomeControlSystem;

/*
 *某智能家居系统，可以让用户选择要控制的家用设备
 *（如：电灯、电视、洗衣机、空调）
 *并可以对他们进行打开或者关闭操作。
 */

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        //角色：设备（电灯、电视、洗衣机、落地窗）。
        //具备的功能：打开、关闭。
        //谁控制它们：智能控制系统（单例对象）。
        //1.定义设备类，创建设备对象代表家里的设备。
        //2.准备这些设备对象，放到数组中，代表整个家庭的设备。
        JD[] jds = new JD[4];
        jds[0] = new WashMachine("洗衣机",false);
        jds[1] = new Lamp("电灯",false);
        jds[2] = new TV("电视",false);
        jds[3] = new Air("空调",false);

        //3.为每个设备创建开和关的功能。定义一个接口让JD实现开关功能。
        //4.创建智能控制系统对象，控制设备的开和关。
        SmartHomeControlSystem smartHomeControlSystem = SmartHomeControlSystem.shcs;
        //5.打开洗衣机。
        smartHomeControlSystem.control(jds[0]);

        /*
         *6.提示用户操作：
         * a.展示全部设备的当前情况。----打印全部设备开和关的现状。
         * b.让用户选择哪一个操作。
         */
        while (true) {
            smartHomeControlSystem.showStatus(jds);
            System.out.println("请选择要控制的设备：");
            Scanner sc = new Scanner(System.in);
            String command = sc.next();
            switch ( command){
                case "1":
                    jds[0].press();
                    break;
                case "2":
                    jds[1].press();
                    break;
                case "3":
                    jds[2].press();
                    break;
                case "4":
                    jds[3].press();
                    break;
                case "exit":
                    System.out.println("退出APP!");
                    return;
                default:
                    System.out.println("输入错误！");
                    break;
            }
        }


    }
}
