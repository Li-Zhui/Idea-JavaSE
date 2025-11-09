package SingletonDesignPattern.LazyManSingletonPattern;
/*设计模式：一个问题的最优解法。
  单例设计模式：确保某个类只能创建一个对象。
 */

/*懒汉式单例实现步骤：
  1.把类的构造器私有。
  2.定义一个静态变量用于存储对象。
  3.提供一个静态方法，保证返回的是同一个对象。
 */
public class Test {
    public static void main(String[] args) {
        B b1 = B.getObject();
        System.out.println(b1);
        B b2 = B.getObject();
        System.out.println(b2);
        System.out.println(b1 == b2);

    }
}
//饿汉：第一次拿对象速度快。但如果只用类名调用其中的静态方法，不需要对象的情况下，还是会自动创建对象。
//懒汉：第一次拿对象速度慢，但如果只用类名调用其中的静态方法，不需要对象的情况下，则永远不会创建对象。