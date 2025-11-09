package SingletonDesignPattern.StarvingManSingletonPattern;
/*设计模式：一个问题的最优解法。
  单例设计模式：确保某个类只能创建一个对象。
 */

/*饿汉式单例实现步骤：
  1.把类的构造器私有。
  2.定义一个类变量记住类的一个对象。
  3.定义一个类方法，返回对象。
 */
public class Test {
    public static void main(String[] args) {
        A a1 = A.a;
        A a2 = A.a;
        System.out.println(a1);  //打印出a1的地址。
        System.out.println(a2);  //打印出a2的地址。
        System.out.println(a1 == a2);  //打印并比较a1与a2的地址是否相同。

        //A.a = null;  //把类A的唯一对象干掉了。
        //System.out.println(A.a);

        /*解决方法：
          a.用final修饰：public static final A a = new A();
          b.将对象a私有化：private static A a = new A();
          c.用静态代码块：static{ a = new A(); }。
         */
    }
}
//饿汉：第一次拿对象速度快。但如果只用类名调用其中的静态方法，不需要对象的情况下，还是会自动创建对象。
//懒汉：第一次拿对象速度慢，但如果只用类名调用其中的静态方法，不需要对象的情况下，则永远不会创建对象。