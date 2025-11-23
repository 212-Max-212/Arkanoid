package org.example;

import sk.upjs.jpaz2.Turtle;

public class Ball extends Turtle {


    //variable for velocity of ball
    private double velocityX = 0;
    private double velocityY = -5;


    //ball radius and previous Y
    private final static int radius = 8;
    private double previousY;


    //size of window and wall
    private final static int window_Width = 640;
    private final static int window_Height = 672;
    private final static int wall_Size = 32;


    //moving ball
    public void update() {
        //checking previous Y coord
        this.previousY = this.getY();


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


        if (this.getX() + this.radius >= this.window_Width - this.wall_Size) {  //collision with right wall
            this.velocityX = -this.velocityX;                                   //bounce ball
        }

        if (this.getX() - this.radius <= this.wall_Size) {                      //collision with left wall
            this.velocityX = -this.velocityX;
        }

        if (this.getY() - this.radius <= this.wall_Size) {                      //collision with top wall
            this.velocityY = -this.velocityY;
        }
    }


    //TODO
    public boolean is_lose() {
        if (this.getY() + this.radius >= this.window_Height) {
            System.out.println("Lose");
        }
        return false;
    }


    //collision with platform
    public void check_Platform_Collision(Platform platform) {
        if (platform == null) {
            return;
        }


        //variables for platform
        double platform_left = platform.getX() - platform.getWidth() / 2.0;
        double platform_right = platform.getX() + platform.getWidth() / 2.0;
        double platform_top = platform.getY() - platform.getHeight() / 2.0;


        //+-5 for better user experience
        boolean over_Platform_Left = (this.getX() + this.radius > platform_left - 5 && this.getX() - this.radius < platform.getX());
        boolean over_Platform_Right = (this.getX() + this.radius > platform.getX() && this.getX() - this.radius < platform_right + 5);
        boolean over_Platform_Middle = (this.getX() == platform.getX());


        //checking twice because if it hit left of right side it`d be like it path through it
        boolean crossed_Platform = ((this.previousY + this.radius <= platform_top && this.getY() + this.radius >= platform_top) ||
                (this.previousY - this.radius <= platform_top && this.getY() + this.radius >= platform_top));


        //bounce ball (dividing by 8 because I max number before is 40 and max speed `d be 5)
        if (over_Platform_Right && crossed_Platform) {      //bounce to right
            if (velocityX > 0) {
                this.velocityX = (platform.getX() + platform.getWidth() / 2.0 - this.getX()) / 8;
            } else {
                this.velocityX = -(platform.getX() + platform.getWidth() / 2.0 - this.getX()) / 8;
            }
            this.velocityY = -Math.abs(this.velocityY);
        }

        if (over_Platform_Left && crossed_Platform) {       //bounce to left
            if (this.velocityX < 0) {
                this.velocityX = -(this.getX() - platform.getX() + platform.getWidth() / 2.0) / 8;
            } else {
                this.velocityX = (this.getX() - platform.getX() + platform.getWidth() / 2.0) / 8;
            }
            this.velocityY = -Math.abs(this.velocityY);
        }

        if (over_Platform_Middle && crossed_Platform) {     //bounce to with no direction
            this.velocityX = 0;
            this.velocityY = -Math.abs(this.velocityY);
        }
    }
}
