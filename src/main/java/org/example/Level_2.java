package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_2 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_2.class.getResource("/level_2.png"));       //background for Level_2
    private static final String LEVEL_2_MUSIC = "/sounds/level_2.wav";                                                  //music path for Level_2


    //drawing heart
    @Override
    public void addAims() {
        double centerX = PANE_WIDTH / 2.0;                                                                              //center of x coordinate for adding aims
        double centerY = PANE_HEIGHT / 1.5;                                                                             //center of y coordinate for adding aims
        int[] rows = {1, 2, 3, 4, 5, 6, 7, 8, 8, 8};                                                                    //rows for adding aims to draw heart


        for (int row = 0; row < rows.length; row++) {                                                                   //drawing rows before upper things of heart
            int countOfAimInRow = rows[row];                                                                            //count of aim in a single row
            double startX = centerX - (countOfAimInRow - 1) * AIM_WIDTH / 2.0;                                          //starting coordinate to draw a row


            for (int i = 0; i < countOfAimInRow; i++) {                                                                 //drawing row
                this.createAim(startX + i * AIM_WIDTH, centerY - row * AIM_HEIGHT, 1, true);      //creating red aims for heart
            }
        }


        int height = rows.length;                                                                                       //height for upper things of heart


        //creating upper things of heart (both cycles)
        for (int i = 3; i > 0; i--) {
            this.createAim(centerX - i * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
            this.createAim(centerX + i * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
        }
        height = height + 1;


        for (int i = 0; i < 2; i++) {
            this.createAim(centerX - (1.5 + i) * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
            this.createAim(centerX + (1.5 + i) * AIM_WIDTH, centerY - height * AIM_HEIGHT, 1, true);
        }
    }


    //setter of music
    @Override
    protected String setMusic() {
        return LEVEL_2_MUSIC;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
