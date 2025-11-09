package GUI;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutExample {
    public static class Test {
        public static void main(String[] args) {
            // 创建一个JFrame窗口
            JFrame frame = new JFrame("FlowLayout Example");

            // 设置关闭操作
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 创建一个面板并设置FlowLayout布局
            JPanel panel = new JPanel(new FlowLayout());

            // 添加一些按钮到面板中
            panel.add(new JButton("Button 1"));
            panel.add(new JButton("Button 2"));
            panel.add(new JButton("Button 3"));
            panel.add(new JButton("Button 4"));
            panel.add(new JButton("Button 5"));

            // 将面板添加到窗口中
            frame.getContentPane().add(panel);

            // 设置窗口大小
            frame.setSize(300, 200);

            // 显示窗口
            frame.setVisible(true);
        }
    }
}
