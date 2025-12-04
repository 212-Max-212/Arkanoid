package org.example;

import sk.upjs.jpaz2.WinPane;

import java.awt.*;

public class DefaultPane extends WinPane {


    protected final static int window_Width = 640;                                                                      //window width
    protected final static int window_Height = 672;                                                                     //window height
    protected final static int wall_Block_Size = 32;                                                                    //size of wall_Block


    //DefaultPane constructor
    public DefaultPane(String title) {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();                                             //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - window_Width) / 2.0;
        double y = (screenSize.getHeight() - window_Height) / 2.0;


        this.resize(window_Width, window_Height);                                                                       //changing size of window
        this.setResizable(false);                                                                                       //setting window unresizable
        this.setPosition(x, y);                                                                                         //centring GameWindow
        this.setTitle(title);                                                                                           //setting title
        this.setBackgroundColor(new Color(183, 169, 74));                                                      //setting background color
    }
}
