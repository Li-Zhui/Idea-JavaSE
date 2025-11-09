package GUI;

import javax.swing.*;
import java.awt.*;

public class GridLayoutExample {
    public static class Test {
        public static void main(String[] args) {
            // 创建JFrame窗口
            JFrame frame = new JFrame("GridLayout Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            // 创建一个GridLayout：3行 x 2列，组件之间水平和垂直间距为5像素
            GridLayout gridLayout = new GridLayout(3, 2, 5, 5);
            JPanel panel = new JPanel(gridLayout);

            // 添加6个按钮
            panel.add(new JButton("按钮 1"));
            panel.add(new JButton("按钮 2"));
            panel.add(new JButton("按钮 3"));
            panel.add(new JButton("按钮 4"));
            panel.add(new JButton("按钮 5"));
            panel.add(new JButton("按钮 6"));

            // 将面板添加到窗口中
            frame.add(panel);

            // 显示窗口
            frame.setVisible(true);
        }
    }
}
