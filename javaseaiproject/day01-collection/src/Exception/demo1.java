package Exception;

//目标：认识自定义编译时异常
//需求：我们公司的系统只要收到了年龄小于一岁或者大于200岁就是一个非法异常

public class demo1 {
    public static void main(String[] args){
        System.out.println("程序开始");
        try {
            saveAge(300);
            System.out.println("成功了");
        } catch (AgeException e) {
            e.printStackTrace();
            System.out.println("失败了");
        }
        System.out.println("程序结束");
    }

    public static void saveAge(int age)throws AgeException{
        if(age < 1 || age > 200){
            //年龄非法：抛出去一个异常返回
            throw new AgeException("年龄非法 age 不能低于一岁或高于200岁");
        }else{
            System.out.println("年龄合法");
        }
    }
}
