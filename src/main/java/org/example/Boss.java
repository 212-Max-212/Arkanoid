package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Boss extends Turtle {


    private static final ImageShape BOSS_SHAPE = new ImageShape(Aim.class.getResource("/dou.png"));               //image of boss
    public static final int BOSS_WIDTH = BOSS_SHAPE.getWidth();                                                         //boss width
    public static final int BOSS_HEIGHT = BOSS_SHAPE.getHeight();                                                       //boss height
    private int lives = 10;                                                                                             //count of lives


    //Boss constructor
    public Boss() {
        this.setShape(BOSS_SHAPE);
    }


    //getter of lives
    public int getLives() {
        return lives;
    }


    //setter of lives
    public void setLives(int lives) {
        this.lives = lives;
    }
}
