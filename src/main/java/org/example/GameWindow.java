package org.example;

import sk.upjs.jpaz2.AnimatedWinPane;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.*;
import java.awt.event.MouseEvent;

public class GameWindow extends AnimatedWinPane {


    //window width and height
    private final static int window_Width = 640;
    private final static int window_Height = 672;


    public GameWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();     //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - window_Width) / 2.0;
        double y = (screenSize.getHeight() - window_Height) / 2.0;


        //changing size of window and setting unresizable
        this.resize(window_Width, window_Height);
        this.setResizable(false);


        //centring GameWindow
        this.setPosition(x, y);


        //setting title
        this.setTitle("Arkanoid");


        //setting background color
        this.setBackgroundColor(new Color(183, 169, 74));


        //drawing Walls
        this.draw_Walls();


        //adding platform
        this.add_Platform();


        //adding ball
        this.add_Ball();


        //setting tick period
        setTickPeriod(8);
    }


    //mechanic for drawing walls
    public void draw_Walls() {
        Turtle painter = new Turtle();                                                      ////adding turtle to paint walls

        this.add(painter);                                                                  ////adding turtle to GameWindow

        painter.setShape(new ImageTurtleShape(getClass().getResource("/wall.png")));  /*adding texture to walls*/


        //drawing left,right and top walls
        for (int i = 0; i < window_Height / 32; i++) {                   //this.getHeight() / 32 is count of textures to draw

            painter.setPosition(16, 16 + i * 32);                     /*positions for left wall*/
            painter.stamp();                                                //leave texture of wall

            painter.setPosition(window_Width - 16, 16 + i * 32);   /*positions for right wall*/
            painter.stamp();

            painter.setPosition(16 + i * 32, 16);                     /*positions for top wall*/
            painter.stamp();
        }
        this.remove(painter);                                                               ///removing turtle from GameWindow
    }


    //making platform
    Platform platform = new Platform();


    //adding and setting position of platform
    public void add_Platform() {
        this.add(this.platform);                                                                                        //adding platform to GameWindow
        this.platform.setPosition(window_Width / 2.0, window_Height - this.platform.getHeight() - 10);            //setting coordinates to platform
    }


    //making ball
    Ball ball = new Ball();


    //making ball
    public void add_Ball() {
        this.add(ball);
        this.ball.setY(window_Height - 4 * (this.platform.getHeight() - 11));
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.ball.setBall_Released(true);
        }
    }


    //method for moving platform
    public void moving_Platform(int x, int y) {
        if (x < this.platform.getWidth()) {                                           //if platform near left board
            this.platform.setX(this.platform.getWidth());
        } else if (x > window_Width - this.platform.getWidth()) {                     //if platform near right board
            this.platform.setX(window_Width - this.platform.getWidth());
        } else {                                                                      //if platform between boards
            this.platform.setX(x);
        }

        if (!this.ball.isBall_Released()) {
            this.ball.setX(this.platform.getX());
        }
    }


    //moving platform
    @Override
    protected void onMouseMoved(int x, int y, MouseEvent detail) {
        this.moving_Platform(x, y);
    }


    //moving platform and releasing ball (I made it for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.moving_Platform(x, y);
        this.ball.setBall_Released(true);
    }


    //bouncing every tick
    @Override
    protected void onTick() {
        //checking if ball is released
        if (this.ball.isBall_Released()) {
            this.ball.update();                                     //moving ball
            this.ball.check_Platform_Collision(this.platform);      //checking bounds with platform
        }
    }
}
