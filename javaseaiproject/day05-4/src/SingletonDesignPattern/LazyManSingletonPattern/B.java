package SingletonDesignPattern.LazyManSingletonPattern;
//将B定义为懒汉式单例类
public class B {
    private static B b;
    //引用数据类型的默认值是null，引用变量本身存储在栈中，未初始化时其值为 null。null表示引用变量不指向任何对象，堆中没有为该对象分配空间。

    //g构造器私有化。
    private B(){
    }

    public static B getObject(){
        //判断对象是否为null，为null则创建对象。
        //当b == null时，说明此时为第一次真正创建对象。
        if(b == null){
            b = new B();
        }
        //如果为第一次，则创建真正的对象。

        return b;
        //否则返回对象。（第二次及以上才会直接返回对象，且此时对象b已经真正创建）
    }

}

//以上代码为懒汉式单例：用对象时，对象才创建好。