package SingletonDesignPattern.StarvingManSingletonPattern;
//将A类定义成饿汉式单例类。
public class A {
    //1,私有化构造器，却博爱单例类对外不能创建出太多对象，单例才有可能性。
    private A(){
    }

    //2.定义一个静态变量，记录本类的唯一对象。
    public static A a = new A();
}

//以上写法为饿汉式单例：拿对象时对象早已创建好了。