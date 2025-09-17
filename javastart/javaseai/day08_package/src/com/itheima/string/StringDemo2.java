package com.itheima.string;

public class StringDemo2 {
    public static void main(String[] args) {
        String s = "heima java";
        //获取字符串的长度
        System.out.println(s.length());

        //获取某个索引处的字符
        System.out.println(s.charAt(1));

        //字符串的遍历
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            System.out.println(ch);
        }
        System.out.println("--------------------------------");
        //字符串的遍历
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            System.out.println(chars[i]);
        }
        System.out.println("--------------------------------");
        //内容比较
        String s1 = new String("heima");
        String s2 = new String("heima");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));
        System.out.println("--------------------------------");
        //内容比较忽略大小写
        String c1 = "34Aefg";
        String c2 = "34aefg";
        System.out.println(c1.equals(c2));
        System.out.println(c1.equalsIgnoreCase(c2));
        System.out.println("--------------------------------");
        //截取字符串内容
        String s3 = "Java是最好的编程语言";
        System.out.println(s3.substring(0, 8));
        System.out.println("--------------------------------");
        //字符串内容替换并返回
        String info = "这个电影简直是个垃圾，垃圾电影";
        System.out.println(info.replace("垃圾", "**"));
        System.out.println("--------------------------------");
        //判断是否包含某个关键字
        String info2 = "Java是最好的编程语言";
        System.out.println(info2.contains("JAVA"));
        System.out.println(info2.contains("Java"));
        System.out.println("--------------------------------");
        //判断字符串开头，用来判断形式
        String rs4 = "张三丰";
        System.out.println(rs4.startsWith("张"));
        System.out.println(rs4.startsWith("沈"));
        System.out.println("--------------------------------");
        //分割字符串，放到某一个字符串数组中返回
        String rs5 = "蔡徐坤，范丞丞，陈立农，黄明昊";
        String[] names = rs5.split("，");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
    }
}
