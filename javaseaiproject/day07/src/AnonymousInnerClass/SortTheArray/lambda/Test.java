package AnonymousInnerClass.SortTheArray.lambda;

//用Lambda表达式简化实例。

import AnonymousInnerClass.SortTheArray.Student;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        AnonymousInnerClass.SortTheArray.Student[] students = new AnonymousInnerClass.SortTheArray.Student[6];
        students[0] = new AnonymousInnerClass.SortTheArray.Student("成龙", 18, 182.43, '男');
        students[1] = new AnonymousInnerClass.SortTheArray.Student("王强", 19, 179.87, '男');
        students[2] = new AnonymousInnerClass.SortTheArray.Student("吴亚族", 17, 165.34, '女');
        students[3] = new AnonymousInnerClass.SortTheArray.Student("周橍罚", 18, 175.54, '男');
        students[4] = new AnonymousInnerClass.SortTheArray.Student("王小虎", 17, 170.23, '男');
        students[5] = new AnonymousInnerClass.SortTheArray.Student("赵天成", 17, 170.23, '男');


        /*Arrays.sort(students,new Comparator<AnonymousInnerClass.SortTheArray.Student>() {
         *  @Override
         *  public int compare(AnonymousInnerClass.SortTheArray.Student o1, AnonymousInnerClass.SortTheArray.Student o2){
         *      return o1.getAge() - o2.getAge();
         *  }
         * });
         */


        //Arrays.sort(students,(o1, o2)->{
        // return o1.getAge() - o2.getAge();
        // });


        Arrays.sort(students,(o1, o2)-> o1.getAge() - o2.getAge());

        for(int i = 0; i < students.length; i++){
            Student s = students[i];
            System.out.println(s);
        }

    }

}
