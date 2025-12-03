package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Pane;
import sk.upjs.jpaz2.Turtle;

import static org.example.DefaultPane.*;

public class Ball extends Turtle {


    //boolean to check aim broke
    private boolean broke;


    //boolean for checking if ball is released
    private boolean ball_Released = false;


    //count of ball lifes
    private int lifes = 5;


    //velocity of ball
    private final static double velocity = 5;
    private double velocityX = 0;
    private double velocityY = -velocity;


    //ball radius
    private final static int radius = 8;


    public Ball() {
        this.setShape(new ImageShape(getClass().getResource("/ball.png")));                                       //setting image for ball
    }


    //moving ball
    public void update(DefaultPane pane) {


        //finding new coordinates
        double newX = this.getX() + velocityX;
        double newY = this.getY() + velocityY;


        //setting new position
        this.setPosition(newX, newY);

        //checking collision
        this.check_Collision(pane);
    }


    //collisions with walls
    public void check_Collision(DefaultPane pane) {


        if (this.getX() + radius >= window_Width - wall_Block_Size || this.getX() - radius <= wall_Block_Size) {        //collision with right wall and left
            this.velocityX = -this.velocityX;                                                                           ////bounce ball
        }


        if (this.getY() - radius <= wall_Block_Size) {                                                                  //collision with top wall
            this.velocityY = -this.velocityY;                                                                           ////bounce ball
        }
    }


    //Boolean to check if ball felt under screen
    public boolean is_fallen() {
        return this.getY() - radius >= window_Height;
    }


    //collision with platform
    public void check_Platform_Collision(Platform platform) {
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
            velocityX = hit_Position * velocity;


            //ball will go up in every case (and game will have same dynamic)
            velocityY = -Math.abs(velocityY);
        }
    }


    //collision with aims
    public void check_Aim_Collision(Aim aim, Pane pane) {
        if (aim == null) {
            return;
        }                                                                                          //checking if aim is null


        //size of aim
        int aim_Width = aim.getAim_Width();
        int aim_Height = aim.getAim_Height();


        boolean collision = this.getX() + radius > aim.getX() - aim_Width / 2.0 &&                                      //boolean for check collision
                this.getX() - radius < aim.getX() + aim_Width / 2.0 &&
                this.getY() + radius > aim.getY() - aim_Height / 2.0 &&
                this.getY() - radius < aim.getY() + aim_Height / 2.0;


        if (!collision)
            return;                                                                                                     //if there was no collision


        double dx = Math.abs(this.getX() - aim.getX());                                                                 //distance to center on x coordinate
        double dy = Math.abs(this.getY() - aim.getY());                                                                 //distance to center on y coordinate


        if (dx > dy) {                                                                                                  //if hit from left or right side
            this.velocityX = -this.velocityX;
        } else {                                                                                                        //if hit from top or bottom side
            this.velocityY = -this.velocityY;
        }


        pane.remove(aim);                                                                                               //removing aim after collision
        broke = true;                                                                                                   //ball broke aim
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


    //getter of broke of aim
    public boolean isBroke() {
        return broke;
    }


    //setter of broke of aim
    public void setBroke(boolean broke) {
        this.broke = broke;
    }
}
