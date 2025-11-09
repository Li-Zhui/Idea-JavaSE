package AnonymousInnerClass.SortTheArray;

import java.util.Arrays;
import java.util.Comparator;

public class Test {
    //目标：完成数组排序，理解其中匿名内部类的用法。
    //准备一个学生类的数组，存放6个学生对象。
    public static void main(String[] args) {
        Student[] students = new Student[6];
        students[0] = new Student("成龙", 18, 182.43, '男');
        students[1] = new Student("王强", 19, 179.87, '男');
        students[2] = new Student("吴亚族", 17, 165.34, '女');
        students[3] = new Student("周橍罚", 18, 175.54, '男');
        students[4] = new Student("王小虎", 17, 170.23, '男');
        students[5] = new Student("赵天成", 17, 170.23, '男');

        //需求：按年龄升序排序。可以调用sun公司写好的API直接对数组进行顺序。
        //public static void sort(int[] a)
        //Arrays.sort(students);这样直接排不知道按照学生对想的什么来排就会崩。

        //应该用下面这个：
        //public static void sort(T[] a,Comparator<T> c)
        //    参数一：代表需要排序的数组。
        //    参数二：给sort方法声明一个比较器对象（指定排序的规则）。

        //sort方法会调用匿名内部类的compare方法，对数组中的学生对象进行两两比较，从而实现排序。
        Arrays.sort(students,new Comparator<Student>() {
            @Override
            public int compare(Student o1, Student o2){
                //排序规则：
                //如果认为左边对象大于右边对象：返回正整数。
                //如果认为左边对象小于右边对象：返回负整数。
                //如果认为左边对象等于右边对象：返回0整数。

                //按照年龄升序排序。
                return o1.getAge() - o2.getAge();
            }
        });

        //遍历数组中的学生对象并输出。
        for(int i = 0; i < students.length; i++){
            Student s = students[i];
            System.out.println(s);
        }

    }

}
