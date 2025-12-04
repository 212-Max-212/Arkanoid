package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Platform extends Turtle {


    //size of width and height
    private final static int width = 64;
    private final static int height = 24;


    //Platform constructor
    public Platform() {
        this.setShape(new ImageShape(getClass().getResource("/vaus.png")));                                       //setting image of platform
    }


    //getter of width
    public int getWidth() {
        return width;
    }


    //getter of height
    public int getHeight() {
        return height;
    }
}
