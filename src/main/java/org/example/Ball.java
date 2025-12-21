package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;
import static org.example.DefaultPane.*;
import static org.example.Platform.PLATFORM_HEIGHT;
import static org.example.Platform.PLATFORM_WIDTH;

public class Ball extends Turtle {


    private static final int VELOCITY = 5;                                                                              //velocity of ball
    public static final int BALL_RADIUS = 8;                                                                            //ball radius
    private static final double AIM_DISTANCE = Math.sqrt(Math.pow(AIM_WIDTH, 2) + Math.pow(AIM_HEIGHT, 2)) + BALL_RADIUS;//distance to aim
    private double velocityX = 0;                                                                                       //X velocity
    private double velocityY = -VELOCITY;                                                                               //Y velocity


    //Ball constructor
    public Ball() {
        this.setShape(new ImageShape(this.getClass().getResource("/ball.png")));
    }


    //moving ball
    public void update() {
        this.setPosition(this.getX() + this.velocityX, this.getY() + this.velocityY);                             //setting new position
    }


    //collision with aims
    public boolean checkAimCollision(Aim aim) {
        if (aim == null || this.distanceTo(aim.getX(), aim.getY()) > AIM_DISTANCE) {
            return false;
        }                                //checking if aim is null or if ball is close to aim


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
        double dx = Math.abs(this.getX() - aimX) - BALL_RADIUS;                                                         //distance to center on x coordinate
        double dy = Math.abs(this.getY() - aimY) + BALL_RADIUS;                                                         //distance to center on y coordinate


        if (dx > dy) {                                                                                                  //if hit from left or right side
            if (aimX > this.getX()) {                                                                                   /*if hit from left*/
                this.velocityX = -Math.abs(this.velocityX);
            } else {                                                                                                    /*if hit from right*/
                this.velocityX = Math.abs(this.velocityX);
            }
        } else {                                                                                                        //if hit from top or bottom side
            if (aimY > this.getY()) {                                                                                   /*if hit from top*/
                this.velocityY = -Math.abs(this.velocityY);
            } else {                                                                                                    /*if hit from bottom*/
                this.velocityY = Math.abs(this.velocityY);
            }
        }
    }


    //collisions with walls
    public void wallBounce() {
        if (this.getX() + BALL_RADIUS >= PANE_WIDTH - WALL_BLOCK_SIZE) {                                                //collision with right wall
            this.velocityX = -Math.abs(this.velocityX);                                                                 ////bounce ball
        } else if (this.getX() - BALL_RADIUS <= WALL_BLOCK_SIZE) {                                                      //collision with left wall
            this.velocityX = Math.abs(this.velocityX);                                                                  ////bounce ball
        } else if (this.getY() - BALL_RADIUS <= WALL_BLOCK_SIZE) {                                                      //collision with top wall
            this.velocityY = Math.abs(this.velocityY);                                                                  ////bounce ball
        }
    }


    //bounce from platform
    public void platformBounce(Platform platform) {
        if (velocityY <= 0)
            return;                                                                                                     //if ball moving upper we don`t need to check collision


        double platformTop = platform.getY() - PLATFORM_HEIGHT / 2.0;                                                   //platform top coordinate


        if (this.getY() + BALL_RADIUS < platformTop ||
                this.getY() - BALL_RADIUS > platform.getY())
            return;                                                                                                     //if ball don`t touch platform we don`t need to check collision


        double platformX = platform.getX();                                                                             //platform x coordinate


        //variables for platform positions
        double platformLeft = platformX - (PLATFORM_WIDTH / 2.0);
        double platformRight = platformX + (PLATFORM_WIDTH / 2.0);


        if (this.getY() + BALL_RADIUS >= platformTop && this.getX() >= platformLeft && this.getX() <= platformRight) {  //check collision and bouncing
            double hitPosition = (this.getX() - platformX) / (PLATFORM_WIDTH / 2.0);                                    //position of hit(left,middle,right)
            velocityX = hitPosition * VELOCITY;                                                                         //hit position in interval (-1,1) and velocity can be from -5 till 5
            velocityY = -Math.abs(velocityY);                                                                           //ball will go up in every case (and game will have same dynamic)
        }
    }


    //boolean to check if ball felt under screen
    public boolean hasFallen() {
        return this.getY() - BALL_RADIUS >= PANE_HEIGHT;
    }


    //setter of VelocityX
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
}