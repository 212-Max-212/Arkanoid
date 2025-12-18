package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    private static final int aim_Width = 64;                                                                            //aim width
    private static final int aim_Height = 32;                                                                           //aim height
    private int score = 100;                                                                                            //score for aim
    private boolean breackable = true;                                                                                  //boolean to chose if ball can break aim


    //aims images
    private static final ImageShape YELLOW_SHAPE = new ImageShape(Aim.class.getResource("/yellow_aim.png"));
    private static final ImageShape RED_SHAPE = new ImageShape(Aim.class.getResource("/red_aim.png"));
    private static final ImageShape GREEN_SHAPE = new ImageShape(Aim.class.getResource("/green_aim.png"));
    private static final ImageShape BLUE_SHAPE = new ImageShape(Aim.class.getResource("/blue_aim.png"));
    private static final ImageShape UNBREAKABLE_SHAPE = new ImageShape(Aim.class.getResource("/unbreakable_aim.png"));


    //Aim constructor
    public Aim(boolean breakable, int n) {


        if (!breakable) {                                                                                               //making unbreakable aim
            this.setShape(UNBREAKABLE_SHAPE);                                                                           //setting aim image
            this.score = 0;                                                                                             //setting 0 points for unbreakable aim
            this.breackable = false;                                                                                    //making it unbreakable
        } else {                                                                                                        //making breakable aim
            switch (n % 4) {                                                                                            //choosing color of aim
                case 0:
                    this.setShape(YELLOW_SHAPE);                                                                        //setting aim image
                    break;                                                                                              //ending method
                case 1:
                    this.setShape(RED_SHAPE);
                    break;
                case 2:
                    this.setShape(GREEN_SHAPE);
                    break;
                case 3:
                    this.setShape(BLUE_SHAPE);
                    break;
            }
        }
    }


    //getter of aim width
    static int getAim_Width() {
        return aim_Width;
    }


    //getter of aim height
    static int getAim_Height() {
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
