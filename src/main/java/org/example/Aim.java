package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    //aims images
    private static final ImageShape YELLOW_SHAPE = new ImageShape(Aim.class.getResource("/images/aims/yellow_aim.png"));
    private static final ImageShape RED_SHAPE = new ImageShape(Aim.class.getResource("/images/aims/red_aim.png"));
    private static final ImageShape GREEN_SHAPE = new ImageShape(Aim.class.getResource("/images/aims/green_aim.png"));
    private static final ImageShape BLUE_SHAPE = new ImageShape(Aim.class.getResource("/images/aims/blue_aim.png"));
    private static final ImageShape UNBREAKABLE_SHAPE = new ImageShape(Aim.class.getResource("/images/aims/unbreakable_aim.png"));


    public static final int AIM_WIDTH = UNBREAKABLE_SHAPE.getWidth();                                                   //aim width
    public static final int AIM_HEIGHT = UNBREAKABLE_SHAPE.getHeight();                                                 //aim height
    private final boolean isBreakable;                                                                                  //boolean to check if ball can break aim


    //Aim constructor
    public Aim(boolean breakable, int yrgb) {
        if (!breakable) {                                                                                               //making unbreakable aim
            this.setShape(UNBREAKABLE_SHAPE);
        } else {                                                                                                        //making breakable aim
            switch (yrgb % 4) {                                                                                         //choosing color of aim
                case 0:
                    this.setShape(YELLOW_SHAPE);
                    break;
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
        this.isBreakable = breakable;                                                                                   //setting breakable of aim on true or false
    }


    //getter of breakable of aim
    public boolean isBreakable() {
        return this.isBreakable;
    }
}
