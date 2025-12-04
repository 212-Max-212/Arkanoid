package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class GameWindow extends DefaultPane {


    private boolean ball_Released = false;                                                                              //boolean for checking if ball is released
    private int count_Of_Lifes = 5;                                                                                     //count of ball lifes
    private Platform platform = new Platform();                                                                         //making platform
    protected Ball ball = new Ball();                                                                                   //making ball
    private Turtle[] lifes = new Turtle[count_Of_Lifes];                                                                //adding lifes


    //GameWindow constructor
    public GameWindow(String title) {
        super(title);                                                                                                   //setting title
        this.draw_Walls();                                                                                              //drawing Walls
        this.draw_Lifes();                                                                                              //drawing lifes
        this.add_Platform();                                                                                            //adding platform
        this.add_Ball();                                                                                                //adding ball
        this.setTickPeriod(1);                                                                                          //setting tick period
    }


    //checking if ball felt under screen
    public void fall_Check() {
        if (this.ball.is_fallen()) {
            this.remove(this.lifes[count_Of_Lifes - 1]);                                                                //removing life
            this.ball_Released = false;                                                                                 //setting ball released false to set it on platform by on Mouse moved
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                 //returning ball on platform
            this.count_Of_Lifes = this.count_Of_Lifes - 1;                                                              //removing 1 life of ball
            this.ball.setVelocityX(0);                                                                                  //setting velocityX 0 to move it straight to top
        }
    }


    //mechanic for drawing lifes
    public void draw_Lifes() {

        int life_Size = 9;                                                                                              //size of lifes


        for (int i = 0; i < this.lifes.length; i++) {
            this.lifes[i] = new Turtle();                                                                               //initialize lifes
            this.add(this.lifes[i]);                                                                                    //adding lifes to GameWindow
            this.lifes[i].setShape(new ImageShape(getClass().getResource("/life.png")));                          //setting image for lifes
            this.lifes[i].setPosition(wall_Block_Size + (i + 1) * life_Size,
                    window_Height - wall_Block_Size / 2.0);                                                          //setting position for lifes
        }
    }


    //TODO restart of level
    public void life_Check() {
        if (this.count_Of_Lifes == 0) {                                                                                 //check if ball has life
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
        for (int i = 0; i < window_Height / wall_Block_Size; i++) {                                                     //count of textures to draw


            painter.setPosition(wall_Block_Size / 2.0, wall_Block_Size / 2.0 + i * wall_Block_Size);              /*positions for left wall*/
            painter.stamp();                                                                                            //leave texture of wall


            painter.setPosition(window_Width - wall_Block_Size / 2.0,
                    wall_Block_Size / 2.0 + i * wall_Block_Size);                                                    /*positions for right wall*/
            painter.stamp();


            painter.setPosition(wall_Block_Size / 2.0 + i * wall_Block_Size, wall_Block_Size / 2.0);              /*positions for top wall*/
            painter.stamp();
        }


        this.remove(painter);                                                                                           ///removing turtle from GameWindow
    }


    //adding and setting position of platform
    public void add_Platform() {
        int platform_Level = 10;                                                                                        //level of platform
        this.add(this.platform);                                                                                        //adding platform to GameWindow
        this.platform.setPosition(window_Width / 2.0, window_Height - this.platform.getHeight() - platform_Level);//setting coordinates to platform 10 is distance of platform to bottom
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

        if (!this.ball_Released) {
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                 //setting ball coordinate before releasing
        }
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.ball_Released = true;                                                                                  //releasing ball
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
        this.ball_Released = true;                                                                                      //releasing ball
    }


    //bouncing every tick
    @Override
    protected void onTick() {
        if (this.ball_Released && this.count_Of_Lifes != 0) {                                                           //checking if ball is released and has lifes
            this.ball.update(this);                                                                               //moving ball
            this.ball.platform_Bounce(this.platform);                                                                   //checking bounds with platform
            this.fall_Check();                                                                                          //checking if ball felt
            this.life_Check();                                                                                          //checking if ball still has life
        }
    }
}
