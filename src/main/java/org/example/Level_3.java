package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_3 extends GamePane {


    //background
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
        double baseY = PANE_HEIGHT / 1.75;                                                                              //base of y coordinate for adding aims
        int rowHeight = 0;                                                                                              //height of rows


        //drawing rows
        drawRow(4, baseY - rowHeight * AIM_HEIGHT, "0000");
        rowHeight++;

        drawRow(3, baseY - rowHeight * AIM_HEIGHT, "00XX00");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "00X11X00");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "0X1111X0");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "00000000");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "00000000");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "00X00X00");
        rowHeight++;

        drawRow(2, baseY - rowHeight * AIM_HEIGHT, "00X00X00");
        rowHeight++;

        drawRow(3, baseY - rowHeight * AIM_HEIGHT, "000000");
        rowHeight++;

        drawRow(4, baseY - rowHeight * AIM_HEIGHT, "0000");
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
