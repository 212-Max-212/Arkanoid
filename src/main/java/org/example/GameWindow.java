package org.example;

import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.*;
import java.awt.event.MouseEvent;

public class GameWindow extends DefaultPane {


    //making platform and ball
    Platform platform = new Platform();
    Ball ball = new Ball();


    public GameWindow(String title) {
        super(title);                                                                                                   //setting title
        this.draw_Walls();                                                                                              //drawing Walls
        this.add_Platform();                                                                                            //adding platform
        this.setTickPeriod(8);                                                                                          //setting tick period
        this.add(ball);                                                                                                 //adding ball to GameWindow
    }


    //mechanic for drawing walls
    public void draw_Walls() {
        Turtle painter = new Turtle();                                                                                  ////adding turtle to paint walls
        this.add(painter);                                                                                              ////adding turtle to GameWindow
        painter.setShape(new ImageTurtleShape(getClass().getResource("/wall.png")));                              /*adding texture to walls*/


        //drawing left,right and top walls
        for (int i = 0; i < window_Height / block_Size; i++) {                                                          //count of textures to draw


            painter.setPosition(block_Size / 2.0, block_Size / 2.0 + i * block_Size);                                 /*positions for left wall*/
            painter.stamp();                                                                                            //leave texture of wall


            painter.setPosition(window_Width - block_Size / 2.0, block_Size / 2.0 + i * block_Size);                  /*positions for right wall*/
            painter.stamp();


            painter.setPosition(block_Size / 2.0 + i * block_Size, block_Size / 2.0);                                 /*positions for top wall*/
            painter.stamp();
        }


        this.remove(painter);                                                                                           ///removing turtle from GameWindow
    }


    //adding and setting position of platform
    public void add_Platform() {
        this.add(this.platform);                                                                                        //adding platform to GameWindow
        this.platform.setPosition(half_Window_Width, window_Height - this.platform.getHeight() - 10);                //setting coordinates to platform 10 is distance of platform to bottom
    }


    //method for moving platform
    public void moving_Platform(int x, int y) {
        if (x < this.platform.getWidth()) {                                                                             //if platform near left board
            this.platform.setX(this.platform.getWidth());
        } else {
            this.platform.setX(Math.min(x, window_Width - this.platform.getWidth()));                                   //if platform between boards or near to right board
        }

        if (!this.ball.isBall_Released()) {
            this.ball.setPosition(this.platform.getX(), window_Height - 4 * (this.platform.getHeight() - 11));       //setting ball coordinate before releasing
        }
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.ball.setBall_Released(true);                                                                           //releasing ball
        }
    }


    //moving platform
    @Override
    protected void onMouseMoved(int x, int y, MouseEvent detail) {
        this.moving_Platform(x, y);                                                                                     //moving platform
    }


    //moving platform and releasing ball (I made it for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.moving_Platform(x, y);                                                                                     //moving platform
        this.ball.setBall_Released(true);                                                                               //releasing ball
    }


    //bouncing every tick
    @Override
    protected void onTick() {
        if (this.ball.isBall_Released()) {                                                                              //checking if ball is released
            this.ball.update();                                                                                         //moving ball
            this.ball.check_Platform_Collision(this.platform);                                                          //checking bounds with platform
        }
    }
}
