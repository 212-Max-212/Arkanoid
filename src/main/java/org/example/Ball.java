package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;
import static org.example.Boss.*;
import static org.example.DefaultPane.*;
import static org.example.Paddle.*;

public class Ball extends Turtle {


    private static final ImageShape BALL_SHAPE = new ImageShape(Ball.class.getResource("/ball.png"));             //image of ball


    private static final String HIT_SOUND = "/sounds/hit.wav";                                                          //hit sound
    private static final Sound sound = new Sound(HIT_SOUND);                                                            //making sound


    public static final int BALL_RADIUS = BALL_SHAPE.getWidth() / 2;                                                    //ball radius


    private static final double MAX_DISTANCE_TO_AIM =
            Math.sqrt(AIM_WIDTH * AIM_WIDTH + AIM_HEIGHT * AIM_HEIGHT) / 2.0 + BALL_RADIUS;                             //max distance to aim


    private static final int VELOCITY = 5;                                                                              //velocity of ball
    private double velocityX = 0;                                                                                       //X velocity
    private double velocityY = -VELOCITY;                                                                               //Y velocity


    //Ball constructor
    public Ball() {
        this.setShape(BALL_SHAPE);
    }


    //moving ball
    public void move() {
        this.setPosition(this.getX() + this.velocityX, this.getY() + this.velocityY);                             //setting new position
    }


    //collision with aims
    public boolean checkAimCollision(Aim aim) {
        if (aim == null)
            return false;                                                                                               //checking if aim is null


        if (this.distanceTo(aim.getX(), aim.getY()) > MAX_DISTANCE_TO_AIM) {                                            //checking if aim is close
            return false;
        }


        return this.getX() + BALL_RADIUS > aim.getX() - AIM_WIDTH / 2.0 &&
                this.getX() - BALL_RADIUS < aim.getX() + AIM_WIDTH / 2.0 &&
                this.getY() + BALL_RADIUS > aim.getY() - AIM_HEIGHT / 2.0 &&
                this.getY() - BALL_RADIUS < aim.getY() + AIM_HEIGHT / 2.0;                                              //return true if was collision
    }


    //bounce from aim
    public void aimBounce(Aim aim) {
        if (aim == null)
            return;                                                                                                     //check if aim is null


        double aimX = aim.getX();                                                                                       //aim X center coordinate
        double aimY = aim.getY();                                                                                       //aim Y center coordinate
        double dx = Math.abs(this.getX() - aimX) - AIM_WIDTH / 2.0;                                                     //distance to center of x coordinate
        double dy = Math.abs(this.getY() - aimY) - AIM_HEIGHT / 2.0;                                                    //distance to center of y coordinate


        if (dx > dy) {                                                                                                  //if hit from left or right side
            if (aimX > this.getX()) {                                                                                   //if hit from left
                this.velocityX = -Math.abs(this.velocityX);
            } else {                                                                                                    //if hit from right
                this.velocityX = Math.abs(this.velocityX);
            }
        } else {                                                                                                        //if hit from top or bottom side
            if (aimY > this.getY()) {                                                                                   //if hit from top
                this.velocityY = -Math.abs(this.velocityY);
            } else {                                                                                                    //if hit from bottom
                this.velocityY = Math.abs(this.velocityY);
            }
        }


        sound.play();                                                                                                   //playing hit sound
    }


    //collisions with walls
    public void wallBounce() {
        if (this.getX() + BALL_RADIUS >= PANE_WIDTH - WALL_SIZE) {                                                      //collision with right wall
            this.velocityX = -Math.abs(this.velocityX);                                                                 //bounce ball
        }
        if (this.getX() - BALL_RADIUS <= WALL_SIZE) {                                                                   //collision with left wall
            this.velocityX = Math.abs(this.velocityX);                                                                  //bounce ball
        }
        if (this.getY() - BALL_RADIUS <= WALL_SIZE) {                                                                   //collision with top wall
            this.velocityY = Math.abs(this.velocityY);                                                                  //bounce ball
        }
    }


    //bounce from paddle
    public void paddleBounce(Paddle paddle) {
        if (velocityY <= 0)
            return;                                                                                                     //if ball moving upper we don`t need to check collision


        double paddleTop = paddle.getY() - PADDLE_HEIGHT / 2.0;                                                         //paddle top coordinate
        double ballBottom = getY() + BALL_RADIUS;


        if (ballBottom < paddleTop || this.getY() > paddleTop)
            return;                                                                                                     //if ball don`t touch paddle we don`t need to check collision


        double paddleX = paddle.getX();                                                                                 //paddle x coordinate


        //variables for paddle positions
        double paddleLeft = paddleX - (PADDLE_WIDTH / 2.0);
        double paddleRight = paddleX + (PADDLE_WIDTH / 2.0);


        if (ballBottom >= paddleTop && this.getX() >= paddleLeft && this.getX() <= paddleRight) {                       //check collision and bouncing
            double hitPosition = (this.getX() - paddleX) / (PADDLE_WIDTH / 2.0);                                        //position of hit(left,middle,right)
            velocityX = hitPosition * VELOCITY;                                                                         //hit position in interval (-1,1) and velocity can be from -5 till 5
            velocityY = -Math.abs(velocityY);                                                                           //ball will go up in every case (and game will have same dynamic)
        }
    }


    //bounce from boss
    public void bossBounce(Boss boss) {
        if (boss == null)
            return;                                                                                                     //returning if there is no boss


        double ballLeft = getX() - BALL_RADIUS;
        double ballRight = getX() + BALL_RADIUS;
        double ballTop = getY() - BALL_RADIUS;
        double ballBottom = getY() + BALL_RADIUS;


        double bossLeft = boss.getX() - BOSS_WIDTH / 2.0 + BOSS_LEFT_BORDER;
        double bossRight = boss.getX() + BOSS_WIDTH / 2.0 - BOSS_RIGHT_BORDER;
        double bossTop = boss.getY() - BOSS_HEIGHT / 2.0 + BOSS_HEIGHT_BORDER;
        double bossBottom = boss.getY() + BOSS_HEIGHT / 2.0 - BOSS_HEIGHT_BORDER;


        if (ballRight < bossLeft || ballLeft > bossRight ||
                ballBottom < bossTop || ballTop > bossBottom) {                                                         //if there was no bounce return
            return;
        }


        double bounceX = Math.min(ballRight - bossLeft, bossRight - ballLeft);                                          //min of left and right collision
        double bounceY = Math.min(ballBottom - bossTop, bossBottom - ballTop);                                          //min of top and bottom collision


        if (bounceX < bounceY) {                                                                                        //if bounce from left or right
            if (velocityX == 0 && this.getX() < bossLeft) {                                                             //fixing bounce problem for velocity 0
                velocityX = -Math.abs(VELOCITY);
            } else if (velocityX == 0 && this.getX() > bossRight) {                                                     //fixing bounce problem for velocity 0
                velocityX = Math.abs(VELOCITY);
            } else {                                                                                                    //bouncing
                velocityX = -velocityX;
            }
        } else {                                                                                                        //if bounce from top or bottom
            if (this.getY() > bossTop) {                                                                                //fixing bounce from top
                velocityY = Math.abs(VELOCITY);
            } else if (this.getY() < bossBottom) {                                                                      //fixing bounce from bottom
                velocityY = -Math.abs(VELOCITY);
            } else {                                                                                                    //bouncing
                velocityY = -velocityY;
            }
        }


        sound.play();                                                                                                   //playing hit sound
        boss.takeDamage();                                                                                              //removing boss`s life
    }


    //setter of VelocityX
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
}