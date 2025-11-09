package Interface.InformationManagementOfClassStudents;

/*需求：请设计一个班级学生的管理信息模块，要求如下：
  学生的数据有：姓名，性别，成绩。
  功能1.需求打印出全班学生的信息。
  功能2.需求打印出全班同学的平均成绩。
 */

/*要求：系统可以灵活地切换以下两种方案：
  第一套：能打印出全班学生的信息；能打印班级全部学生的平均分。
  第二套：能打印出全班学生的信息（包含男女人数）；能打印班级全部学生的平均分（要求去掉最高分、最低分）。
 */

public class Test {
    public static void main(String[] args) {
        /*1,定义学生类，创建学生对象，才能交给别人处理学生的数据。
          2.准备学生数据，目前我们自己造一些测试数据。
         */
        Student[] s1 = new Student[10];
        s1[0] = new Student("小王", '男', 90);
        s1[1] = new Student("小李", '女', 80);
        s1[2] = new Student("小张", '男', 70);
        s1[3] = new Student("小赵", '女', 60);
        s1[4] = new Student("小钱", '男', 50);
        s1[5] = new Student("小孙", '女', 40);
        s1[6] = new Student("小李", '男', 30);
        s1[7] = new Student("小王", '女', 20);
        s1[8] = new Student("小赵", '男', 10);
        s1[9] = new Student("小钱", '女', 0);

        //3,提供两套业务实现方案，支持灵活切换（解耦合）。
        //   --定义一个接口（规范思想），必须完成打印学生信息，打印平均分。
        //   --定义第一套实现类，实现接口，完成打印学生信息，打印平均分。
        //   --定义第二套实现类，实现接口，完成打印学生信息（包括男女人数），打印平均分（去掉最高分和最低分）。

        System.out.println("----------第一套方案：");
        ClassDataInter cdi = new ClassDataInterImpl1();
        cdi.printAllStudentInfos(s1);
        cdi.printClassAverage(s1);
        System.out.println("----------第二套方案：");
        cdi = new ClassDataInterImpl2();
        cdi.printAllStudentInfos(s1);
        cdi.printClassAverage(s1);

    }
}
