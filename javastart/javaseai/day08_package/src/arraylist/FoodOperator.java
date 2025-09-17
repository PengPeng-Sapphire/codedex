package arraylist;

import java.util.ArrayList;
import java.util.Scanner;

public class FoodOperator {
    //1.定义一个ArrayList集合对象，负责存储菜品对象信息
    private ArrayList<Food> foodList = new ArrayList<>();
    //foodlist = []
    //上架菜品功能
    public void addFood(){
        //创建一个菜品对象，封装上架的菜品信息
        Food f = new Food();
        //录入菜品信息
        Scanner sc = new Scanner(System.in);
        System.out.println("请您输入菜品名称");
        String name = sc.next();
        f.setName(name);

        System.out.println("请您输入菜品价格");
        double price = sc.nextDouble();
        f.setPrice(price);

        System.out.println("请您输入菜品描述");
        String desc = sc.next();
        f.setDesc(desc);
        //存入集合
        foodList.add(f);
        System.out.println("上架成功");
    }
    //展示菜品
    public void showAllFoods(){
        if(foodList.size() == 0)
            return;
        for (int i = 0; i < foodList.size(); i++) {
            Food f = foodList.get(i);
            System.out.println(f.getName());
            System.out.println(f.getPrice());
            System.out.println(f.getDesc());
            System.out.println("-----------------");
        }
    }
    //展示操作页面
    public void start(){
        while (true) {
            System.out.println("请选择功能");
            System.out.println("1.上架功能");
            System.out.println("2.展示菜品");
            System.out.println("3.退出");
            Scanner sc = new Scanner(System.in);
            System.out.println("请选择你的操作");
            String command = sc.next();
            switch(command){
                case "1":
                    addFood();
                    break;
                case "2":
                    showAllFoods();
                    break;
                case "3":
                    return;
                default:
                    System.out.println("命令不存在");
            }
        }

    }
}
