package Collection;

import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        //目标：掌握List系列特有的功能
        // 创建集合对象
        List<String> list = new ArrayList<>();
        // 添加元素
        list.add("hello");
        list.add("world");
        list.add("java");
        list.add("world");
        list.add("hello");
        // 获取元素个数
        System.out.println(list.size());
        //删除元素
        list.remove("hello");
        //修改元素
        list.set(0,"java");
        // 获取元素
        System.out.println(list.get(0));
        System.out.println(list.get(1));
    }
}
