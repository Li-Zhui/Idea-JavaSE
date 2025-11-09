package Interface.InformationManagementOfClassStudents;

public class ClassDataInterImpl2 implements ClassDataInter{

    @Override
    public void printAllStudentInfos(Student[] students) {
        int schoolboyCount = 0;
        int schoolgirlCount = 0;
        System.out.println("===全班所有学生信息如下===");
        for(int i = 0; i < students.length; i++){
            if(students[i].getSex() == '男'){
                schoolboyCount++;
            }else{
                schoolgirlCount++;
            }
            System.out.println("姓名：" + students[i].getName() + " \t性别：" + students[i].getSex() + " \t分数：" + students[i].getScore());
        }
        System.out.println("男生人数：" + schoolboyCount);
        System.out.println("女生人数：" + schoolgirlCount);
    }

    @Override
    public void printClassAverage(Student[] students) {
        double sum = 0;
        double average = 0;
        double max = students[0].getScore();
        double min = students[0].getScore();
        for(Student student : students){
            sum += student.getScore();
            if(student.getScore() > max){
                max = student.getScore();
            }
            if(student.getScore() < min){
                min = student.getScore();
            }
        }
        average = sum / students.length - 2;
        System.out.println("最高分：" + max);
        System.out.println("最低分：" + min);
        System.out.println("去掉最高分和最低分后的平均分：" + average);
    }
}
