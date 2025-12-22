package org.example;

import sk.upjs.jpaz2.ImageShape;

public class WinningPane extends DefaultPane {


    private static final ImageShape WIN_SHAPE = new ImageShape(WinningPane.class.getResource("/win.png"));        //image of win


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return WIN_SHAPE;
    }
}
