package com.github.Lemuen0521;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class UserEnter {
    public static void main(String[] args) {
        //创建User泛型的集合
        ArrayList<User> user = new ArrayList<User>();
        //登录界面
        System.out.println("---------------------------欢迎来到登录系统---------------------------");
        System.out.println("请选择操作 1登录 2注册 3忘记密码");
        Scanner sc = new Scanner(System.in);
        String option = sc.next();
        switch (option) {
            case "1":{
                UserLogin(user);
                break;
            }
            case "2":{
                UserRegister(user);
                break;
            }
            case "3":{
                forgetPassword(user);
                break;
            }
            default:{
                System.out.println("没有这个选项^-^");
            }
        }
    }

    //登录
    public static void UserLogin(ArrayList<User> user) {
        System.out.println("进入登录界面");
        Scanner sc = new Scanner(System.in);
        String name = null;
        String password = null;
        String captcha = null;
        int count = 0;
        loop: while (true) {
            System.out.println("请输入用户名");
            name = sc.next();
            System.out.println("请输入密码");
            password = sc.next();
            String CAPTCHA = CAPTCHA();
            System.out.println(CAPTCHA);
            System.out.println("请输入验证码（区分大小写）");
            captcha = sc.next();
            //是否注册
            for  (int i = 0; i < user.size(); i++) {
                if (user.get(i).getName().equals(name)) {
                    //判断验证码是否准确
                    if (CAPTCHA.equals(captcha)) {
                        //再判断用户名和密码是否正确，有3次机会
                        if (user.get(i).getPassword().equals(password)) {
                            System.out.println("登录成功");
                            //这里应该转学生管理系统了
                            break loop;
                        }
                        System.out.println("用户名或密码有误，请重试");
                        count++;
                        //三次机会
                        if (count == 3) {
                            break loop;
                        }
                    }
                    System.out.println("验证码输入错误，请重试");
                }
            }
            System.out.println("用户名未注册，请先注册");
            break loop;
        }

    }

    //注册
    public static void UserRegister(ArrayList<User> user) {
        System.out.println("开始注册");
        //用户名
        Scanner sc = new Scanner(System.in);
        String name = null;

        loop1: while (true) {
            System.out.println("请输入用户名");
            System.out.println("注：用户名长度必须在3-15位之间\n" + "只能是字母加数字的组合，但是不能是纯数字");
            name = sc.next();
            //用户名长度必须在3-15位之间
            if (name.length() >= 3 && name.length() <= 15) {
                //只能是字母加数字的组合，但是不能是纯数字
                int letterCount = 0;
                int numberCount = 0;
                for (int i = 0; i < name.length(); i++) {
                    if  (name.charAt(i) >= '0' && name.charAt(i) <= '9') {
                        numberCount++;
                    } else if (name.charAt(i) >= 'A' && name.charAt(i) <= 'Z') {
                        letterCount++;
                    } else if (name.charAt(i) >= 'a' && name.charAt(i) <= 'z') {
                        letterCount++;
                    }
                }
                if ((letterCount + numberCount) == name.length() && numberCount != name.length()) {
                    //用户名唯一
                    for (int i = 0; i < user.size(); i++) {
                        if (user.get(i).getName().equals(name)) {
                            System.out.println("用户名已存在，请重新输入");
                        }
                    }
                    System.out.println("√");
                    break loop1;
                }
                System.out.println("用户名不符合规范，请重新输入");
            }
            System.out.println("用户名不符合规范，请重新输入");

        }
        System.out.println("√");

        //密码
        String password = null;
        String password2 = null;
        loop2: while (true) {
            System.out.println("请输入密码");
            password = sc.next();
            System.out.println("再次输入密码");
            password2 = sc.next();
            if (password.equals(password2)) {
                System.out.println("√");
                break loop2;
            } else {
                System.out.println("两次密码前后输入不一致，请重新输入");
            }
        }

        //身份证号
        String idCard = null;
        loop3: while (true) {
            System.out.println("请输入身份证号码");
            idCard = sc.next();
            //长度为18位
            if  (idCard.length() == 18) {
                //不能以0为开头
                if (idCard.charAt(0) != 0) {
                    for (int i = 0; i < (idCard.length()-1); i++) {
                        //前17位全是数字
                        if (idCard.charAt(i) > '0' && idCard.charAt(i) <= '9') {
                            //第18位可以是X、x、数字
                            if (idCard.charAt(17) == 'X'
                                    || idCard.charAt(17) == 'X'
                                    || (idCard.charAt(17) > '0' && idCard.charAt(17) <= '9')){
                                System.out.println("√");
                                break loop3;
                            }
                        }
                    }
                }
            }
            System.out.println("身份证号格式有误，请重新输入");
        }

        //手机号
        String phoneNumber = null;
        loop4: while (true) {
            phoneNumber = sc.next();
            //长度为11位
            if (phoneNumber.length() == 11) {
                //不能以0为开头
                if (phoneNumber.charAt(0) != 0) {
                    //必须都是数字
                    for (int i = 0; i < phoneNumber.length(); i++) {
                        if (phoneNumber.charAt(11) >= '0' && phoneNumber.charAt(11) <= '9') {
                            System.out.println("√");
                            break loop4;
                        }
                    }
                }
            }
            System.out.println("手机号格式有误，请重新输入");
        }

        //注册成功
        User u = new User(name, password, idCard, phoneNumber);
        user.add(u);
        System.out.println("注册成功，请前往登录^-^");
    }

    //忘记密码
    public static void forgetPassword(ArrayList<User> user) {
        System.out.println("进入忘记密码，重置密码界面");
        Scanner sc = new Scanner(System.in);
        String name = null;
        String idCard = null;
        String phoneNumber = null;
        String password = null;
        loop:  while (true) {
            name = sc.next();
            //判断用户名是否存在
            for (int i = 0; i < user.size(); i++) {
                //注册了
                if (user.get(i).getName().equals(name)) {
                    //键盘录入身份证号码和手机号码
                    System.out.println("请输入身份证号");
                    idCard = sc.next();
                    System.out.println("请输入手机号码");
                    phoneNumber = sc.next();
                    //判断当前用户的身份证号码和手机号码是否一致
                    if (idCard.equals(user.get(i).getIdCard()) && phoneNumber.equals(user.get(i).getPhoneNumber())) {
                        //一致
                        System.out.println("请输入新密码");
                        password = sc.next();
                        break loop;
                    }
                    //不一致
                    System.out.println("账号信息不匹配，修改失败");
                    break loop;
                }
            }
            System.out.println("用户名未注册，请先注册");
            break loop;
        }
    }

    //验证码
    public static String CAPTCHA() {
        char[] number = new char[10];
        char[] lowerCaseLetters = new char[26];
        char[] upperCaseLetters = new char[26];
        for (int i = 0; i < 10; i++) {
            number[i] = (char) ('1' + i);
        }
        for (int i = 0; i < 26; i++) {
            lowerCaseLetters[i] = (char) ('a' + i);//也可以写成chs[i]=(char)(97 + i);
            upperCaseLetters[i] = (char) ('A' + i);//也可以写成chs[i]=(char)(65+i-26);
        }
        //创建验证码数组
        StringBuilder result = new StringBuilder(5);
        Random r = new Random();
        //随机生成数字的位置
        int numberIndex = r.nextInt(5);
        //循环填充验证码
        for (int i = 0; i < 5; i++) {
            //填充前四位
            if (i != numberIndex) {
                //分类抽数字
                int classify = r.nextInt(0, 2);
                int index = r.nextInt(0, 26);
                if (classify == 0) {
                    result.append(lowerCaseLetters[index]);
                } else if (classify == 1) {
                    result.append(upperCaseLetters[index]);
                }
            } else {
                int index = r.nextInt(0, 10);
                result.append(number[index]);
            }
        }
        return result.toString();
    }
}
