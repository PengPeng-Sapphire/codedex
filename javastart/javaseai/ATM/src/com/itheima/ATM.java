package com.itheima;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class ATM {
    private Scanner sc = new Scanner(System.in);
    //处理多个账户，设置一个容器
    private ArrayList<Account> accounts =new ArrayList<>();
    //启动ATM系统，展示欢迎界面
    private Account loginAcc;//记住登录后的账户
    public void start(){
        while (true) {
            System.out.println("欢迎您使用ATM系统");
            System.out.println("1.用户登录");
            System.out.println("2.用户开户");
            System.out.println("请选择");
            int command = sc.nextInt();
            switch(command){
                case 1:
                    //用户登录
                    login();
                    break;
                case 2:
                    //用户开户
                    createAccount();
                    break;
                default:
                    System.out.println("没有该操作");

            }
        }


    }
    /** 展示登录后的操作界面*/
    private void showUserCommand(){
        while (true) {
            System.out.println( loginAcc.getUserName() + "您可以选择如下功能");
            System.out.println("1.查询");
            System.out.println("2.存款");
            System.out.println("3.取款");
            System.out.println("4.转账");
            System.out.println("5.密码修改");
            System.out.println("6.退出");
            System.out.println("7.注销账户");
            int command = sc.nextInt();
            switch(command){
                case 1:

                    break;
                    case 2:
                        break;
                        case 3:
                            break;
                            case 4:
                                break;
                                case 5:
                                    break;
                                    case 6:
                                        break;
                                        case 7:
                                            break;
                default:
                    System.out.println("当前选择的操作不存在");

            }
        }


    }
    private void showLoginAccount(){
        System.out.println("卡号" +loginAcc.getCarId());
    }
    /** 用户开户操作 */
    //私有
    private void createAccount(){
        System.out.println("===系统开户操作===");
        //1.创建账户对象，用于封装用户的开户信息
        Account acc = new Account();
        //2.需要用户输入自己的开户信息，复制给账户对象
        System.out.println("请输入账户名称");
        String name = sc.next();
        acc.setUserName(name);
        while (true) {
            System.out.println("请输入您的性别");
            //charAt返回特定位置的字符
            char sex =  sc.next().charAt(0);
            if (sex ==  '男' || sex == '女') {
                acc.setSex(sex);
                break;
            }else {
                System.out.println("您输入的性别有误");
            }
        }
        while (true) {
            System.out.println("请您输入您的账户密码");
            String passWord = sc.next();
            System.out.println("请输入以确认您的密码");
            String okPassWord = sc.next();
            if (passWord.equals(okPassWord)) {
                acc.setPassWord(passWord);
                break;
            }else {
                System.out.println("您输入的密码不一致，请重新输入您的密码");
            }
        }
        System.out.println("请您输入您的取现额度");
        double limit = sc.nextDouble();
        acc.setLimit(limit);

        //为账户生成卡号，不能与其他账户重复
        String newCardId = createCardId();
        acc.setCarId(newCardId);

        //3.将这个账户对象，存入到账户集合中去
        accounts.add(acc);
        System.out.println(acc.getUserName() + "您的账户创建成功" +acc.getCarId());

    }

    //用户登录
    private void login(){
        System.out.println("==系统登录==");
        if(accounts.size() == 0){
            System.out.println("当前没有账户，请先进行开户");
            return;//直接跳出登录操作
        }
        //2.存在账户对象
        while (true) {
            System.out.println("请您输入卡号");
            String cardId = sc.next();
            Account acc = getAccountByCardId(cardId);
            if(acc == null){
                System.out.println("输入的登录卡号不存在");
            }else {
                //输入密码
                while (true) {
                    System.out.println("请您输入密码");
                    String passWord = sc.next();
                    if(passWord.equals(acc.getPassWord())){
                        System.out.println("恭喜您" + acc.getUserName() + "登录成功" + acc.getCarId());
                        loginAcc = acc;
                    }else {
                        System.out.println("您输入的密码不正确");
                    }
                }
            }
        }
    }
//   返回一个8位数字的卡号
    private String createCardId(){
        //1. 定义一个String类型的变量记住8位数字作为一个卡号
        //2. 循环8次，每次产生一个随机数给cardId
        Random r =new Random();
        while (true) {
            String cardId = "";
            for (int i = 0; i < 8; i++) {
                int data = r.nextInt(10);
                cardId += data;
            }
            //判断是否重复
            Account acc = getAccountByCardId(cardId);
            if(acc == null){
                //没有重复
                return cardId;
            }
        }


    }
    //根据卡号返回账户对象 accounts
    private Account getAccountByCardId(String cardId){
        for (int i = 0; i < accounts.size(); i++) {
            Account acc = accounts.get(i);
            //判断是否是要找的
            if(acc.getCarId().equals(cardId)){
                return acc;
            }
        }
        //不存在
        return null;
    }

}
