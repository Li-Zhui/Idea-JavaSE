package GUI.EventHandlingMechanism;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Test {
    public static void main(String[] args) {
        //目标：快速入门一下GUI Swing的编程。
        //1.创建一个窗口，有一个登录按钮。
        JFrame jf = new JFrame("登录界面"); //创建窗口

        JPanel jp = new JPanel(); //创建面板
        jf.add(jp); //将面板添加到窗口中

        jf.setSize(400, 300); //设置窗口大小
        jf.setLocationRelativeTo(null); //设置窗口居中
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //设置关闭窗口的默认操作，关闭窗口退出程序。

        JButton jb = new JButton("登录"); //创建按钮
        jp.add(jb); //将按钮添加到面板中


        //给按钮绑定点击事件监听器对象。
        jb.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
                //一旦点击jb按钮，底层就会触发这个方法执行。
                //e是事件对象，封装了事件相关的信息。
                JOptionPane.showMessageDialog(jf, "登录成功！");
            }
        });

        //需求：监听用户键盘上下左右四个按键的事件。（按键事件）
        //1.给jf窗口整体绑定按键事件
        jf.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                //获取键盘按键的编码
                int keyCode = e.getKeyCode(); //拿事件源头的键帽编号
                //判断按键编码是否是上、下、左、右
                if (keyCode == KeyEvent.VK_UP) {
                    System.out.println("向上");
                } else if (keyCode == KeyEvent.VK_DOWN) {
                    System.out.println("向下");
                } else if (keyCode == KeyEvent.VK_LEFT) {
                    System.out.println("向左");
                } else if (keyCode == KeyEvent.VK_RIGHT) {
                    System.out.println("向右");
                }
            }
        });

        jf.setVisible(true); //显示窗口

        //让窗口成为焦点
        jf.requestFocus();
    }
}
