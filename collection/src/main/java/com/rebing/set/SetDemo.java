package com.rebing.set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {
        //创建set对象，Set是一个接口不能直接创建，需要创建一个他实现类的对象
        //HashSet，无序去重无索引
        //LinkedHashSet:有序去重无索引
        //TreeSet：排序去重无索引
        Set<String> set = new TreeSet<>();
        set.add("888");
        set.add("666");
        set.add("444");
        set.add("000");
        set.add("331");
        set.add("444");
        set.add("123");
        set.add("111");
        System.out.println(set);
    }
}
