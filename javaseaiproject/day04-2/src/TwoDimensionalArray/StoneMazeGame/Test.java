package TwoDimensionalArray.StoneMazeGame;
//目标：完成数字华容道的初始化和随机乱序。
public class Test {
    public static void main(String[] args) {
        start(4);
    }

    public static void start(int n){
        //1.创建二维数组存储数字列表。
        int [][] arr = new int[n][n];

        //2.遍历并初始化数组。
        int count = 1;
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                arr[i][j] = count++;
            }
        }
        //3.输出数组
        System.out.println("初始数组：");
        printArray(arr);

        //4.随机乱序数组。
        for (int i = 0; i < n; i++){
            for (int j = 0; j < n; j++){
                int random1 = (int)(Math.random() * n);
                int random2 = (int)(Math.random() * n);
                int temp = arr[i][j];
                arr[i][j] = arr[random1][random2];
                arr[random1][random2] = temp;
            }
        }

        //5.输出乱序后的数组。
        System.out.println("\n乱序后的数组：");
        printArray(arr);
    }

    //创建一个函数输出数组，便于复用。
    public static void printArray(int[][] arr){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0 ; j < arr[i].length; j++){
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }

}
