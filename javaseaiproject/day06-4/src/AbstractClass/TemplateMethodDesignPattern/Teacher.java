package AbstractClass.TemplateMethodDesignPattern;

public class Teacher extends People{
    /*public final void write(){
        System.out.println("\t\t\t《我的爸爸》");
        System.out.println("我的爸爸是一个好人。");
        System.out.println("他很爱我。");
     */

    @Override
    public void read(){
        System.out.println("他是一个伟大的人。");
    }
}
