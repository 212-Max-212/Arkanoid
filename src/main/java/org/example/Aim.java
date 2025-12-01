package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

public class Aim extends Turtle {


    private int aim_Width = 32;
    private int aim_Height = 16;


    public Aim(boolean breakable) {

        if (!breakable) {
            this.setShape(new ImageShape(getClass().getResource("/unbreakable_aim.png")));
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


    public int getAim_Width() {
        return aim_Width;
    }


    public int getAim_Height() {
        return aim_Height;
    }
}
