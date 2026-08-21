package com.rebing.DouDizhu;

public class Card {
    private String numbers;
    private String huase;
    private int size;

    public Card(String numbers, String huase, int size) {
        this.numbers = numbers;
        this.huase = huase;
        this.size = size;
    }

    public String getNumbers() {
        return numbers;
    }

    public void setNumbers(String numbers) {
        this.numbers = numbers;
    }

    public String getHuase() {
        return huase;
    }

    public void setHuase(String huase) {
        this.huase = huase;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public Card() {
    }

    @Override
    public String toString() {
        return numbers+huase ;
    }
}
