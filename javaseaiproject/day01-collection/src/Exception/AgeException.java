package Exception;


/**
 * 自定义编译时异常
 * 1.继承 Exception
 * 2.重写构造方法
 * 3.哪里需要这个异常，就throw这个异常
 */

public class AgeException extends Exception {
    public AgeException(String message) {
        super(message);
    }
}
