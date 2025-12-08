package org.example;

import sk.upjs.jpaz2.WinPane;

import java.awt.*;

abstract class DefaultPane extends WinPane {


    protected final static int WINDOW_WIDTH = 640;                                                                      //window width
    protected final static int WINDOW_HEIGHT = 672;                                                                     //window height
    protected final static int WALL_BLOCK_SIZE = 32;                                                                    //size of wall_Block


    //DefaultPane constructor
    public DefaultPane(String title) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();                                             //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - WINDOW_WIDTH) / 2.0;
        double y = (screenSize.getHeight() - WINDOW_HEIGHT) / 2.0;


        this.resize(WINDOW_WIDTH, WINDOW_HEIGHT);                                                                       //changing size of window
        this.setResizable(false);                                                                                       //setting window unresizable
        this.setPosition(x, y);                                                                                         //centring GameWindow
        this.setTitle(title);                                                                                           //setting title
        this.setBackgroundColor(new Color(183, 169, 74));                                                      //setting background color
    }
}
