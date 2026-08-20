package com.rebing.list;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String []args){
        //创建队列
        LinkedList<String> queue = new LinkedList<>();
        //基于先进先出后进后出的特点：在头部移除元素，在尾部增加元素
        queue.addLast("第一个人");
        queue.addLast("第二个人");
        queue.addLast("第三个人");
        queue.addLast("第四个人");

        System.out.println(queue);
        //出队
        queue.removeFirst();
        queue.removeFirst();
        System.out.println(queue);

        System.out.println("=============================");
        //实现栈,先进后出添加元素删除元素都在头部操作
        LinkedList<String> stack = new LinkedList<>();
        stack.addFirst("第一颗子弹");
        stack.addFirst("第二颗子弹");
        stack.addFirst("第三颗子弹");
        stack.addFirst("第四颗子弹");

        stack.removeFirst();
        System.out.println(stack);
    }
}
