package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_2 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_2.class.getResource("/images/levels/level_2.png"));//background for Level_2
    private static final String MUSIC = "level_2";                                                                      //name of level music


    //drawing heart
    @Override
    protected void addAims() {
        double centerX = PANE_WIDTH / 2.0;                                                                              //center of x coordinate for adding aims
        double centerY = PANE_HEIGHT / 1.5;                                                                             //center of y coordinate for adding aims


        int[] rowsPatterns = {1, 2, 3, 4, 5, 6, 7, 8, 8, 8};                                                            //rows patterns for adding aims to draw heart


        for (int row = 0; row < rowsPatterns.length; row++) {                                                           //drawing rows before upper things of heart
            int countOfAimInRow = rowsPatterns[row];                                                                    //count of aim in a single row
            double startX = centerX - (countOfAimInRow - 1) * AIM_WIDTH / 2.0;                                          //starting coordinate to draw a row


            for (int i = 0; i < countOfAimInRow; i++) {                                                                 //drawing row
                this.createAim(startX + i * AIM_WIDTH, centerY - row * AIM_HEIGHT, 1, true);      //creating red aims for heart
            }
        }


        int height = rowsPatterns.length;                                                                               //height for upper things of heart


        //creating upper things of heart (both cycles)
        for (int i = 3; i > 0; i--) {
            this.createAim(centerX - i * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
            this.createAim(centerX + i * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
        }
        height++;


        for (int i = 0; i < 2; i++) {
            this.createAim(centerX - (1.5 + i) * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
            this.createAim(centerX + (1.5 + i) * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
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
