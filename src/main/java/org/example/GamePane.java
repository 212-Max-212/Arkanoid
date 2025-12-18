package org.example;

import org.jetbrains.annotations.NotNull;
import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;
import java.util.Iterator;
import java.util.LinkedList;

public class GamePane extends DefaultPane {


    protected LinkedList<Aim> aims = new LinkedList<>();


    private boolean ball_Released = false;                                                                              //boolean for checking if ball is released
    private int count_Of_Lifes = 5;                                                                                     //count of ball lifes
    private final Platform platform = new Platform();                                                                   //making platform
    protected Ball ball = new Ball();                                                                                   //making ball
    private final Turtle[] lifes = new Turtle[count_Of_Lifes];                                                          //adding lifes


    //life and wall images
    private static final ImageShape LIFE_SHAPE = new ImageShape(GamePane.class.getResource("/life.png"));
    private static final ImageShape WALL_SHAPE = new ImageTurtleShape(GamePane.class.getResource("/wall.png"));


    //GamePane constructor
    public GamePane() {
        super();                                                                                                        //setting title
        this.draw_Walls();                                                                                              //drawing Walls
        this.draw_Lifes();                                                                                              //drawing lifes
        this.add_Platform();                                                                                            //adding platform
        this.add_Ball();                                                                                                //adding ball
        this.setTickPeriod(4);                                                                                          //setting tick period
    }


    //checking if ball felt under screen
    public void fall_Check() {
        if (!this.ball.is_fallen()) {
            return;
        }                                                                                                               //check if ball is fallen
        this.remove(this.lifes[count_Of_Lifes - 1]);                                                                    //removing life
        this.ball_Released = false;                                                                                     //setting ball released false to set it on platform by on Mouse moved
        this.ball.setPosition(this.platform.getX(),
                this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                     //returning ball on platform
        this.count_Of_Lifes = this.count_Of_Lifes - 1;                                                                  //removing 1 life of ball
        this.ball.setVelocityX(0);                                                                                      //setting velocityX 0 to move it straight to top
        this.lose_Check();                                                                                              //check lose
    }


    //mechanic for drawing lifes
    public void draw_Lifes() {

        int life_Size = 9;                                                                                              //size of lifes


        for (int i = 0; i < this.lifes.length; i++) {
            this.lifes[i] = new Turtle();                                                                               //initialize lifes
            this.add(this.lifes[i]);                                                                                    //adding lifes to GamePane
            this.lifes[i].setShape(LIFE_SHAPE);                                                                         //setting image for lifes
            this.lifes[i].setPosition(WALL_BLOCK_SIZE + (i + 1) * life_Size,
                    WINDOW_HEIGHT - WALL_BLOCK_SIZE / 2.0);                                                          //setting position for lifes
        }
    }


    //TODO restart of level
    public void lose_Check() {
        if (this.count_Of_Lifes == 0) {                                                                                 //check if ball has life
            this.remove(this.ball);                                                                                     //removing ball
            System.out.println("You lose");
        }
    }


    //TODO winning mechanic
    public void win_Check() {
        if (this.aims.isEmpty()) {
            System.out.println("You win");
        }
    }


    //mechanic for drawing walls
    public void draw_Walls() {


        Turtle painter = new Turtle();                                                                                  ////adding turtle to paint walls
        this.add(painter);                                                                                              ////adding turtle to GamePane
        painter.setShape(WALL_SHAPE);                                                                                   /*adding texture to walls*/


        //drawing left,right and top walls
        for (int i = 0; i < WINDOW_HEIGHT / WALL_BLOCK_SIZE; i++) {                                                     //count of textures to draw


            painter.setPosition(WALL_BLOCK_SIZE / 2.0, WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE);              /*positions for left wall*/
            painter.stamp();                                                                                            //leave texture of wall


            painter.setPosition(WINDOW_WIDTH - WALL_BLOCK_SIZE / 2.0,
                    WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE);                                                    /*positions for right wall*/
            painter.stamp();


            painter.setPosition(WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE, WALL_BLOCK_SIZE / 2.0);              /*positions for top wall*/
            painter.stamp();
        }


        this.remove(painter);                                                                                           ///removing turtle from GamePane
    }


    //adding and setting position of platform
    public void add_Platform() {
        int platform_Level = 10;                                                                                        //level of platform
        this.add(this.platform);                                                                                        //adding platform to GamePane
        this.platform.setPosition(WINDOW_WIDTH / 2.0, WINDOW_HEIGHT - this.platform.getHeight() - platform_Level);//setting coordinates to platform 10 is distance of platform to bottom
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
            this.platform.setX(Math.min(x, WINDOW_WIDTH - this.platform.getWidth()));                                   //if platform between boards or near to right board
        }

        if (!this.ball_Released) {
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - this.platform.getHeight() / 2.0 - this.ball.getRadius());                 //setting ball coordinate before releasing
        }
    }


    //checking collisions with aims
    public void aimCollision() {

        Iterator<Aim> it = aims.iterator();                                                                             //iterations through aims

        while (it.hasNext()) {                                                                                          //check if we have aims to check

            Aim aim = it.next();                                                                                        //initialize aim

            if (this.ball.check_Aim_Collision(aim)) {                                                                   //check if there was collision with aim

                if (aim.isBreackable()) {                                                                               //check is aim breakable
                    it.remove();                                                                                        //delete aim from ArrayList
                    this.remove(aim);                                                                                   //delete aim from Pane
                }
                this.ball.aim_Bounce(aim);                                                                              //bounce from aim
                this.win_Check();                                                                                       //check win
            }
        }
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, @NotNull MouseEvent detail) {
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


    //game loop
    @Override
    protected void onTick() {
        if (!this.ball_Released || this.count_Of_Lifes == 0) {
            return;
        }                                                      //checking if ball is released and has lifes


        this.ball.update();                                                                                             //moving ball
        this.ball.platform_Bounce(this.platform);                                                                       //checking bounds with platform
        this.fall_Check();                                                                                              //checking if ball felt
        this.aimCollision();                                                                                            //check collisions with aims
    }
}
