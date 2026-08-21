package com.rebing.DouDizhu;

import java.util.ArrayList;
import java.util.List;

public class Room {
    List<Card> Cards = new ArrayList<>();
    public Room(){
        String []huase = {"♠", "♥", "♣", "♦"};
        String []numbers = {"3","4","5","6","7","8","9","10","J","Q","K","A","2"};
        int size = 1;
        for (String number : numbers) {
            size++;
            for (String s : huase) {
                Card card = new Card(number,s,size);
                Cards.add(card);
            }
        }
        Card card1 = new Card("☺","☺",++size);
        Card card2 = new Card("☢","☢",++size);
        Cards.add(card1);
        Cards.add(card2);
        System.out.print(Cards);
    }
}
