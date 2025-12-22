package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    //aims images
    private static final ImageShape YELLOW_SHAPE = new ImageShape(Aim.class.getResource("/yellow_aim.png"));
    private static final ImageShape RED_SHAPE = new ImageShape(Aim.class.getResource("/red_aim.png"));
    private static final ImageShape GREEN_SHAPE = new ImageShape(Aim.class.getResource("/green_aim.png"));
    private static final ImageShape BLUE_SHAPE = new ImageShape(Aim.class.getResource("/blue_aim.png"));
    private static final ImageShape UNBREAKABLE_SHAPE = new ImageShape(Aim.class.getResource("/unbreakable_aim.png"));


    public static final int AIM_WIDTH = UNBREAKABLE_SHAPE.getWidth();                                                   //aim width
    public static final int AIM_HEIGHT = UNBREAKABLE_SHAPE.getHeight();                                                 //aim height
    private boolean isBreakable = true;                                                                                 //boolean to check if ball can break aim


    //Aim constructor
    public Aim(boolean breakable, int yrgb) {
        if (!breakable) {                                                                                               //making unbreakable aim
            this.setShape(UNBREAKABLE_SHAPE);                                                                           //setting aim image
            this.isBreakable = false;                                                                                   //making it unbreakable
        } else {                                                                                                        //making breakable aim
            switch (yrgb % 4) {                                                                                         //choosing color of aim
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


    //getter of breakable
    public boolean isBreakable() {
        return isBreakable;
    }
}
