package arraylist;

import java.util.ArrayList;

public class ArrayListTest2 {
    public static void main(String[] args) {
        //ArrayList实现批量删除
        ArrayList<String> list = new ArrayList<String>();
        list.add("Java入门");
        list.add("宁夏枸杞");
        list.add("黑枸杞");
        list.add("人字拖");
        list.add("特级枸杞");
        list.add("枸杞子");
        System.out.println(list);

        //删除包含枸杞的数据
//        for (int i = 0; i < list.size(); i++) {
//            //取出
//            String ele = list.get(i);
//            //判断
//            if(ele.contains("枸杞")){
//                list.remove(i);
//                //删除数据后，后面的数据就会向前移动，所以让i后退一步
//                i--;
//            }
//        }
        //从后开始遍历
        for(int i = list.size()-1; i >= 0 ; i--){
            String ele = list.get(i);
            //判断
            if(ele.contains("枸杞")){
                list.remove(i);

            }
        }

        System.out.println(list);


    }
}
