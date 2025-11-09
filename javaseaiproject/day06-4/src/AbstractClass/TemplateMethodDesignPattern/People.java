package AbstractClass.TemplateMethodDesignPattern;

public abstract class  People {
    //1.模板方法设计模式。
    public final void  write()
    {
        System.out.println("\t\t\t《我的爸爸》");
        System.out.println("我的爸爸是一个好人。");
        //2.模板方法知道子类一定要写中间的内容，但是不知道子类写什么内容。
        //是以父类定义一个抽象方法，具体的实现交给子类来重写正文。
        read();
        System.out.println("他很爱我。");
    }

    public abstract void read();
}
