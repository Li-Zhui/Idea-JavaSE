package String.DevelopVerificationCodes;

public class Test {
    public static void main(String[] args) {
        //目标：生成一个指定位数的验证码返回，每位可能是大小写字母或者数字。
        String code = getCode(4);
        System.out.println(code);
        System.out.println(getCode(89));
    }

    public static String getCode(int n){
        //1.创建一个字符串，里面保存了数字、大小写字母、特殊字符。
        String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789abcdefghijklmnopqrstuvwxyz";
        //2.创建一个字符串，用于保存生成的验证码。
        String code = "";
        //3.循环n次，每次随机生成一个字符，并拼接。
        for(int i = 0; i < n; i++){
            //4.生成随机索引值。
            int index = (int)(Math.random() * str.length());  //(int)[0，49.99...)
            //5.根据索引值，获取字符。
            char ch = str.charAt(index);
            //6.拼接字符。
            code += ch;
        }
        //7.返回验证码。
        return code;
    }
}
