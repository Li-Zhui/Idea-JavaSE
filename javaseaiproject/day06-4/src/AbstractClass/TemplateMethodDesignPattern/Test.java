package AbstractClass.TemplateMethodDesignPattern;
/*模板方法设计模式：提供一个方法作为完成某类功能的模板，
  模板方法封装了每个实现步骤，但允许了子类提供特定步骤的实现。
 */

//抽象类只是提升代码性能和优雅的手段，可以不使用。

//目标：理解抽象类的使用场景之一：模板方法设计模式。
public class Test {
    public static void main(String[] args) {
        //学生和老师要写一篇文章：《我的爸爸》。
        //第一段都是一样的： abcd。
        //第二段不一样，老师和学生不一样。
        //第三段是一样的：efg。
        //解决：抽出一个父类，父类中抽出一个模板方法。
        People people = new Teacher();
        people.write();
        people = new Student();
        people.write();

        //模板方法设计模式可以：提高代码的复用，并简化字类设计。
    }
}


//多学一招：用final关键字修饰模板方法（防止规定好的模板方法被子类覆盖）。