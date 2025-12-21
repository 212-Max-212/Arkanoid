package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class WinningPane extends DefaultPane {


    private static final ImageShape WINNING_WINDOW = new ImageShape(WinningPane.class.getResource("/winning_window.png"));


    //winning image
    @Override
    public void setBackground() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(WINNING_WINDOW);                                                                               //setting image of background
        this.add(painter);                                                                                              //adding turtle to WinningPane
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);                                                                                           //removing turtle
    }
}
