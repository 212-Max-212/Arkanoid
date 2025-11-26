package org.example;

import sk.upjs.jpaz2.WinPane;

import java.awt.*;

public class DefaultPane extends WinPane {

    //window width and height
    protected final static int window_Width = 640;
    protected final static int window_Height = 672;

    public DefaultPane(String title) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();                                             //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - window_Width) / 2.0;
        double y = (screenSize.getHeight() - window_Height) / 2.0;


        //changing size of window and setting unresizable
        this.resize(window_Width, window_Height);
        this.setResizable(false);


        //centring GameWindow
        this.setPosition(x, y);
        this.setTitle(title);
        this.setBackgroundColor(new Color(183, 169, 74));                                                      //setting background color
    }
}
