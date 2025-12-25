package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_1 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_1.class.getResource("/level_1.png"));       //background for Level_1
    private static final String LEVEL_1_MUSIC = "/sounds/level_1.wav";                                                  //music path for Level_1


    //drawing lines
    @Override
    public void addAims() {
        int aims = (PANE_WIDTH - 2 * WALL_SIZE - AIM_WIDTH) / AIM_WIDTH;                                                //count of aims in row
        double availableHeight = PANE_HEIGHT / 2.0 - WALL_SIZE - AIM_HEIGHT;                                            //available height to rows
        int totalRows = (int) (availableHeight / AIM_HEIGHT);                                                           //count of all rows for height
        int rows = totalRows / 2;                                                                                       //count of rows


        for (int aim = 0; aim < aims; aim++) {                                                                          //drawing lines
            for (int row = 0; row < rows; row++) {                                                                      //drawing not even rows
                createAim(AIM_WIDTH * (1.5 + aim),                                                                   //drawing aims on not even rows
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * row * 2,
                        row, true);


                if (aim + 1 != aims) {                                                                                  //don`t draw last aim to correct form
                    createAim(AIM_WIDTH * (2 + aim),                                                                 //drawing aims on even rows
                            PANE_HEIGHT / 2.0 - AIM_HEIGHT * (row * 2 + 1),
                            row, true);
                }
            }
        }
    }


    //setter of music
    @Override
    protected String setMusic() {
        return LEVEL_1_MUSIC;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
