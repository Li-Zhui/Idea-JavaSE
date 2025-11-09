package GUI;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutExample {
    public static class Test {
        public static void main(String[] args) {
            // 创建JFrame窗口
            JFrame frame = new JFrame("BorderLayout Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // 创建一个使用BorderLayout的面板
            JPanel panel = new JPanel(new BorderLayout());

            // 添加组件到不同的区域
            panel.add(new JButton("North"), BorderLayout.NORTH);
            panel.add(new JButton("South"), BorderLayout.SOUTH);
            panel.add(new JButton("East"), BorderLayout.EAST);
            panel.add(new JButton("West"), BorderLayout.WEST);
            panel.add(new JButton("Center"), BorderLayout.CENTER);

            // 将面板添加到窗口
            frame.getContentPane().add(panel);

            // 设置窗口大小并显示
            frame.setSize(400, 300);
            frame.setVisible(true);
        }
    }
}
