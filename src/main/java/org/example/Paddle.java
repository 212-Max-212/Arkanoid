package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Paddle extends Turtle {


    private static final ImageShape PADDLE_SHAPE = new ImageShape(Paddle.class.getResource("/vaus.png"));         //image of paddle
    public static final int PADDLE_WIDTH = 64;                                                                          //size of paddle width
    public static final int PADDLE_HEIGHT = 24;                                                                         //size of paddle height


    //Paddle constructor
    public Paddle() {
        this.setShape(PADDLE_SHAPE);
    }
}
