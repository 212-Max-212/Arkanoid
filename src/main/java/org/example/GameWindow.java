package org.example;

import sk.upjs.jpaz2.AnimatedWinPane;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.*;

public class GameWindow extends AnimatedWinPane {


    //window width and height
    private final static int window_Width = 640;
    private final static int window_Height = 672;


    public GameWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();     //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - this.window_Width) / 2.0;
        double y = (screenSize.getHeight() - this.window_Height) / 2.0;


        //changing size of window and setting unresizable
        this.resize(this.window_Width, this.window_Height);
        this.setResizable(false);


        //centring GameWindow
        this.setPosition(x, y);


        //setting title
        this.setTitle("Arkanoid");


        //setting background color
        this.setBackgroundColor(new Color(183, 169, 74));

        //drawing Walls
        this.draw_Walls();
    }


    //mechanic for drawing walls
    public void draw_Walls() {
        Turtle painter = new Turtle();                                                      ////adding turtle to paint walls

        this.add(painter);                                                                  ////adding turtle to GameWindow

        painter.penUp();                                                                    //upping pen to not draw lines

        painter.setShape(new ImageTurtleShape(getClass().getResource("/wall.png")));  /*adding texture to walls*/


        //drawing left,right,top walls
        for (int i = 0; i < this.getHeight() / 32; i++) {                   //this.getHeight() / 32 is count of textures to draw

            painter.setPosition(16, 16 + i * 32);                     /*positions for left wall*/
            painter.stamp();                                                //leave texture of wall

            painter.setPosition(this.getWidth() - 16, 16 + i * 32);   /*positions for right wall*/
            painter.stamp();

            painter.setPosition(16 + i * 32, 16);                     /*positions for top wall*/
            painter.stamp();
        }
        this.remove(painter);                                               ///removing turtle from GameWindow
    }
}
