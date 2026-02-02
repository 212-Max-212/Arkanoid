package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_3 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_3.class.getResource("/images/levels/level_3.png"));//background for Level_3
    private static final String MUSIC = "level_3";                                                                      //name of level music
    private static final double BASE_Y = PANE_HEIGHT / 8.0;                                                             //center of y coordinate for adding aims


    //drawing row
    private void drawRow(double y, String pattern) {
        if (pattern == null) return;


        for (int i = 0; i < pattern.length(); i++) {
            double x = (i + 2) * AIM_WIDTH - WALL_SIZE;                                                                 //x coordinate to draw aim
            char type = pattern.charAt(i);                                                                              //types of aims


            switch (type) {
                case '0':                                                                                               //0-yellow
                    this.createAim(x, BASE_Y + y, 0, true);
                    break;
                case '1':                                                                                               //1-red
                    this.createAim(x, BASE_Y + y, 1, true);
                    break;
                case 'X':                                                                                               //X-unbreakable
                    this.createAim(x, BASE_Y + y, -1, false);
                    break;
                case '.':                                                                                               //skipping, for correcting row position
                    break;
            }
        }
    }


    //drawing smile
    @Override
    protected void addAims() {
        String[] patterns = {
                "..0000",
                ".000000",
                "00X00X00",
                "00X00X00",
                "00000000",
                "00000000",
                "00000000",
                "0X1111X0",
                "00X11X00",
                ".00XX00",
                "..0000",
        };


        for (int i = 0; i < patterns.length; i++) {                                                                     //drawing rows by patterns
            this.drawRow(i * AIM_HEIGHT, patterns[i]);
        }
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }


    //setting music
    @Override
    protected String setMusic() {
        return MUSIC;
    }
}
