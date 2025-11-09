package Collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CollectionDemo {
    public static void main(String[] args) {
        //目标：搞清楚Collection集合的整体特点

        //1.List家族的集合:有序、有索引、可重复
        List<String> list = new ArrayList<>();
        list.add("hello");
        list.add("java");
        list.add("java");  //可重复
        System.out.println(list);  //有序
        String rs = list.get(0);  //有索引
        System.out.println(rs);


        //2.Set家族的集合:无序、无索引、不可重复
        Set<String> set = new HashSet<>();
        set.add("hello");
        set.add("java");
        set.add("java");  //两个相同的元素都添加后只显示一个元素（不重复）
        System.out.println(set);
    }
}
