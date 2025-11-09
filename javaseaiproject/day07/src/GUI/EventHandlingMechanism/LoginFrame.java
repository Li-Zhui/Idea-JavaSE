package GUI.EventHandlingMechanism;

//自定义的登陆界面，应该认Frame为父类

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame implements ActionListener {
    public LoginFrame() {
        //1.设置窗口的标题
        this.setTitle("登录界面");
        //2.设置窗口的大小
        this.setSize(400,300);
        //3.设置窗口的位置
        this.setLocationRelativeTo(null);
        //4.设置关闭模式
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //5.设置窗口是否可见
        this.setVisible(true);

        init(); //初始化窗口的组件
    }

    public void init() {
        //添加一个登录按钮
        JButton jButton = new JButton("登录"); //创建按钮



        JPanel jPanel = new JPanel(); //创建面板
        this.add(jPanel); //给窗口添加面板

        jPanel.add(jButton); //给面板添加登录按钮
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(this,"登录成功");
    }
}
