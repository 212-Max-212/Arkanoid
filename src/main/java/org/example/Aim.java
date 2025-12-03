package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    private int aim_Width = 32;                                                                                         //aim width
    private int aim_Height = 16;                                                                                        //aim height
    private int score = 100;                                                                                            //score for aim


    public Aim(boolean breakable) {

        if (!breakable) {
            this.setShape(new ImageShape(getClass().getResource("/unbreakable_aim.png")));
            this.score = 0;
        } else {
            switch ((int) (Math.random() * 4)) {
                case 0:
                    this.setShape(new ImageShape(getClass().getResource("/yellow_aim.png")));
                    break;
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


    //getter of score for aim
    public int getAim_Score() {
        return score;
    }
}
