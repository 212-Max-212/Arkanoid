package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;
import static org.example.DefaultPane.*;
import static org.example.Platform.PLATFORM_HEIGHT;
import static org.example.Platform.PLATFORM_WIDTH;

public class Ball extends Turtle {


    private static final double VELOCITY = 5;                                                                           //velocity of ball
    public static final int BALL_RADIUS = 8;                                                                            //ball radius


    //distance to aim
    private static final double AIM_DIAGONAL_DISTANCE = Math.sqrt(Math.pow(AIM_WIDTH, 2) + Math.pow(AIM_HEIGHT, 2)) + BALL_RADIUS;


    //X and Y velocities
    private double velocityX = 0;
    private double velocityY = -VELOCITY;


    //Ball constructor
    public Ball() {
        this.setShape(new ImageShape(this.getClass().getResource("/ball.png")));                                  //setting image for ball
    }


    //moving ball
    public void update() {
        this.setPosition(this.getX() + this.velocityX, this.getY() + this.velocityY);                             //setting new position
    }


    //collisions with walls
    public void wallBounce() {
        if (this.getX() + BALL_RADIUS >= PANE_WIDTH - WALL_BLOCK_SIZE) {                                                //collision with right wall
            this.velocityX = -Math.abs(this.velocityX);                                                                 ////bounce ball
        } else if (this.getX() - BALL_RADIUS <= WALL_BLOCK_SIZE) {                                                      //collision with left wall
            this.velocityX = Math.abs(this.velocityX);
        } else if (this.getY() - BALL_RADIUS <= WALL_BLOCK_SIZE) {                                                      //collision with top wall
            this.velocityY = Math.abs(this.velocityY);                                                                  ////bounce ball
        }
    }


    //boolean to check if ball felt under screen
    public boolean isFelt() {
        return this.getY() - BALL_RADIUS >= PANE_HEIGHT;
    }


    //bounce from platform
    public void platformBounce(Platform platform) {
        if (velocityY <= 0)
            return;                                                                                                     //if ball moving upper we don`t need to check collision


        //platform top coordinate
        double platformTop = platform.getY() - PLATFORM_HEIGHT / 2.0;


        //if ball don`t touch platform we don`t need to check collision
        if (this.getY() + BALL_RADIUS < platformTop ||
                this.getY() - BALL_RADIUS > platform.getY()) return;


        double platformX = platform.getX();                                                                            //platform x coordinate


        //variables for platform positions
        double platformLeft = platformX - (PLATFORM_WIDTH / 2.0);
        double platformRight = platformX + (PLATFORM_WIDTH / 2.0);


        //check collision and bouncing
        if (this.getY() + BALL_RADIUS >= platformTop && this.getX() >= platformLeft && this.getX() <= platformRight) {


            //position of hit(left,middle,right)
            double hit_Position = (this.getX() - platformX) / (PLATFORM_WIDTH / 2.0);


            //hit position in interval (-1,1) and velocity can be from -5 till 5
            velocityX = hit_Position * VELOCITY;


            //ball will go up in every case (and game will have same dynamic)
            velocityY = -Math.abs(velocityY);
        }
    }


    //collision with aims
    public boolean checkAimCollision(Aim aim) {


        //if aim is null or if aim is too far we don`t need to check collision
        if (aim == null || this.distanceTo(aim.getX(), aim.getY()) > AIM_DIAGONAL_DISTANCE) {
            return false;
        }                       //checking if aim is null or if ball is close to aim


        return this.getX() + BALL_RADIUS > aim.getX() - AIM_WIDTH / 2.0 &&
                this.getX() - BALL_RADIUS < aim.getX() + AIM_WIDTH / 2.0 &&
                this.getY() + BALL_RADIUS > aim.getY() - AIM_HEIGHT / 2.0 &&
                this.getY() - BALL_RADIUS < aim.getY() + AIM_HEIGHT / 2.0;                                              //return true if was collision
    }


    //bounce from aim
    public void aimBounce(Aim aim) {
        if (aim == null)
            return;                                                                                                     //check if aim is null


        //aim center coordinate
        double aimX = aim.getX();
        double aimY = aim.getY();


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


    //setter of VelocityX
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
}