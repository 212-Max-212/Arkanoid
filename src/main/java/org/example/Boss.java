package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Boss extends Turtle {


    private static final ImageShape BOSS_SHAPE = new ImageShape(Boss.class.getResource("/images/doh.png"));       //image of boss
    public static final int BOSS_WIDTH = BOSS_SHAPE.getWidth();                                                         //boss width
    public static final int BOSS_HEIGHT = BOSS_SHAPE.getHeight();                                                       //boss height
    public static final int BOSS_LEFT_BORDER = 24;                                                                      //boss left border
    public static final int BOSS_RIGHT_BORDER = 96;                                                                     //boss right border
    public static final int BOSS_HEIGHT_BORDER = 8;                                                                     //boss top and bottom borders
    private int lives = 15;                                                                                             //count of lives


    //Boss constructor
    public Boss() {
        this.setShape(BOSS_SHAPE);
    }


    //getter of lives
    public int getLives() {
        return this.lives;
    }


    //mechanic to take damage
    public void takeDamage() {
        this.lives = this.lives - 1;
    }
}
