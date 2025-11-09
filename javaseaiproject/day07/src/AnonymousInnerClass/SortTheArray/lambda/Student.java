package AnonymousInnerClass.SortTheArray.lambda;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
//@Data重写了toString()方法，打印对象时会打印对象的所有属性。
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private String name;
    private int age;
    private double height;
    private char sex;
}