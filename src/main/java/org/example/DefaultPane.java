package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Pane;
import sk.upjs.jpaz2.Turtle;

abstract class DefaultPane extends Pane {


    private static final ImageShape BACKGROUND = new ImageShape(DefaultPane.class.getResource("/background.png"));//background image
    protected static final int PANE_WIDTH = 640;                                                                        //pane width
    protected static final int PANE_HEIGHT = 672;                                                                       //pane height
    protected static final int WALL_SIZE = 22;                                                                          //size of wall_Block


    //DefaultPane constructor
    public DefaultPane() {
        this.resize(PANE_WIDTH, PANE_HEIGHT);                                                                           //changing size of pane
        this.drawBackground();                                                                                           //setting background
    }


    //drawing background
    public void drawBackground() {
        if (setBackgroundShape() == null)
            return;


        Turtle painter = new Turtle();
        painter.setShape(setBackgroundShape());
        this.add(painter);
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);
    }


    //changing background
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
