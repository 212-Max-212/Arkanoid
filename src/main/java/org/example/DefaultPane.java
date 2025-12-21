package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Pane;
import sk.upjs.jpaz2.Turtle;

abstract class DefaultPane extends Pane {


    private static final ImageShape BACKGROUND = new ImageShape(DefaultPane.class.getResource("/background.png"));//background image
    protected static final int PANE_WIDTH = 640;                                                                        //pane width
    protected static final int PANE_HEIGHT = 672;                                                                       //pane height
    protected static final int WALL_BLOCK_SIZE = 32;                                                                    //size of wall_Block


    //DefaultPane constructor
    public DefaultPane() {
        this.resize(PANE_WIDTH, PANE_HEIGHT);                                                                           //changing size of pane
        this.setBackground();                                                                                           //setting background
    }


    //setting background
    public void setBackground() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(getBackgroundShape());                                                                         //setting image of background
        this.add(painter);                                                                                              //adding turtle to DefaultPane
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);                                                                                           //removing turtle
    }


    //for changing background
    protected ImageShape getBackgroundShape() {
        return BACKGROUND;
    }
}
