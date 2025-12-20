package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class WinningPane extends DefaultPane {


    //winning image
    @Override
    public void setBackground() {
        Turtle painter = new Turtle();
        painter.setShape(new ImageShape(getClass().getResource("/winning_window.png")));
        this.add(painter);
        painter.stamp();
        this.remove(painter);
    }
}
