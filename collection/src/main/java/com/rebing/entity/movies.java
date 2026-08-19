package com.rebing.entity;

public class movies {

    private String name;
    private String actorName;
    private int score;

    @Override
    public String toString() {
        return "movies{" +
                "name='" + name + '\'' +
                ", actorName='" + actorName + '\'' +
                ", score=" + score +
                '}';
    }

    public movies() {
    }

    public movies(String name, String actorName, int score) {
        this.name = name;
        this.actorName = actorName;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getActorName() {
        return actorName;
    }

    public void setActorName(String actorName) {
        this.actorName = actorName;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
