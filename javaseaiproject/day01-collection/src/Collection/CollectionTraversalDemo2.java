package Collection;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionTraversalDemo2 {
    public static void main(String[] args) {
        //目标：掌握Collection的遍历方式三：Lambda表达式遍历
        Collection<String> names = new ArrayList<>();
        names.add("莱德利基");
        names.add("耶塞尔");
        names.add("赫尔米斯");
        names.add("维森");
        System.out.println(names);


//        names.forEach(new Consumer<String>() {
//            @Override
//            public void accept(String s) {
//                System.out.println(s);
//            }
//        });

        //第一重简化
//        names.forEach(s -> System.out.println(s));

        //第二重简化
        names.forEach(System.out::println);
    }
}
