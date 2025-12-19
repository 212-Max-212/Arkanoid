package org.example;

import org.jetbrains.annotations.NotNull;
import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GamePane extends DefaultPane {


    protected List<Aim> aims;


    private boolean ball_Released = false;                                                                              //boolean for checking if ball is released
    private int count_Of_Lifes = 5;                                                                                     //count of ball lifes
    private final Platform platform = new Platform();                                                                   //making platform
    protected Ball ball = new Ball();                                                                                   //making ball
    private final Turtle[] lifes = new Turtle[count_Of_Lifes];                                                          //adding lifes


    //GamePane constructor
    public GamePane() {
        super();
        aims = new ArrayList<>();                                                                                       //initialize aims
        this.drawWalls();                                                                                               //drawing Walls
        this.drawLives();                                                                                               //drawing lifes
        this.addPlatform();                                                                                             //adding platform
        this.addBall();                                                                                                 //adding ball
        this.setTickPeriod(4);                                                                                          //setting tick period
    }


    //checking if ball felt under screen
    public void fallCheck() {
        if (!this.ball.isFelt()) {
            return;
        }                                                                                                               //check if ball felt
        this.ball_Released = false;                                                                                     //setting ball released false to set it chained with platform
        this.ball.setPosition(this.platform.getX(),
                this.platform.getY() - Platform.getHeight() / 2.0 - this.ball.getRadius());                          //returning ball on platform
        this.ball.setVelocityX(0);                                                                                      //setting velocityX 0 to move it straight to top
        this.remove(this.lifes[count_Of_Lifes - 1]);                                                                    //removing life
        this.count_Of_Lifes = this.count_Of_Lifes - 1;                                                                  //removing 1 life of ball
        this.loseCheck();                                                                                               //check lose
    }


    //mechanic for drawing lifes
    public void drawLives() {


        final ImageShape LIFE_SHAPE = new ImageShape(GamePane.class.getResource("/life.png"));                    //lives texture


        int life_Size = 9;                                                                                              //size of lives


        for (int i = 0; i < this.lifes.length; i++) {
            this.lifes[i] = new Turtle();                                                                               //initialize lives
            this.add(this.lifes[i]);                                                                                    //adding lives to GamePane
            this.lifes[i].setShape(LIFE_SHAPE);                                                                         //setting image for lives
            this.lifes[i].setPosition(WALL_BLOCK_SIZE + (i + 1) * life_Size,
                    WINDOW_HEIGHT - WALL_BLOCK_SIZE / 2.0);                                                          //setting position for lives
        }
    }


    //TODO restart of level
    public void loseCheck() {
        if (this.count_Of_Lifes == 0) {                                                                                 //check if ball has life
            this.remove(this.ball);                                                                                     //removing ball
            System.out.println("You lose");
        }
    }


    //TODO winning mechanic
    public void winCheck() {
        if (this.aims.isEmpty()) {
            System.out.println("You win");
        }
    }


    //mechanic for drawing walls
    public void drawWalls() {


        final ImageShape WALL_SHAPE = new ImageTurtleShape(GamePane.class.getResource("/wall.png"));              //wall image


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
    public void addPlatform() {
        int platform_Level = 10;                                                                                        //level of platform
        this.add(this.platform);                                                                                        //adding platform to GamePane
        this.platform.setPosition(WINDOW_WIDTH / 2.0, WINDOW_HEIGHT - Platform.getHeight() - platform_Level);     //setting coordinates platform to bottom
    }


    //adding and setting position of Ball
    public void addBall() {
        this.add(ball);                                                                                                 //adding ball
        this.ball.setPosition(this.platform.getX(),
                this.platform.getY() - Platform.getHeight() / 2.0 - this.ball.getRadius());                          //setting ball coordinate before releasing
    }


    //method for moving platform
    public void movingPlatform(int x) {


        int platformWidth = Platform.getWidth();


        if (x < platformWidth) {                                                                                        //if platform near left board
            this.platform.setX(platformWidth);
        } else {
            this.platform.setX(Math.min(x, WINDOW_WIDTH - platformWidth));                                              //if platform between boards or near to right board
        }

        if (!this.ball_Released) {
            this.ball.setPosition(this.platform.getX(),
                    this.platform.getY() - Platform.getHeight() / 2.0 - this.ball.getRadius());                      //setting ball coordinate before releasing
        }
    }


    //checking collisions with aims
    public void aimCollision() {

        Iterator<Aim> it = aims.iterator();                                                                             //iterations through aims

        while (it.hasNext()) {                                                                                          //check if we have aims to check

            Aim aim = it.next();                                                                                        //initialize aim

            if (this.ball.checkAimCollision(aim)) {                                                                     //check if there was collision with aim

                if (aim.isBreakable()) {                                                                                //check is aim breakable
                    it.remove();                                                                                        //delete aim from ArrayList
                    this.remove(aim);                                                                                   //delete aim from Pane
                }
                this.ball.aimBounce(aim);                                                                               //bounce from aim
                this.winCheck();                                                                                        //check win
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
        this.movingPlatform(x);                                                                                         //moving platform
    }


    //moving platform and releasing ball (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.movingPlatform(x);                                                                                         //moving platform
        this.ball_Released = true;                                                                                      //releasing ball
    }


    //game loop
    @Override
    protected void onTick() {
        if (!this.ball_Released || this.count_Of_Lifes == 0) {
            return;
        }                                                      //checking if ball is released and has lifes


        this.ball.update();                                                                                             //moving ball
        this.ball.wallBounce();                                                                                         //bouncing from walls
        this.ball.platformBounce(this.platform);                                                                        //checking bounds with platform
        this.fallCheck();                                                                                               //checking if ball felt
        this.aimCollision();                                                                                            //check collisions with aims
    }
}
