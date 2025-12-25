package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_4 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_4.class.getResource("/level_4.png"));       //background for Level_4
    private static final String LEVEL_4_MUSIC = "/sounds/level_4.wav";                                                  //music path for Level_4


    //drawing row
    public void drawRow(int rowIndex, int blocksCount, int yrgb, boolean hasUnbreakableEdges) {
        double baseY = PANE_HEIGHT / 2.0 - rowIndex * AIM_HEIGHT;                                                       //base of y coordinate for adding aims
        double startX = PANE_WIDTH / 2.0 - (blocksCount - 1) * AIM_WIDTH / 2.0;                                         //start of x coordinate for adding aims


        for (int i = 0; i < blocksCount; i++) {                                                                         //making aims
            if (hasUnbreakableEdges && (i == 0 || i == blocksCount - 1)) {                                              //making unbreakable aims on edge
                this.createAim(startX + i * AIM_WIDTH, baseY, -1, false);
            } else {                                                                                                    //making other aims
                this.createAim(startX + i * AIM_WIDTH, baseY, yrgb, true);
            }
        }
    }


    //drawing pyramid
    @Override
    public void addAims() {
        int[] colors = {0, 2, 0, 3, 0, 1, 0, -1};                                                                       //colors of aims in row
        boolean[] hasUnbreakableEdges = {false, false, true, true, true, false, false, true};                           //rows 3,4,5,8 has unbreakable edges


        for (int i = 0; i < colors.length; i++) {                                                                       //drawing rows from bigger to smaller
            drawRow(i, colors.length - i, colors[i], hasUnbreakableEdges[i]);
        }
    }


    //setter of music
    @Override
    protected String setMusic() {
        return LEVEL_4_MUSIC;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
