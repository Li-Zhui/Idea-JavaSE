package GUI;

import javax.swing.*;
import java.awt.*;

public class BoxLayoutExample {
    public static class Test {
        public static void main(String[] args) {
            // 创建主窗口
            JFrame frame = new JFrame("BoxLayout Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);

            // 创建一个面板，使用BoxLayout布局（垂直方向）
            JPanel verticalPanel = new JPanel();
            verticalPanel.setLayout(new BoxLayout(verticalPanel, BoxLayout.Y_AXIS));

            // 添加一些组件（按钮）到垂直面板
            verticalPanel.add(new JButton("按钮 1"));
            verticalPanel.add(Box.createRigidArea(new Dimension(0, 10))); // 添加垂直间距
            verticalPanel.add(new JButton("按钮 2"));
            verticalPanel.add(Box.createRigidArea(new Dimension(0, 10)));
            verticalPanel.add(new JButton("按钮 3"));

            // 创建一个面板，使用BoxLayout布局（水平方向）
            JPanel horizontalPanel = new JPanel();
            horizontalPanel.setLayout(new BoxLayout(horizontalPanel, BoxLayout.X_AXIS));

            // 添加一些组件（按钮）到水平面板
            horizontalPanel.add(new JButton("选项 A"));
            horizontalPanel.add(Box.createRigidArea(new Dimension(10, 0))); // 添加水平间距
            horizontalPanel.add(new JButton("选项 B"));
            horizontalPanel.add(Box.createRigidArea(new Dimension(10, 0)));
            horizontalPanel.add(new JButton("选项 C"));

            // 创建一个主面板，使用BorderLayout组织两个子面板
            JPanel mainPanel = new JPanel(new BorderLayout());
            mainPanel.add(verticalPanel, BorderLayout.CENTER);
            mainPanel.add(horizontalPanel, BorderLayout.SOUTH);

            // 将主面板添加到窗口
            frame.add(mainPanel);

            // 显示窗口
            frame.setVisible(true);
        }
    }
}
