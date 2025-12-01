package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class GameWindow extends DefaultPane {


    private Platform platform = new Platform();                                                                         //making platform
    protected Ball ball = new Ball();                                                                                   //making ball
    private Turtle[] lifes = new Turtle[this.ball.getLifes()];                                                          //adding lifes
    private int life_Size = 9;
    private int platform_Level = 10;


    public GameWindow(String title) {
        super(title);                                                                                                   //setting title
        this.draw_Walls();                                                                                              //drawing Walls
        this.draw_Lifes();                                                                                              //drawing lifes
        this.add_Platform();                                                                                            //adding platform
        this.add_Ball();                                                                                                //adding ball
        this.setTickPeriod(8);                                                                                          //setting tick period
    }


    //checking if ball felt under screen
    public void fall_Check() {
        if (this.ball.is_fallen()) {
            this.remove(this.lifes[this.ball.getLifes() - 1]);                                                          //removing life
            this.ball.setBall_Released(false);                                                                          //setting ball released  false to set it on platform by on Mouse moved
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());
            this.ball.setLifes(this.ball.getLifes() - 1);                                                               //removing 1 life of ball
        }
    }


    //mechanic for drawing lifes
    public void draw_Lifes() {
        for (int i = 0; i < this.lifes.length; i++) {
            this.lifes[i] = new Turtle();
            this.add(this.lifes[i]);                                                                                    //adding lifes
            this.lifes[i].setShape(new ImageShape(getClass().getResource("/life.png")));                          //setting image for lifes
            this.lifes[i].setPosition(block_Size + (i + 1) * life_Size, window_Height - block_Size / 2.0);        //setting position for lifes
        }
    }


    //TODO restart of level
    public void life_Check() {
        if (this.ball.getLifes() == 0) {                                                                                //check if ball has life
            this.remove(this.ball);                                                                                     //removing ball
            System.out.println("You lose");
        }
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
        this.platform.setPosition(half_Window_Width, window_Height - this.platform.getHeight() - platform_Level);    //setting coordinates to platform 10 is distance of platform to bottom
    }


    //adding and setting position of Ball
    public void add_Ball() {
        this.add(ball);                                                                                                 //adding ball
        this.ball.setPosition(this.platform.getX(),
                this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                     //setting ball coordinate before releasing
    }


    //method for moving platform
    public void moving_Platform(int x, int y) {
        if (x < this.platform.getWidth()) {                                                                             //if platform near left board
            this.platform.setX(this.platform.getWidth());
        } else {
            this.platform.setX(Math.min(x, window_Width - this.platform.getWidth()));                                   //if platform between boards or near to right board
        }

        if (!this.ball.isBall_Released()) {
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                 //setting ball coordinate before releasing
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
        if (this.ball.isBall_Released() && this.ball.getLifes() != 0) {                                                 //checking if ball is released
            this.ball.update();                                                                                         //moving ball
            this.ball.check_Platform_Collision(this.platform);                                                          //checking bounds with platform
            this.fall_Check();                                                                                          //checking if ball felt
            this.life_Check();                                                                                          //checking if ball still has life
        }
    }
}
