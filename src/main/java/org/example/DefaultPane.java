package org.example;

import sk.upjs.jpaz2.Pane;

import java.awt.*;

abstract class DefaultPane extends Pane {


    protected final static int WINDOW_WIDTH = 640;                                                                      //window width
    protected final static int WINDOW_HEIGHT = 672;                                                                     //window height
    protected final static int WALL_BLOCK_SIZE = 32;                                                                    //size of wall_Block


    //DefaultPane constructor
    public DefaultPane() {
        this.resize(WINDOW_WIDTH, WINDOW_HEIGHT);                                                                       //changing size of window
        this.setBackgroundColor(new Color(183, 169, 74));                                                      //setting background color
    }
}
