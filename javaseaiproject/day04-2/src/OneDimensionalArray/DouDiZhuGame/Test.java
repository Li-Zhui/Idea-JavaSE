package OneDimensionalArray.DouDiZhuGame;
//要求只完成做牌（存储 54 张牌）和洗牌(把牌的顺序打乱）。
public class Test {
    public static void main(String[] args) {

        start();
    }

    public static void start(){
        //1.创建一个动态数组存储 54 张牌。
        String[] poker = new String[54];

        //2.准备四种花色，还有点数，然后（做牌）存入数组。
        String [] colors = {"♠","♥","♣","♦"};
        String [] numbers = {"A","2","3","4","5","6","7","8","9","10","J","Q","k"};
        String [] kings = {"小王","大王"};
        int index = 0;
        //遍历花色。
        for(int i = 0; i < colors.length; i++){
        //遍历点数。
            for(int j = 0; j < numbers.length; j++){
                //存牌。
                //poker[i * 13 + j] = colors[i] + numbers[j];
                poker[index++] = colors[i] + numbers[j];
            }
        }
        //单独存王。
        poker[52] = kings[0];
        poker[53] = kings[1];

        //3.新牌。
        System.out.println("新牌：");
        for(int i = 0; i < poker.length; i++){
            System.out.print(poker[i] + " ");
        }
        System.out.println();

        //4.洗牌：将数组poker顺序打乱。
        System.out.println("洗后的牌：");
        for (int i = 0; i < poker.length; i++){
            int random = (int) (Math.random() * poker.length);
            //交换位置。
            String temp = poker[i];
            poker[i] = poker[random];
            poker[random] = temp;
            System.out.print(poker[i] + " ");
        }

    }

}
