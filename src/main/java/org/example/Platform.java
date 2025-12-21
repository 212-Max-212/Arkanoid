package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Platform extends Turtle {


    private static final ImageShape PLATFORM_SHAPE = new ImageShape(Platform.class.getResource("/vaus.png"));     //image of platform
    public static final int PLATFORM_WIDTH = 64;                                                                        //size of platform width
    public static final int PLATFORM_HEIGHT = 24;                                                                       //size of platform height


    //Platform constructor
    public Platform() {
        this.setShape(PLATFORM_SHAPE);
    }
}
