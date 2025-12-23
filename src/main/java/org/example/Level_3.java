package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_3 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_3.class.getResource("/level_3.png"));       //background for Level_3


    //drawing row
    public void drawRow(int startPosition, double y, String pattern) {
        if (pattern == null) return;


        for (int i = 0; i < pattern.length(); i++) {
            double x = AIM_WIDTH * (startPosition + i) - WALL_SIZE;                                                     //x coordinate to draw aim
            char type = pattern.charAt(i);                                                                              //types of aims


            switch (type) {
                case '0':                                                                                               //0-yellow
                    createAim(x, y, 0, true);
                    break;
                case '1':                                                                                               //1-red
                    createAim(x, y, 1, true);
                    break;
                case 'X':                                                                                               //X-unbreakable
                    createAim(x, y, -1, false);
                    break;
            }
        }
    }


    //drawing smile
    @Override
    public void addAims() {
        double centerY = PANE_HEIGHT / 1.75;                                                                            //center of y coordinate for adding aims
        int rowHeight = 0;                                                                                              //height of rows


        //drawing rows
        drawRow(4, centerY - rowHeight++ * AIM_HEIGHT, "0000");
        drawRow(3, centerY - rowHeight++ * AIM_HEIGHT, "00XX00");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "00X11X00");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "0X1111X0");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "00000000");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "00000000");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "00X00X00");
        drawRow(2, centerY - rowHeight++ * AIM_HEIGHT, "00X00X00");
        drawRow(3, centerY - rowHeight++ * AIM_HEIGHT, "000000");
        drawRow(4, centerY - rowHeight * AIM_HEIGHT, "0000");
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
