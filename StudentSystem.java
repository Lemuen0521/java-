package com.github.Lemuen0521;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentSystem {
    public static void main(String[] args) {
        //创建Student泛型的集合
        ArrayList<Student> student = new ArrayList<Student>();
        //tips：选中需要循环的代码Ctrl+Alt+T 选择操作
        //给循环起一个名，这样在使用break时可以指定退出的循环
        loop: while (true) {
            //主界面
            System.out.println("---------------------------学生管理系统---------------------------");
            System.out.println("1：添加");
            System.out.println("2：删除");
            System.out.println("3：修改");
            System.out.println("4：查询");
            System.out.println("5：退出");
            System.out.println("请输入您的选择");

            //用户输入选择
            Scanner sc = new Scanner(System.in);
            String choose = sc.next();

            //分类选择
            //选择switch的原因：switch和if一样，用来判断，switch是在多个条件中选择一个时会用到，而if大多是范围判断
            switch (choose) {
                case "1": {
                    addStudent(student);
                    break;
                }
                case "2":{
                    deleteStudent(student);
                    break;
                }
                case "3":{
                    updateStudent(student);
                    break;
                }
                case "4":{
                    queryStudent(student);
                    break;
                }
                case "5": {
                    System.out.println("退出页面");
                    break loop;
                    //还有一种停止方式是直接暂停虚拟机，该操作类似于点击×关闭
                    //System.exit(status:0);
                }
                default:
                    System.out.println("没有这个选项^-^");
            }
        }
    }

    //添加学生信息
    public static  void addStudent(ArrayList<Student> student) {
        System.out.println("添加学生信息");
        Scanner sc = new Scanner(System.in);
        //在循环外面new，省内存
        String id = null;
        String name = null;
        int age = 0;
        String address = null;
        loop: while (true) {
            System.out.println("请输入学生ID");
            id = sc.next();
            for (int i = 0; i < student.size(); i++) {
                if (student.get(i).getId().equals(id)) {
                    System.out.println("学生ID已存在，请重新输入学生ID");
                    id = sc.next();
                }
            }
            System.out.println("请输入学生姓名");
            name = sc.next();
            System.out.println("请输入学生年龄");
            age = sc.nextInt();
            System.out.println("请输入学生家庭地址");
            address = sc.next();
            Student stu = new Student(name, id, age, address);
            student.add(stu);
            System.out.println("数据添加完成，是否继续录入？输入1为是，输入0为否");
            String choice = sc.next();
            switch (choice) {
                case "1":
                    break loop;
                case "0":
                    break;
                default:
                    System.out.println("这素在？");
            }
        }
    }

    //删除学生信息
    public static  void deleteStudent(ArrayList<Student> student) {
        System.out.println("删除学生信息");
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int index = getIndex(student, id);
        if (index >= 0) {
            System.out.println(student.get(index).getId() + "信息删除完成");
            student.remove(index);
            return;
        }
        System.out.println("请检查ID，学生信息不存在");
    }

    //修改学生信息
    public static  void updateStudent(ArrayList<Student> student) {
        System.out.println("修改学生信息");
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int index = getIndex(student, id);
        if (index >= 0) {
            System.out.println("请输入学生姓名");
            String name = sc.next();
            student.get(index).setName(name);
            System.out.println("请输入学生年龄");
            int age = sc.nextInt();
            student.get(index).setAge(age);
            System.out.println("请输入学生家庭地址");
            String address = sc.next();
            student.get(index).setAddress(address);
            System.out.println(student.get(index).getId() + "信息修改完成");
            student.remove(index);
            return;
        }
        System.out.println("请检查ID，学生信息不存在");
    }

    //查询学生信息
    public static  void queryStudent(ArrayList<Student> student) {
        System.out.println("查询学生信息");
        //如果没有学生信息
        if (student.size() == 0) {
            System.out.println("当前无学生信息，请添加后再查询");
            return;
        }
        //打印表头数据
        System.out.println("id\t姓名\t年龄\t家庭住址");
        for (int i = 0; i < student.size(); i++) {
            Student s = student.get(i);
            System.out.println(s.getId() + "\t" + s.getName() + "\t" + s.getAge() + "\t" + s.getAddress());
        }

    }

    //通过id获取索引
    public static int getIndex(ArrayList<Student> student, String id) {
        for (int i = 0; i < student.size(); i++) {
            if (student.get(i).getId().equals(id)) {
                return i;
            }
        }
        return -1;
    }
}
