package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Pane;
import sk.upjs.jpaz2.Turtle;

public class Ball extends Turtle {


    //boolean for checking if ball is released
    private boolean ball_Released = false;


    //count of ball lifes
    private int lifes = 5;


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


        if (this.getX() + radius >= window_Width - wall_Size || this.getX() - radius <= wall_Size) {                    //collision with right wall and left
            this.velocityX = -this.velocityX;                                                                           ////bounce ball
        }


        if (this.getY() - radius <= wall_Size) {                                                                        //collision with top wall
            this.velocityY = -this.velocityY;                                                                           ////bounce ball
        }
    }


    //Boolean to check if ball felt under screen
    public boolean is_fallen() {
        if (this.getY() - radius >= window_Height) {
            return true;
        }
        return false;
    }


    //collision with platform
    public void check_Platform_Collision(Platform platform) {
        if (platform == null || velocityY <= 0 || this.getY() > platform.getY()) return;


        //platform coordinates
        double platform_x = platform.getX();
        double platform_y = platform.getY();


        //variables for platform positions
        double platformLeft = platform_x - platform.getWidth() / 2.0;
        double platformRight = platform_x + platform.getWidth() / 2.0;
        double platformTop = platform_y - platform.getHeight() / 2.0;


        //check bounce
        if (this.getY() + radius >= platformTop && this.getX() >= platformLeft && this.getX() <= platformRight) {


            //position of hit(left,middle,right)
            double hit_Position = (this.getX() - platform_x) / (platform.getWidth() / 2.0);


            //hit position in interval (-1,1) and velocity can be from -5 till 5
            velocityX = hit_Position * 5;


            //ball will go up in every case (and game will have same dynamic)
            velocityY = -Math.abs(velocityY);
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


    //getter of lifes
    public int getLifes() {
        return lifes;
    }


    //setter of lifes
    public void setLifes(int lifes) {
        this.lifes = lifes;
    }


    //getter of radius
    public int getRadius() {
        return radius;
    }
}
