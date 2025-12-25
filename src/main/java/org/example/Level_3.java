package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_3 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_3.class.getResource("/level_3.png"));       //background for Level_3
    private static final String LEVEL_3_MUSIC = "/sounds/level_3.wav";                                                  //music path for Level_3


    private static final double BASE_Y = PANE_HEIGHT / 8.0;                                                             //center of y coordinate for adding aims


    //drawing row
    public void drawRow(double y, String pattern) {
        if (pattern == null) return;


        for (int i = 0; i < pattern.length(); i++) {
            double x = (i + 2) * AIM_WIDTH - WALL_SIZE;                                                                 //x coordinate to draw aim
            char type = pattern.charAt(i);                                                                              //types of aims


            switch (type) {
                case '0':                                                                                               //0-yellow
                    createAim(x, BASE_Y + y, 0, true);
                    break;
                case '1':                                                                                               //1-red
                    createAim(x, BASE_Y + y, 1, true);
                    break;
                case 'X':                                                                                               //X-unbreakable
                    createAim(x, BASE_Y + y, -1, false);
                    break;
                case '.':                                                                                               //skipping, for correcting row position
                    break;
            }
        }
    }


    //drawing smile
    @Override
    public void addAims() {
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
            drawRow(i * AIM_HEIGHT, patterns[i]);
        }
    }


    //setter of music
    @Override
    protected String setMusic() {
        return LEVEL_3_MUSIC;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
