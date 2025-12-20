package org.example;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_3 extends GamePane {


    //drawing smile
    @Override
    public void addingAims() {
        double baseY = PANE_HEIGHT / 1.75;                                                                              //y coordinate to draw aims
        int row = 0;


        //0 - yellow, 1-red, X - unbreakable
        //drawing smile from down to top
        drawRow(4, baseY - row * AIM_HEIGHT, "0000");
        row++;
        drawRow(3, baseY - row * AIM_HEIGHT, "00XX00");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "00X11X00");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "0X1111X0");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "00000000");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "00000000");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "00X00X00");
        row++;
        drawRow(2, baseY - row * AIM_HEIGHT, "00X00X00");
        row++;
        drawRow(3, baseY - row * AIM_HEIGHT, "000000");
        row++;
        drawRow(4, baseY - row * AIM_HEIGHT, "0000");
    }


    //drawing row
    public void drawRow(int starPosition, double y, String pattern) {
        if (pattern == null) return;

        for (int i = 0; i < pattern.length(); i++) {

            double x = AIM_WIDTH * (starPosition + i) - WALL_BLOCK_SIZE;                                                //x coordinate to draw aim

            char type = pattern.charAt(i);

            switch (type) {
                case '0':
                    createAim(x, y, 0, true);
                    break;
                case 'X':
                    createAim(x, y, -1, false);
                    break;
                case '1':
                    createAim(x, y, 1, true);
                    break;
            }
        }
    }
}
