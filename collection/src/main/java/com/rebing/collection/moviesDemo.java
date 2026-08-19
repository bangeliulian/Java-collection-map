package com.rebing.collection;

import com.rebing.entity.movies;
import java.util.ArrayList;
import java.util.Collection;

public class moviesDemo {
    public static void main(String[] args){
        Collection<movies> list = new ArrayList<>();
        list.add(new movies("电影一","小a",9));
        list.add(new movies("电影二","小b",9));
        list.add(new movies("电影二","小c",9));
        for(movies mo:list) {
            System.out.println("片名:"+mo.getName());
            System.out.println("演员:"+mo.getActorName());
            System.out.println("评分:"+mo.getScore());
            System.out.println("===============================");
        }
    }
}
