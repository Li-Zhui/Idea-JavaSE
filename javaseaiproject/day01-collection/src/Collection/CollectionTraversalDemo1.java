package Collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class CollectionTraversalDemo1 {
    public static void main(String[] args) {
        //目标：掌握Collection的遍历方式一：迭代器遍历
        Collection<String> names = new ArrayList<>();
        names.add("莱德利基");
        names.add("耶塞尔");
        names.add("赫尔米斯");
        names.add("维森");
        System.out.println(names);

        //1.获取这个集合的迭代器对象
        Iterator<String> it = names.iterator();

        //2.使用while循环遍历集合
        while (it.hasNext()) {
            String name = it.next();
            System.out.println(name);
        }
    }
}
