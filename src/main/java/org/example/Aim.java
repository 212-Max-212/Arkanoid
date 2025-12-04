package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    private int aim_Width = 32;                                                                                         //aim width
    private int aim_Height = 16;                                                                                        //aim height
    private int score = 100;                                                                                            //score for aim
    private boolean breackable = true;                                                                                  //boolean to chose if ball can break aim


    //Aim constructor
    public Aim(boolean breakable) {


        if (!breakable) {                                                                                               //making unbreakable aim
            this.setShape(new ImageShape(getClass().getResource("/unbreakable_aim.png")));                        //setting aim image
            this.score = 0;                                                                                             //setting 0 points for unbreakable aim
            this.breackable = false;                                                                                    //making it unbreakable
        } else {                                                                                                        //making breakable aim
            switch ((int) (Math.random() * 4)) {                                                                        //randomly choosing color
                case 0:
                    this.setShape(new ImageShape(getClass().getResource("/yellow_aim.png")));                     //setting aim image
                    break;                                                                                              //ending method
                case 1:
                    this.setShape(new ImageShape(getClass().getResource("/red_aim.png")));
                    break;
                case 2:
                    this.setShape(new ImageShape(getClass().getResource("/green_aim.png")));
                    break;
                case 3:
                    this.setShape(new ImageShape(getClass().getResource("/blue_aim.png")));
                    break;
            }
        }
    }


    //getter of aim width
    public int getAim_Width() {
        return aim_Width;
    }


    //getter of aim height
    public int getAim_Height() {
        return aim_Height;
    }


    //getter of breackable property
    public boolean isBreackable() {
        return breackable;
    }


    //getter of score for aim
    public int getScore() {
        return score;
    }
}
