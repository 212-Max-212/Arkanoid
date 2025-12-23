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
import static org.example.Paddle.*;

public class GamePane extends DefaultPane {


    private static final ImageShape LIFE_SHAPE = new ImageShape(GamePane.class.getResource("/life.png"));         //image of life
    private static final ImageShape HINT_SHAPE = new ImageTurtleShape(GamePane.class.getResource("/hint.png"));   //image of hint
    private static final ImageShape LOSE_SHAPE = new ImageShape(GamePane.class.getResource("/lose_text.png"));    //image of lose text
    private static final ImageShape WIN_SHAPE = new ImageShape(GamePane.class.getResource("/win_text.png"));      //image of win text
    private static final int TICK_PERIOD_MS = 8;                                                                        //tick period
    private static final int LIFE_WIDTH = LIFE_SHAPE.getWidth();                                                        //width of life
    public static final int PADDLE_LEVEL_HEIGHT = LIFE_SHAPE.getHeight() + 1;                                           //height of paddle from bottom
    private boolean restartLevel;                                                                                       //boolean for checking if we need to restart level
    private boolean levelCompleted;                                                                                     //boolean for checking if we completed level
    private boolean ballReleased;                                                                                       //boolean for checking if ball is released
    private int aimCount;                                                                                               //count of breakable aims
    private int countOfLives = 5;                                                                                       //count of ball lives
    private final Turtle[] lives = new Turtle[this.countOfLives];                                                       //adding lives
    private final List<Aim> aims;                                                                                       //List of aims
    private Paddle paddle;                                                                                              //making paddle
    private Ball ball;                                                                                                  //making ball
    private Boss boss;


    //GamePane constructor
    public GamePane() {
        super();
        aims = new ArrayList<>();                                                                                       //initialize aims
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


    //drawing hint
    public void drawHint() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(HINT_SHAPE);                                                                                   //setting image of hint
        this.add(painter);                                                                                              //adding turtle to GamePane
        painter.setY(PANE_HEIGHT / 1.25);                                                                               //setting hint height
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);                                                                                           //removing turtle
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
        this.ball.setPosition(this.paddle.getX(),
                this.paddle.getY() - (PADDLE_HEIGHT / 2.0) - BALL_RADIUS + PADDLE_LEVEL_HEIGHT);                     //setting ball coordinate before releasing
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
        Aim aim = new Aim(isBreakable, yrgb);
        this.add(aim);
        aim.setPosition(x, y);
        this.aims.add(aim);
    }


    //removing all aims from Pane
    public void removeAll() {
        for (Aim aim : aims) {
            this.remove(aim);
        }
        aims.clear();
    }


    //checking collisions with aims
    public void AimCollision() {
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
        this.ballReleased = false;                                                                                      //setting ball released false to set it chained with paddle
        this.ball.setPosition(this.paddle.getX(),
                this.paddle.getY() - (PADDLE_HEIGHT / 2.0) - BALL_RADIUS + PADDLE_LEVEL_HEIGHT);                     //returning ball on paddle
        this.ball.setVelocityX(0);                                                                                      //setting velocityX 0 to move it straight to top
        this.remove(this.lives[countOfLives - 1]);                                                                      //removing life
        this.countOfLives = this.countOfLives - 1;                                                                      //removing 1 life of ball
        this.checkLose();                                                                                               //check lose
    }


    //losing mechanic
    public void checkLose() {
        if (this.countOfLives != 0)
            return;                                                                                                     //check if ball has life
        endOfLevel(LOSE_SHAPE);                                                                                         //showing lose image
    }


    //winning mechanic
    public void checkWin() {
        if (aimCount != 0) {
            return;                                                                                                     //check if there are aims
        }


        endOfLevel(WIN_SHAPE);                                                                                          //showing win image


        //writing current level number + 1 to file with levels
        try {


            //correcting possible file problems
            File file = new File("Levels.txt");
            if (!file.exists()) {
                try (PrintWriter pw = new PrintWriter(file)) {
                    pw.println(-1);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }


            int levelNumber;


            Scanner sc = new Scanner(new File("Levels.txt"));


            //reading level number
            if (sc.hasNextInt()) {                                                                                      //if int input
                levelNumber = sc.nextInt();
                if (levelNumber < 0 || levelNumber > 5) {                                                               //if wrong int input
                    levelNumber = -2;
                }
            } else {                                                                                                    //if wrong input
                levelNumber = -2;
            }
            sc.close();


            PrintWriter pw = new PrintWriter("Levels.txt");
            pw.flush();                                                                                                 //deleting old data
            pw.println(levelNumber + 1);                                                                                //writing current level number + 1
            pw.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException();
        }
    }


    //end of level and draw text
    public void endOfLevel(ImageShape image) {
        this.remove(this.ball);                                                                                         //removing ball
        this.remove(this.paddle);                                                                                       //removing paddle
        this.removeAll();                                                                                               //removing all to see full image
        this.drawHint();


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
        if (this.isLevelCompleted() || this.isRestartLevel())
            return;                                                                                                     //if level ended
        if (x < PADDLE_WIDTH / 2.0 + WALL_SIZE) {                                                                       //if paddle near left board
            this.paddle.setX(PADDLE_WIDTH / 2.0 + WALL_SIZE);
        } else {                                                                                                        //if paddle between boards or near to right board
            this.paddle.setX(Math.min(x, PANE_WIDTH - PADDLE_WIDTH / 2.0 - WALL_SIZE));
        }


        if (!this.ballReleased) {                                                                                       //setting ball coordinate before releasing
            this.ball.setPosition(this.paddle.getX(),
                    this.paddle.getY() - (PADDLE_HEIGHT / 2.0) - BALL_RADIUS + PADDLE_LEVEL_HEIGHT);
        }
    }


    //moving paddle
    @Override
    protected void onMouseMoved(int x, int y, MouseEvent detail) {
        this.movingPaddle(x);
    }


    //moving paddle and releasing ball (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.movingPaddle(x);
        this.ballReleased = true;
    }


    //releasing ball
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1 && !(this.isLevelCompleted() || this.isRestartLevel())) {          //if pressed lmb and level in`t ended
            this.ballReleased = true;
        }


        //debugging tools
        else if (detail.getButton() == MouseEvent.BUTTON3 && detail.isAltDown()) {
            if (aimCount == 0) return;
            this.removeAll();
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
                this.levelCompleted = true;
            } else if (this.countOfLives == 0) {                                                                        //check if lose
                this.restartLevel = true;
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
        if (!this.ballReleased || this.countOfLives == 0 || aimCount == 0) {                                            //checking if ball is released has lives and if there are aims
            return;
        }


        this.ball.move();
        this.ball.wallBounce();
        this.ball.paddleBounce(this.paddle);
        this.ball.bossBounce(this.boss);
        this.checkFall();
        this.AimCollision();
    }
}
