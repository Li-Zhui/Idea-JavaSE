package Exception;


/**
 * 自定义运行时异常
 * 1.继承 RuntimeException
 * 2.重写构造方法
 * 3.哪里需要这个异常，就throw这个异常
 */


public class AgeRuntimeException extends RuntimeException{
    public AgeRuntimeException(String message) {
        super(message);
    }
}
