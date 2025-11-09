package VerificationCode;

public class Test {
    public static void main(String[] args) {
        //调用一个函数时期返回指定位数的验证码，每位只能是数字或大小写字母。
        System.out.println(getCode(4));
        System.out.println(getCode(6));

    }

    public static String getCode(int length){
        String code = "";

        for(int i = 0;i < length;i++){
            //随机一个 0 或者 1 或者 2 表示当前位置随机的字符类型。
            int type = (int) (Math.random() * 3);    //[0,1) * 3 => [0,3)  (int) = > 0,1,2
            switch (type){
                case 0:
                    //如果当前位置是数字，则随机生成一个 1 ~ 100 的数，然后拼接。
                    int num = (int) (Math.random() * 10);
                    code += num;
                    break;
                case 1:
                    //如果当前位置是大写字母，则随机生成一个 A ~ Z 的数，然后拼接。
                    int num1 = (int) (Math.random() * 26);  //实际范围是[0，25]
                    char ch = (char) (65 + num1);           //('A' + num1);
                    code += ch;
                    break;
                case 2:
                    //如果当前位置是小写字母，则随机生成一个 a ~ z 的数，然后拼接。
                    int num2 = (int) (Math.random() * 26);
                    char ch1 = (char) (97 + num2);        //('a' + num2);
                    code += ch1;
                    break;
            }
        }

        return code;
    }
}
