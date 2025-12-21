package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class WinningPane extends DefaultPane {


    private static final ImageShape WINNING_WINDOW = new ImageShape(WinningPane.class.getResource("/winning_window.png"));


    //setting background
    @Override
    protected ImageShape getBackgroundShape() {
        return WINNING_WINDOW;
    }
}
