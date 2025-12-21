package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class WinningPane extends DefaultPane {


    //winning image
    @Override
    public void setBackground() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(new ImageShape(getClass().getResource("/winning_window.png")));                          //setting image of background
        this.add(painter);                                                                                              //adding turtle to WinningPane
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);                                                                                           //removing turtle
    }
}
