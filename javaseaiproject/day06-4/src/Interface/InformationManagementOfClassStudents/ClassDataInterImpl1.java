package Interface.InformationManagementOfClassStudents;

public class ClassDataInterImpl1 implements ClassDataInter{

    @Override
    public void printAllStudentInfos(Student[] students) {
        System.out.println("===全班所有学生信息如下===");
        for (Student student : students){
            System.out.println("姓名：" + student.getName() + " \t性别：" + student.getSex() + " \t分数：" + student.getScore());
        }
    }

    @Override
    public void printClassAverage(Student[] students) {
        double sum = 0;
        double average = 0;
        for (Student student : students){
            sum += student.getScore();
        }
        average = sum / students.length;
        System.out.println("全班平均分是：" + average);
    }
}
