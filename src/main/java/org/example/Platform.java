package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Platform extends Turtle {


    public final static int PLATFORM_WIDTH = 64;                                                                        //size of platform width
    public final static int PLATFORM_HEIGHT = 24;                                                                       //size of platform height


    //Platform constructor
    public Platform() {
        this.setShape(new ImageShape(getClass().getResource("/vaus.png")));                                       //setting image of platform
    }
}
