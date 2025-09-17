package com.itheima.string;

import java.util.Random;

public class StringTest5 {
  public static void main(String[] args){
      System.out.println(createCode(4));
      System.out.println(createCode(5));
  }

  public static String createCode(int n){
      //记住最终产生的随机验证码
      //记住可能用到的全部字符

      String code = "";
      String data = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
      Random r = new Random();
      //定义循环产生霉味随机字符
      for(int i = 0; i < n; i++){
          //随机一个字符范围内的索引
          int index = r.nextInt(data.length());
          //根据随机数提取字符
          code += data.charAt(index);

      }

      return code;
  }
}
