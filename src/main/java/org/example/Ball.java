package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import static org.example.DefaultPane.*;

public class Ball extends Turtle {


    //velocity of ball
    private static final double VELOCITY = 5;
    private double velocityX = 0;
    private double velocityY = -VELOCITY;


    //ball radius
    private static final int radius = 8;


    //distance to aim
    private static final double AIM_DIAGONAL_DISTANCE = Math.sqrt(Math.pow(Aim.getAimWidth(), 2) + Math.pow(Aim.getAimHeight(), 2)) + radius;


    //Ball constructor
    public Ball() {
        this.setShape(new ImageShape(this.getClass().getResource("/ball.png")));                                  //setting image for ball
    }


    //moving ball
    public void update() {


        //setting new position
        this.setPosition(this.getX() + this.velocityX, this.getY() + this.velocityY);
    }


    //collisions with walls
    public void wallBounce() {


        if (this.getX() + radius >= WINDOW_WIDTH - WALL_BLOCK_SIZE) {                                                   //collision with right wall
            this.velocityX = -Math.abs(this.velocityX);                                                                 ////bounce ball
        } else if (this.getX() - radius <= WALL_BLOCK_SIZE) {                                                           //collision with left wall
            this.velocityX = Math.abs(this.velocityX);
        } else if (this.getY() - radius <= WALL_BLOCK_SIZE) {                                                           //collision with top wall
            this.velocityY = Math.abs(this.velocityY);                                                                  ////bounce ball
        }
    }


    //boolean to check if ball felt under screen
    public boolean isFelt() {
        return this.getY() - radius >= WINDOW_HEIGHT;
    }


    //bounce from platform
    public void platformBounce(Platform platform) {


        //we don`t need to check collision if platform is null or if ball moving upper
        if (platform == null || velocityY <= 0) return;


        //platform top coordinate
        double platformTop = platform.getY() - Platform.getHeight() / 2.0;


        //if ball don`t touch platform we don`t need to check collision
        if (this.getY() + radius < platformTop ||
                this.getY() - radius > platform.getY()) return;


        //platform coordinates
        double platform_X = platform.getX();


        //variables for platform positions
        double platformLeft = platform_X - Platform.getWidth() / 2.0;
        double platformRight = platform_X + Platform.getWidth() / 2.0;


        //check bounce
        if (this.getY() + radius >= platformTop && this.getX() >= platformLeft && this.getX() <= platformRight) {


            //position of hit(left,middle,right)
            double hit_Position = (this.getX() - platform_X) / (Platform.getWidth() / 2.0);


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


        //size of aim
        int aim_Width = Aim.getAimWidth();
        int aim_Height = Aim.getAimHeight();


        return this.getX() + radius > aim.getX() - aim_Width / 2.0 &&
                this.getX() - radius < aim.getX() + aim_Width / 2.0 &&
                this.getY() + radius > aim.getY() - aim_Height / 2.0 &&
                this.getY() - radius < aim.getY() + aim_Height / 2.0;                                                   //return true if was collision
    }


    //bounce from aim
    public void aimBounce(Aim aim) {
        if (aim == null)
            return;                                                                                                     //check if aim is null


        //aim center coordinate
        double aim_X = aim.getX();
        double aim_Y = aim.getY();


        double dx = Math.abs(this.getX() - aim_X) - radius;                                                             //distance to center on x coordinate
        double dy = Math.abs(this.getY() - aim_Y) + radius;                                                             //distance to center on y coordinate


        if (dx > dy) {                                                                                                  //if hit from left or right side
            if (aim_X > this.getX()) {                                                                                  /*if hit from left*/
                this.velocityX = -Math.abs(this.velocityX);
            } else {                                                                                                    /*if hit from right*/
                this.velocityX = Math.abs(this.velocityX);
            }
        } else {                                                                                                        //if hit from top or bottom side
            if (aim_Y > this.getY()) {                                                                                  /*if hit from top*/
                this.velocityY = -Math.abs(this.velocityY);
            } else {                                                                                                    /*if hit from bottom*/
                this.velocityY = Math.abs(this.velocityY);
            }
        }
    }


    //getter of radius
    public int getRadius() {
        return radius;
    }


    //setter of VelocityX
    public void setVelocityX(double velocityX) {
        this.velocityX = velocityX;
    }
}