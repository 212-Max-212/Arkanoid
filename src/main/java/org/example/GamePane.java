package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import static org.example.Ball.BALL_RADIUS;
import static org.example.Paddle.*;

public class GamePane extends DefaultPane {


    private static final ImageShape LIFE_SHAPE = new ImageShape(GamePane.class.getResource("/life.png"));         //image of life
    private static final ImageShape LOSE_SHAPE = new ImageShape(GamePane.class.getResource("/lose_text.png"));    //image of lose text
    private static final ImageShape WIN_SHAPE = new ImageShape(GamePane.class.getResource("/win_text.png"));      //image of win text
    private static final String FALL_SOUND = "fall";                                                                    //fall sound
    private static final String LOSE_SOUND = "lose";                                                                    //lose sound
    private static final String WIN_SOUND = "win";                                                                      //win sound
    private static final String HIT_SOUND = "hit";                                                                      //hit sound
    private static final int LIFE_WIDTH = LIFE_SHAPE.getWidth();                                                        //width of life
    private static final int PADDLE_LEVEL_HEIGHT = LIFE_SHAPE.getHeight() + 1;                                          //height of paddle from bottom
    private static final int TICK_PERIOD_MS = 8;                                                                        //tick period
    private boolean restartLevel;                                                                                       //boolean for checking if we need to restart level
    private boolean levelCompleted;                                                                                     //boolean for checking if we completed level
    private boolean ballReleased;                                                                                       //boolean for checking if ball is released
    private int aimCount;                                                                                               //count of breakable aims
    private int countOfLives = 5;                                                                                       //count of ball lives
    private final Turtle[] lives;                                                                                       //adding lives
    private final List<Aim> aims;                                                                                       //List of aims
    private Paddle paddle;                                                                                              //making paddle
    private Ball ball;                                                                                                  //making ball
    private Boss boss;                                                                                                  //making boss


    //GamePane constructor
    public GamePane() {
        super();
        this.aims = new ArrayList<>();                                                                                  //initialize aims
        this.lives = new Turtle[this.countOfLives];                                                                     //initialize lives
        this.drawLives();                                                                                               //drawing lives
        this.addBoss();                                                                                                 //adding boss
        this.addPaddle();                                                                                               //adding paddle
        this.addBall();                                                                                                 //adding ball
        this.addAims();                                                                                                 //adding and drawing aims
        this.countBreakableAims();                                                                                      //counting breakable aims
        this.setTickPeriod(TICK_PERIOD_MS);                                                                             //setting tick period
    }


    //drawing lives
    public void drawLives() {
        for (int i = 0; i < this.lives.length; i++) {
            this.lives[i] = new Turtle();                                                                               //initialize lives
            this.add(this.lives[i]);                                                                                    //adding lives to GamePane
            this.lives[i].setShape(LIFE_SHAPE);                                                                         //setting image for lives
            this.lives[i].setPosition(WALL_SIZE + (i + 1) * LIFE_WIDTH,
                    PANE_HEIGHT - WALL_SIZE / 2.0);                                                                  //setting position for lives
        }
    }


    //adding boss (in GamePane for correct layers in Level_5)
    public void addBoss() {
    }


    //adding and setting position of paddle
    public void addPaddle() {
        this.paddle = new Paddle();
        this.add(this.paddle);                                                                                          //adding paddle to GamePane
        this.paddle.setPosition(PANE_WIDTH / 2.0, PANE_HEIGHT - PADDLE_HEIGHT / 2.0 - PADDLE_LEVEL_HEIGHT);       //setting coordinates paddle to bottom
    }


    //adding and setting position of Ball
    public void addBall() {
        this.ball = new Ball();                                                                                         //initialize ball
        this.add(ball);                                                                                                 //adding ball
        this.setBallOnPaddle();
    }


    //setting ball on paddle
    public void setBallOnPaddle() {
        this.ball.setPosition(this.paddle.getX(), this.paddle.getY() - PADDLE_HEIGHT / 2.0 - BALL_RADIUS);
    }


    //adding and drawing aims
    public void addAims() {
    }


    //counting breakable aims
    public void countBreakableAims() {
        for (Aim aim : this.aims) {                                                                                     //iterating through aims
            if (aim.isBreakable()) {                                                                                    //checking is aim breakable
                this.aimCount++;                                                                                        //counting breakable aims
            }
        }
    }


    //creating aim
    public void createAim(double x, double y, int yrgb, boolean isBreakable) {
        Aim aim = new Aim(isBreakable, yrgb);
        this.add(aim);
        aim.setPosition(x, y);
        this.aims.add(aim);
    }


    //removing all aims from Pane
    public void removeAll() {
        for (Aim aim : this.aims) {                                                                                     //iterating through aims
            this.remove(aim);                                                                                           //removing aim from pane
        }
        this.aims.clear();                                                                                              //clearing List of aims
    }


    //checking collisions with aims
    public void aimCollision() {
        Iterator<Aim> it = this.aims.iterator();                                                                        //iterations through aims


        while (it.hasNext()) {                                                                                          //check if we have aims to check
            Aim aim = it.next();                                                                                        //initialize aim


            if (this.ball.checkAimCollision(aim)) {                                                                     //check if there was collision with aim
                if (aim.isBreakable()) {                                                                                //check is aim breakable
                    it.remove();                                                                                        //delete aim from ArrayList
                    this.remove(aim);                                                                                   //delete aim from Pane
                    this.aimCount = this.aimCount - 1;                                                                  //removing aim from aimCount
                    this.checkWin();                                                                                    //check win
                }
                this.ball.aimBounce(aim);                                                                               //bounce from aim


                Sound.stop(HIT_SOUND);                                                                                  //stopping old hit sound
                Sound.play(HIT_SOUND);                                                                                  //playing hit sound
            }
        }
    }


    //checking if ball felt under screen
    public void checkFall() {
        if (this.ball.getY() - BALL_RADIUS < PANE_HEIGHT) {                                                             //check if ball felt
            return;
        }


        this.ballReleased = false;                                                                                      //setting ball released false to set it chained with paddle
        this.setBallOnPaddle();                                                                                         //setting ball on paddle
        this.ball.setVelocityX(0);                                                                                      //setting velocityX 0 to move it straight to top
        this.countOfLives = this.countOfLives - 1;                                                                      //removing 1 life of ball
        this.remove(this.lives[this.countOfLives]);                                                                     //removing life
        Sound.play(FALL_SOUND);                                                                                         //playing fall sound
        this.checkLose();                                                                                               //check lose
    }


    //losing mechanic
    public void checkLose() {
        if (this.countOfLives != 0)
            return;                                                                                                     //check if ball has life


        this.endOfLevel(LOSE_SHAPE);                                                                                    //showing lose image
        Sound.play(LOSE_SOUND);                                                                                         //playing lose sound
    }


    //winning mechanic
    public void checkWin() {
        if (this.aimCount != 0)
            return;                                                                                                     //check if there are aims


        this.endOfLevel(WIN_SHAPE);                                                                                     //showing win image
        Sound.play(WIN_SOUND);                                                                                          //playing win sound
    }


    //end of level and draw text
    public void endOfLevel(ImageShape image) {
        this.ballReleased = false;                                                                                      //setting ballReleased to false
        this.remove(this.ball);                                                                                         //removing ball
        this.remove(this.paddle);                                                                                       //removing paddle
        this.removeAll();                                                                                               //removing all to see full image
        Sound.stopAll();                                                                                                //ending music


        //drawing text
        Turtle painter = new Turtle();
        painter.setShape(image);
        this.add(painter);
        painter.stamp();
        this.remove(painter);
    }


    //getter of restartLevel
    public boolean isRestartLevel() {
        return restartLevel;
    }


    //getter of levelCompleted
    public boolean isLevelCompleted() {
        return levelCompleted;
    }


    //getter of aimCount
    public int getAimCount() {
        return aimCount;
    }


    //setter of aimCount
    public void setAimCount(int aimCount) {
        this.aimCount = aimCount;
    }


    //setter of boss
    public void setBoss(Boss boss) {
        this.boss = boss;
    }


    //method for moving paddle
    public void movingPaddle(int x) {
        if (this.aimCount == 0 || this.countOfLives == 0)                                                               //if level ended
            return;


        this.paddle.setX(                                                                                               //setting paddle position between left and right walls
                Math.max(PADDLE_WIDTH / 2.0 + WALL_SIZE,
                        Math.min(x, PANE_WIDTH - PADDLE_WIDTH / 2.0 - WALL_SIZE)));


        if (!this.ballReleased) {                                                                                       //setting ball coordinate before releasing
            this.setBallOnPaddle();
        }
    }


    //moving paddle
    @Override
    protected void onMouseMoved(int x, int y, MouseEvent detail) {
        this.movingPaddle(x);
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1 && (this.aimCount != 0 || this.countOfLives != 0)) {               //if pressed lmb and level isn`t ended
            this.ballReleased = true;
        }


        //debugging tools
        else if (detail.getButton() == MouseEvent.BUTTON3 && detail.isAltDown()) {
            if (this.aimCount == 0) return;
            this.removeAll();
            this.aimCount = 0;
            this.checkWin();
            return;
        }                                  //win
        if (detail.getButton() == MouseEvent.BUTTON3 && detail.isControlDown()) {
            if (this.countOfLives == 0) return;
            for (int i = 0; i < this.countOfLives; i++) {
                this.remove(this.lives[i]);
            }
            this.countOfLives = 0;
            this.checkLose();
        }                                   //lose
    }


    //moving paddle and releasing ball
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        if (this.aimCount != 0 || this.countOfLives != 0) {                                                             //if pressed lmb and level isn`t ended
            this.ballReleased = true;
        }

        this.movingPaddle(x);
    }


    //to control moving to next level and releasing ball
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {                                                                      //when we pressed on spase
            if (this.aimCount == 0) {                                                                                   //check if win
                this.levelCompleted = true;
            } else if (this.countOfLives == 0) {                                                                        //check if lose
                this.restartLevel = true;
            }
            if (this.aimCount != 0 || this.countOfLives != 0) {                                                         //releasing ball if level isn`t ended and pressed spase
                this.ballReleased = true;
            }
        }
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return null;
    }


    //game loop
    @Override
    protected void onTick() {
        if (!this.ballReleased) {                                                                                       //checking if ball is released
            return;
        }


        this.ball.move();
        this.ball.wallBounce();
        this.ball.paddleBounce(this.paddle);
        this.ball.bossBounce(this.boss);
        this.checkFall();
        this.aimCollision();
    }
}
