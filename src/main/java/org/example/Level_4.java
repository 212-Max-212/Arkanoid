package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_4 extends GamePane {

    //TODO
    //background
    private static final ImageShape BACKGROUND = new ImageShape(Level_4.class.getResource("/level_3.png"));       //background for Level_3


    //drawing row
    public void drawRow(double centerX, double centerY, int rowIndex, int blocksCount, int yrgb, boolean hasUnbreakableEdges) {
        double baseY = centerY - rowIndex * AIM_HEIGHT;                                                                 //base of y coordinate for adding aims
        double startX = centerX - (blocksCount - 1) * AIM_WIDTH / 2.0;                                                  //start of x coordinate for adding aims


        for (int i = 0; i < blocksCount; i++) {                                                                         //making aims
            boolean isEdge = (i == 0 || i == blocksCount - 1);                                                          //check for edge aims


            if (hasUnbreakableEdges && isEdge) {                                                                        //making unbreakable aims on edge
                this.createAim(startX + i * AIM_WIDTH, baseY, -1, false);
            } else {                                                                                                    //making other aims
                this.createAim(startX + i * AIM_WIDTH, baseY, yrgb, true);
            }
        }
    }


    //drawing pyramid
    @Override
    public void addAims() {
        double centerX = PANE_WIDTH / 2.0;                                                                              //center of x coordinate for adding aims
        double centerY = PANE_HEIGHT / 2.0;                                                                             //center of y coordinate for adding aims


        //drawing pyramid from down to top
        drawRow(centerX, centerY, 0, 8, 0, false);
        drawRow(centerX, centerY, 1, 7, 2, false);
        drawRow(centerX, centerY, 2, 6, 0, true);
        drawRow(centerX, centerY, 3, 5, 3, true);
        drawRow(centerX, centerY, 4, 4, 0, true);
        drawRow(centerX, centerY, 5, 3, 1, false);
        drawRow(centerX, centerY, 6, 2, 0, false);
        this.createAim(centerX, centerY - 7 * AIM_HEIGHT, -1, false);
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
