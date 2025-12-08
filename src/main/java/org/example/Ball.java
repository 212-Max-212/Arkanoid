package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import static org.example.DefaultPane.*;

public class Ball extends Turtle {


    //velocity of ball
    private final static double VELOCITY = 5;
    private double velocityX = 0;
    private double velocityY = -VELOCITY;


    //ball radius
    private final static int radius = 8;


    //Ball constructor
    public Ball() {
        this.setShape(new ImageShape(getClass().getResource("/ball.png")));                                       //setting image for ball
    }


    //moving ball
    public void update(DefaultPane pane) {


        //setting new position
        this.setPosition(this.getX() + this.velocityX, this.getY() + this.velocityY);


        //checking collision
        this.wall_Bounce(pane);
    }


    //collisions with walls
    public void wall_Bounce(DefaultPane pane) {


        if (this.getX() + radius >= WINDOW_WIDTH - WALL_BLOCK_SIZE || this.getX() - radius <= WALL_BLOCK_SIZE) {        //collision with right wall and left
            this.velocityX = -this.velocityX;                                                                           ////bounce ball
        }


        if (this.getY() - radius <= WALL_BLOCK_SIZE) {                                                                  //collision with top wall
            this.velocityY = -this.velocityY;                                                                           ////bounce ball
        }
    }


    //boolean to check if ball felt under screen
    public boolean is_fallen() {
        return this.getY() - radius >= WINDOW_HEIGHT;
    }


    //bounce from platform
    public void platform_Bounce(Platform platform) {
        //we don`t need to check collision if platform null or if ball moving upper or if ball don`t touch platform
        if (platform == null || velocityY <= 0 || this.getY() > platform.getY()) return;


        //platform coordinates
        double platform_X = platform.getX();
        double platform_Y = platform.getY();


        //variables for platform positions
        double platformLeft = platform_X - platform.getWidth() / 2.0;
        double platformRight = platform_X + platform.getWidth() / 2.0;
        double platformTop = platform_Y - platform.getHeight() / 2.0;


        //check bounce
        if (this.getY() + radius >= platformTop && this.getX() >= platformLeft && this.getX() <= platformRight) {


            //position of hit(left,middle,right)
            double hit_Position = (this.getX() - platform_X) / (platform.getWidth() / 2.0);


            //hit position in interval (-1,1) and velocity can be from -5 till 5
            velocityX = hit_Position * VELOCITY;


            //ball will go up in every case (and game will have same dynamic)
            velocityY = -Math.abs(velocityY);
        }
    }


    //collision with aims
    public boolean check_Aim_Collision(Aim aim) {
        if (aim == null)
            return false;                                                                                               //checking if aim is null


        //size of aim
        int aim_Width = aim.getAim_Width();
        int aim_Height = aim.getAim_Height();


        //if aim is too far we don`t need to check collision
        if (this.distanceTo(aim.getX(), aim.getY()) > Math.sqrt(Math.pow(aim_Width, 2) + Math.pow(aim_Height, 2)) + radius)
            return false;


        boolean collision = this.getX() + radius > aim.getX() - aim_Width / 2.0 &&                                      //boolean for check collision
                this.getX() - radius < aim.getX() + aim_Width / 2.0 &&
                this.getY() + radius > aim.getY() - aim_Height / 2.0 &&
                this.getY() - radius < aim.getY() + aim_Height / 2.0;


        return collision;                                                                                               //if there was collision returns true
    }


    //bounce from aim
    public void aim_Bounce(Aim aim) {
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