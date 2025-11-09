package com.itheima;

//自定义窗口类，创建对象，展示一个主窗口。

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class MainFrame extends JFrame{
    //准备一个图片路径，用于展示图片
    private static final String imagePath = "stone-maze/src/image/";
    //准备一个数组，用于存储图片色块的行列位置
    private int[][] imageData = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0}
    };

    //定义一个二维数组存储最终游戏胜利的图片色块（imageData在游玩过程中会被打乱）
    private int[][] winData = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0}
    };

    //定义两个整型变量记录当前空白色块的位置
    private int whiteRow = 3; //行索引
    private int whiteCol = 3; //列索引
    private int count = 0; //统计总共移动的步数

    public MainFrame() {
        //1.调用一个初始化方法，初始化窗口大小等信息
        initFrame();

        //5.在展示色块之前先打乱顺序
        initRandomArray();

        //2.初始化界面，展示数字色块
        initImage();

        //3.初始化系统菜单，点击弹出菜单信息是系统推出，重启游戏
        initMenu();

        //4.一定要等都添加好最后再设置窗口的显示状态！！！
        //否则先显示窗口在设置界面色块等，会导致界面显示不全
        this.setVisible(true);

        //6.给当前窗口绑定上下左右按键事件（在显示窗口前或显示后都可以绑定）
        initKeyPrass();
    }

    private void initKeyPrass() {
        //给当前窗口绑定上下左右按键事件
        this.addKeyListener(new KeyAdapter() {
            //给窗口绑定一个事件监听器对象
            //用KeyAdapter这个类的匿名对象中的keyPressed来监听按键的按压事件
            @Override
            public void keyPressed(KeyEvent e) {
                //获取当前按键的编号
                int keyCode = e.getKeyCode();
                //判断按键编号是否是上下左右的按键
                switch (keyCode) {
                    case KeyEvent.VK_UP:
                        System.out.println("上");
                        //用户按了上键，让图片向上移动
                        switchAndMove(Direction.UP);
                        break;
                    case KeyEvent.VK_DOWN:
                        System.out.println("下");
                        //用户按了下键，让图片向下移动
                        switchAndMove(Direction.DOWN);
                        break;
                    case KeyEvent.VK_LEFT:
                        System.out.println("左");
                        //用户按了左键，让图片向左移动
                        switchAndMove(Direction.LEFT);
                        break;
                    case KeyEvent.VK_RIGHT:
                        System.out.println("右");
                        //用户按了右键，让图片向右移动
                        switchAndMove(Direction.RIGHT);
                        break;
                }
            }
        });

    }

    //移动按键是一个功能，所以将业务分开，专门控制数据交换和图片移动
    public void switchAndMove(Direction direction){
        //先判断图片方，再向控制图片移动
        switch (direction) {
            case UP:
                //图片向上移动的条件是行必须要小于3（0，1，2），然后才开始交换
                if(whiteRow < imageData.length - 1){  //imageData.length - 1 ==3
                    //当前空白位置：whiteRow  whiteCol
                    //需要被交换的位置：whiteRow + 1  whiteCol，即下面的方块
                    int temp = imageData[whiteRow + 1][whiteCol];
                    imageData[whiteRow + 1][whiteCol] = imageData[whiteRow][whiteCol];
                    imageData[whiteRow][whiteCol] = temp;
                    //交换完，该更新空白色块的位置了
                    whiteRow++;
                    count++;  //统计真正移动的步数
                }
                break;
            case Direction.DOWN:
                //图片向下移动的条件是行必须要大于0（1，2，3），然后才开始交换
                if(whiteRow > 0){
                    //当前空白位置：whiteRow  whiteCol
                    //需要被交换的位置：whiteRow - 1  whiteCol，即上面的方块
                    int temp = imageData[whiteRow - 1][whiteCol];
                    imageData[whiteRow - 1][whiteCol] = imageData[whiteRow][whiteCol];
                    imageData[whiteRow][whiteCol] = temp;
                    whiteRow--;
                    count++;
                }
                break;
            case Direction.LEFT:
                //图片向左移动的条件是列必须要小于3（0，1，2），然后才开始交换
                if(whiteCol < imageData[whiteRow].length - 1){
                    //当前空白位置：whiteRow  whiteCol
                    //需要被交换的位置：whiteRow  whiteCol + 1，即右边的方块
                    int temp = imageData[whiteRow][whiteCol + 1];
                    imageData[whiteRow][whiteCol + 1] = imageData[whiteRow][whiteCol];
                    imageData[whiteRow][whiteCol] = temp;
                    whiteCol++;
                    count++;
                }
                break;
            case Direction.RIGHT:
                //图片向右移动的条件是列必须要大于0（1，2，3），然后才开始交换
                if(whiteCol > 0){
                    //当前空白位置：whiteRow  whiteCol
                    //需要被交换的位置：whiteRow  whiteCol - 1，即左边的方块
                    int temp = imageData[whiteRow][whiteCol - 1];
                    imageData[whiteRow][whiteCol - 1] = imageData[whiteRow][whiteCol];
                    imageData[whiteRow][whiteCol] = temp;
                    whiteCol--;
                    count++;
                }
                break;
        }

        //完成一次交换就要刷新一次界面
        //不能直接加载新界面，否则新的图层会被原来的图层盖住
        //所以得先清空原来图层再绘制新的图片
        initImage();
    }

    private void initRandomArray() {
        //打乱二维数组中元素循序
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                //随机两个行列位置，让这两个位置交换、
                int m = (int) (Math.random() * imageData.length);
                int p = (int) (Math.random() * imageData[i].length);

                int k = (int) (Math.random() * imageData.length);
                int o = (int) (Math.random() * imageData[i].length);

                int temp = imageData[k][o];
                imageData[k][o] = imageData[m][p];
                imageData[m][p] = temp;
            }
        }

        //打乱后追踪空白色块的位置（二维数组中的行列坐标）。
        //因为后续可能会在其他地方获取空块的位置，所以这里定义一个全局变量保存空块的位置（whiteRow，whiteCol）
        //追踪：去二维数组中遍历每个数据，如果数据为0，则记录当前行和列的索引
        OUT:  // 定义一个标签，用于跳出循环
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                if (imageData[i][j] == 0) {
                    whiteRow = i;
                    whiteCol = j;
                    //找到位置后没必要继续遍历所以可以跳出循环
                    break OUT;  //指定结束整个外部循环（直接return在这个位置（方法最后）也能达到同样效果，但其是结束方法）
                }
            }
        }

    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar(); //创建一个菜单条
        JMenu menu = new JMenu("系统"); //创建一个菜单
        JMenuItem exitJi = new JMenuItem("退出"); //创建一个子菜单

        menu.add(exitJi); //添加一个菜单项
        exitJi.addActionListener(e -> {
            dispose(); //销毁窗口
        });

        //添加一个菜单，重启
        JMenuItem restartJi = new JMenuItem("重启");
        menu.add(restartJi); //添加到菜单中
        restartJi.addActionListener(e -> {
            //重启游戏：先重置步数，再重新打乱数组中的顺序，刷新界面
            count = 0;
            initRandomArray();
            initImage();
        });

        menuBar.add(menu); //将添加到菜单条中
        this.setJMenuBar(menuBar);
    }

    private void initImage() {

        //为防止新加载的图层被原先的图层覆盖，所以要先清空原先的图层
        this.getContentPane().removeAll();

        //刷新界面时，可以给界面显示步数
        //给窗口添加一个展示文字的组件
        JLabel countJl = new JLabel("步数：" + count);
        countJl.setBounds(20, 20, 100, 20);
        //把文字显示为红色
        countJl.setForeground(Color.red);
        //把文字加粗
        countJl.setFont(new Font("楷体", Font.BOLD, 15));
        this.add(countJl);


        //判断是否赢了（放在展示其他界面的上方这样保证胜利图案不会被覆盖）
        if(iswin()){
            //展示胜利的图片
            JLabel winJl = new JLabel(new ImageIcon(imagePath + "win.png"));
            winJl.setBounds(124, 230, 450, 484);
            this.add(winJl);
        }

        //1.展示一个行列矩阵的图片色块依次铺满色块（4 * 4）
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                //1.拿到图片的名称
                String imageName = imageData[i][j] + ".png";
                //2.创建一个JLabel对象，设置图片给它展示
                JLabel jl = new JLabel();
                //3.设置图片到jl对象去
                jl.setIcon(new ImageIcon(imagePath + imageName));
                //默认到工程下去找所以只需要带模块名即可
                //4.设置图片的位置展示出来
                jl.setBounds(j * 100 + 25, i * 100 + 60, 100, 100);
                //5.把图片添加到窗口中
                this.add(jl);
            }
        }

        //6.设置窗口的背景图片
        JLabel background = new JLabel(new ImageIcon(imagePath + "background.png"));
        background.setBounds(0, 0, 450, 484);
        this.add(background);

        //刷新新图层，重新绘制
        this.repaint();
    }

    private boolean iswin() {
        //判断游戏的二维数组和赢了的二维数组是否相同
        for (int i = 0; i < imageData.length; i++) {
            for (int j = 0; j < imageData[i].length; j++) {
                if(imageData[i][j] != winData[i][j]){
                    return false;
                }
            }
        }
        //赢了
        return true;
    }

    private void initFrame() {
        //设置窗口的标题
        this.setTitle("石头迷阵 V 1.0 lizhui");
        //设置窗口的大小
        this.setSize(465, 575);
        //设置窗口的关闭模式（窗口关闭程序也关闭）
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //设置窗口的居中显示
        this.setLocationRelativeTo(null);
        //设置布局方式为绝对布局定位
        this.setLayout(null);
    }
}
