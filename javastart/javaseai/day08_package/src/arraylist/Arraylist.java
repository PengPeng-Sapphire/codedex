package arraylist;

import java.beans.JavaBean;
import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add("heima");
        list.add("heima");
        list.add(666);
        System.out.println(list);

        //<约束类型>
        ArrayList<String> list1 = new ArrayList<String>();

        //指定位置添加
        list.add(1,"MySQL");
        System.out.println(list);

        //获取指定位置
        System.out.println(list.get(1));

        //集合中元素个数
        System.out.println(list.size());

        //删除指定索引元素并返回被删除的元素
        System.out.println(list.remove(1));
        System.out.println(list);

        //删除指定元素，返回值为boolean类型
        //默认删除第一次出现的
        System.out.println(list.remove("heima"));
        System.out.println(list);

        //修改指定位置的值，并返回被修改前的值
        System.out.println(list.set(1, "JAVA"));
        System.out.println(list);



    }
}
