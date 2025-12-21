package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.ImageTurtleShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import static org.example.Ball.BALL_RADIUS;
import static org.example.Platform.PLATFORM_HEIGHT;
import static org.example.Platform.PLATFORM_WIDTH;

public class GamePane extends DefaultPane {


    private static final ImageShape LIFE_SHAPE = new ImageShape(GamePane.class.getResource("/life.png"));         //lives image
    private static final ImageShape WALL_SHAPE = new ImageTurtleShape(GamePane.class.getResource("/wall.png"));   //wall image
    private static final ImageShape HINT_SHAPE = new ImageTurtleShape(GamePane.class.getResource("/hint.png"));   //hint image
    private static final int TICK_PERIOD_MS = 4;                                                                        //tick period
    private static final int LIFE_SPRITE_SIZE = 9;                                                                      //size of life
    private static final int PLATFORM_LEVEL_HEIGHT = 10;                                                                //height of platform from bottom
    private boolean restartLevel;                                                                                       //boolean for checking if we need to restart level
    private boolean levelCompleted;                                                                                     //boolean for checking if we completed level
    private boolean ballReleased;                                                                                       //boolean for checking if ball is released
    private int aimCount;                                                                                               //count of breakable aims
    private int countOfLives = 5;                                                                                       //count of ball lives
    private final Turtle[] lives = new Turtle[this.countOfLives];                                                       //adding lives
    private final List<Aim> aims;                                                                                       //List of aims
    private Platform platform;                                                                                          //making platform
    private Ball ball;                                                                                                  //making ball


    //GamePane constructor
    public GamePane() {
        super();
        aims = new ArrayList<>();                                                                                       //initialize aims
        this.drawWalls();                                                                                               //drawing Walls
        this.drawLives();                                                                                               //drawing lives
        this.addPlatform();                                                                                             //adding platform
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
            this.lives[i].setPosition(WALL_BLOCK_SIZE + (i + 1) * LIFE_SPRITE_SIZE,
                    PANE_HEIGHT - WALL_BLOCK_SIZE / 2.0);                                                            //setting position for lives
        }
    }


    //drawing walls
    public void drawWalls() {
        int countOfWalls = PANE_HEIGHT / WALL_BLOCK_SIZE;                                                               //count of textures to draw


        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(WALL_SHAPE);                                                                                   //setting image of wall
        this.add(painter);                                                                                              //adding turtle to GamePane


        for (int i = 0; i < countOfWalls; i++) {                                                                        //drawing walls
            painter.setPosition(WALL_BLOCK_SIZE / 2.0, WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE);              /*positions for left wall*/
            painter.stamp();                                                                                            //draw wall


            painter.setPosition(PANE_WIDTH - WALL_BLOCK_SIZE / 2.0, WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE); /*positions for right wall*/
            painter.stamp();                                                                                            //draw wall


            painter.setPosition(WALL_BLOCK_SIZE / 2.0 + i * WALL_BLOCK_SIZE, WALL_BLOCK_SIZE / 2.0);              /*positions for top wall*/
            painter.stamp();                                                                                            //draw wall
        }
        this.remove(painter);                                                                                           //removing turtle
    }


    //drawing hint
    public void drawHint() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(HINT_SHAPE);                                                                                   //setting image of hint
        this.add(painter);                                                                                              //adding turtle to GamePane
        painter.setY(PANE_HEIGHT / 1.25);                                                                               //setting hint height
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);                                                                                           //removing turtle
    }


    //adding and setting position of platform
    public void addPlatform() {
        this.platform = new Platform();                                                                                 //initialize platform
        this.add(this.platform);                                                                                        //adding platform to GamePane
        this.platform.setPosition(PANE_WIDTH / 2.0, PANE_HEIGHT - PLATFORM_HEIGHT - PLATFORM_LEVEL_HEIGHT);       //setting coordinates platform to bottom
    }


    //adding and setting position of Ball
    public void addBall() {
        this.ball = new Ball();                                                                                         //initialize ball
        this.add(ball);                                                                                                 //adding ball
        this.ball.setPosition(this.platform.getX(), this.platform.getY() - (PLATFORM_HEIGHT / 2.0) - BALL_RADIUS);   //setting ball coordinate before releasing
    }


    //adding and drawing aims
    public void addAims() {
    }


    //counting breakable aims
    public void countBreakableAims() {
        for (Aim aim : aims) {
            if (aim.isBreakable()) {
                this.aimCount++;
            }
        }
    }


    //creating aim on position x y
    public void createAim(double x, double y, int yrgb, boolean isBreakable) {
        Aim aim = new Aim(isBreakable, yrgb);                                                                           //creating aim
        this.add(aim);                                                                                                  //adding aim
        aim.setPosition(x, y);                                                                                          //setting position
        this.aims.add(aim);                                                                                             //adding aim to pane
    }


    //removing all aims from Pane
    public void removeAllAims() {
        for (Aim aim : aims) {
            this.remove(aim);
        }
        aims.clear();
    }


    //checking collisions with aims
    public void checkAimCollision() {
        Iterator<Aim> it = aims.iterator();                                                                             //iterations through aims


        while (it.hasNext()) {                                                                                          //check if we have aims to check
            Aim aim = it.next();                                                                                        //initialize aim


            if (this.ball.checkAimCollision(aim)) {                                                                     //check if there was collision with aim
                if (aim.isBreakable()) {                                                                                //check is aim breakable
                    it.remove();                                                                                        //delete aim from ArrayList
                    this.remove(aim);                                                                                   //delete aim from Pane
                    this.aimCount = this.aimCount - 1;                                                                  //removing aim from aimCount
                    this.checkWin();                                                                                    //check win
                    this.ball.aimBounce(aim);                                                                           //bounce from aim
                    break;
                }
                this.ball.aimBounce(aim);                                                                               //bounce from aim
            }
        }
    }


    //checking if ball felt under screen
    public void checkFall() {
        if (!this.ball.hasFallen()) {
            return;
        }                                                                                                               //check if ball felt
        this.ballReleased = false;                                                                                      //setting ball released false to set it chained with platform
        this.ball.setPosition(this.platform.getX(),
                this.platform.getY() - (PLATFORM_HEIGHT / 2.0) - BALL_RADIUS);                                       //returning ball on platform
        this.ball.setVelocityX(0);                                                                                      //setting velocityX 0 to move it straight to top
        this.remove(this.lives[countOfLives - 1]);                                                                      //removing life
        this.countOfLives = this.countOfLives - 1;                                                                      //removing 1 life of ball
        this.checkLose();                                                                                               //check lose
    }


    //losing mechanic
    public void checkLose() {
        if (this.countOfLives != 0)
            return;                                                                                                     //check if ball has life
        this.remove(this.ball);                                                                                         //removing ball
        this.remove(this.platform);                                                                                     //removing platform
        this.removeAllAims();                                                                                           //removing all aims to see full image of lose
        this.drawHint();                                                                                                //drawing hint


        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(new ImageShape(getClass().getResource("/lose_text.png")));                               //setting lose image
        this.add(painter);                                                                                              //adding turtle to GamePane
        painter.stamp();                                                                                                //drawing lose image
        this.remove(painter);                                                                                           //remove turtle
    }


    //winning mechanic
    public void checkWin() {
        if (aimCount != 0)
            return;                                                                                                     //check if there are aims
        this.remove(this.ball);                                                                                         //removing ball
        this.remove(this.platform);                                                                                     //removing platform
        this.drawHint();                                                                                                //drawing hint

        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(new ImageShape(getClass().getResource("/win_text.png")));                                //setting win image
        this.add(painter);                                                                                              //adding turtle to GamePane
        painter.stamp();                                                                                                //drawing win image
        this.remove(painter);                                                                                           //removing turtle


        //writing current level number + 1 to file with levels
        try {
            Scanner sc = new Scanner(new File("Levels.txt"));                                                  //making scanner
            int level = sc.nextInt();                                                                                   //reading level number
            sc.close();                                                                                                 //closing scanner


            PrintWriter pw = new PrintWriter("Levels.txt");                                                     //making print writer
            pw.flush();                                                                                                 //deleting old data
            pw.println(level + 1);                                                                                      //writing current level number + 1
            pw.close();                                                                                                 //closing print writer
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }
    }


    //getter of restartLevel
    public boolean isRestartLevel() {
        return restartLevel;
    }


    //getter of levelCompleted
    public boolean isLevelCompleted() {
        return levelCompleted;
    }


    //method for moving platform
    public void movingPlatform(int x) {
        if (this.isLevelCompleted() || this.isRestartLevel())
            return;                                                                                                     //if level ended
        if (x < PLATFORM_WIDTH) {                                                                                       //if platform near left board
            this.platform.setX(PLATFORM_WIDTH);
        } else {                                                                                                        //if platform between boards or near to right board
            this.platform.setX(Math.min(x, PANE_WIDTH - PLATFORM_WIDTH));
        }


        if (!this.ballReleased) {                                                                                       //setting ball coordinate before releasing
            this.ball.setPosition(this.platform.getX(), this.platform.getY() - (PLATFORM_HEIGHT / 2.0) - BALL_RADIUS);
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
        this.ballReleased = true;                                                                                       //releasing ball
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1 && !(this.isLevelCompleted() || this.isRestartLevel())) {          //if pressed lmb and level in`t ended
            this.ballReleased = true;                                                                                   //releasing ball
        }


        //debugging tools
        else if (detail.getButton() == MouseEvent.BUTTON3 && detail.isAltDown()) {
            if (aimCount == 0) return;
            this.removeAllAims();
            this.aimCount = 0;
            this.checkWin();
            return;
        }                                  //win
        if (detail.getButton() == MouseEvent.BUTTON3 && detail.isControlDown()) {
            if (countOfLives == 0) return;
            for (int i = 0; i < this.countOfLives; i++) {
                this.remove(this.lives[i]);
            }
            this.countOfLives = 0;
            this.checkLose();
        }                                   //lose
    }


    //to control moving to next level
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {                                                                      //when we pressed on spase
            if (aimCount == 0) {                                                                                        //check if win
                this.levelCompleted = true;                                                                             //level completed
            } else if (this.countOfLives == 0) {                                                                        //check if lose
                this.restartLevel = true;                                                                               //restart level
            }
        }
    }


    //game loop
    @Override
    protected void onTick() {
        if (!this.ballReleased || this.countOfLives == 0 || aimCount == 0) {
            return;
        }                                                                                                               //checking if ball is released has lives and if there are aims


        this.ball.update();                                                                                             //moving ball
        this.ball.wallBounce();                                                                                         //bouncing from walls
        this.ball.platformBounce(this.platform);                                                                        //checking bounds with platform
        this.checkFall();                                                                                               //checking if ball felt
        this.checkAimCollision();                                                                                       //check collisions with aims
    }
}
