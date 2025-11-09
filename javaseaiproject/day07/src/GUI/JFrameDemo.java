package GUI;

import javax.swing.*;

public class JFrameDemo {
    public static class Test {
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

            jf.setVisible(true); //显示窗口
        }
    }
}
