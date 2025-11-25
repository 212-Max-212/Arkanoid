package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Ball extends Turtle {


    //boolean for checking if ball is released
    private boolean ball_Released = false;


    //velocity of ball
    private double velocityX = 0;
    private double velocityY = -5;


    //ball radius
    private final static int radius = 8;


    //size of window and wall
    private final static int window_Width = 640;
    private final static int window_Height = 672;
    private final static int wall_Size = 32;


    public Ball() {
        this.setShape(new ImageShape(getClass().getResource("/ball.png")));                                       //setting image for ball
    }


    //moving ball
    public void update() {


        //finding new coordinates
        double newX = this.getX() + velocityX;
        double newY = this.getY() + velocityY;


        //setting new position
        this.setPosition(newX, newY);

        //checking collision
        this.check_Collision();
    }


    //collisions with walls
    public void check_Collision() {


        if (this.getX() + radius >= window_Width - wall_Size) {                                                         //collision with right wall
            this.velocityX = -this.velocityX;                                                                           ////bounce ball
        } else if (this.getX() - radius <= wall_Size) {                                                                        //collision with left wall
            this.velocityX = -this.velocityX;
        } else if (this.getY() - radius <= wall_Size) {                                                                        //collision with top wall
            this.velocityY = -this.velocityY;
        }
    }


    //TODO
    public boolean is_lose() {
        if (this.getY() + radius >= window_Height) {
            System.out.println("Lose");
        }
        return false;
    }


    //collision with platform
    public void check_Platform_Collision(Platform platform) {
        if (platform == null || this.velocityY <= 0) {
            return;
        }


        //variables for platform
        double platform_left = platform.getX() - platform.getWidth() / 2.0;
        double platform_right = platform.getX() + platform.getWidth() / 2.0;
        double platform_top = platform.getY() - platform.getHeight() / 2.0;


        //+-3 for better user experience
        boolean over_Platform_Left = (this.getX() + radius > platform_left - 3 && this.getX() - radius < platform.getX());
        boolean over_Platform_Right = (this.getX() + radius > platform.getX() && this.getX() - radius < platform_right + 3);
        boolean over_Platform_Middle = (this.getX() == platform.getX());


        //checking if ball hit platform
        boolean hit_Platform = this.getY() + radius >= platform_top;


        //bounce ball (dividing by 8 because I max number before is 40 and max speed`d be 5)
        if (over_Platform_Right && hit_Platform) {                                                                      //bounce to right
            if (velocityX > 0) {
                this.velocityX = (platform.getX() + platform.getWidth() / 2.0 - this.getX()) / 8;
            } else {
                this.velocityX = -(platform.getX() + platform.getWidth() / 2.0 - this.getX()) / 8;
            }
            this.velocityY = -Math.abs(this.velocityY);


        } else if (over_Platform_Left && hit_Platform) {                                                                //bounce to left
            if (this.velocityX < 0) {
                this.velocityX = -(this.getX() - platform.getX() + platform.getWidth() / 2.0) / 8;
            } else {
                this.velocityX = (this.getX() - platform.getX() + platform.getWidth() / 2.0) / 8;
            }
            this.velocityY = -Math.abs(this.velocityY);


        } else if (over_Platform_Middle && hit_Platform) {                                                              //bounce to top
            this.velocityX = 0;
            this.velocityY = -Math.abs(this.velocityY);
        }
    }


    //getter of ball_Released
    public boolean isBall_Released() {
        return ball_Released;
    }


    //setter of ball_released
    public void setBall_Released(boolean ball_Released) {
        this.ball_Released = ball_Released;
    }
}
