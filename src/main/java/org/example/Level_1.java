package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_1 extends GamePane {


    private static final ImageShape BACKGROUND = new ImageShape(Level_1.class.getResource("/images/levels/level_1.png"));//background for Level_1
    private static final String MUSIC = "level_1";                                                                      //name of level music


    //drawing lines
    @Override
    protected void addAims() {
        int countOfAimsInRow = (PANE_WIDTH - 2 * WALL_SIZE - AIM_WIDTH) / AIM_WIDTH;                                    //count of aims in row
        double availableHeight = PANE_HEIGHT / 2.0 - WALL_SIZE - AIM_HEIGHT;                                            //available height to rows
        int totalRows = (int) (availableHeight / AIM_HEIGHT);                                                           //count of all rows for height


        for (int row = 0; row < totalRows / 2; row++) {                                                                 //cycle for drawing rows
            for (int currentAim = 0; currentAim < countOfAimsInRow; currentAim++) {                                     //cycle for drawing aims
                createAim(                                                                                              //drawing aims on not even rows
                        AIM_WIDTH * (1.5 + currentAim),                                                                 //x coordinate
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * row * 2,                                                       //y coordinate
                        row,                                                                                            //color
                        true                                                                                            //breakable
                );


                if (currentAim + 1 != countOfAimsInRow)                                                                 //don`t draw last aim to correct form
                    createAim(                                                                                          //drawing aims on even rows
                            AIM_WIDTH * (2 + currentAim),                                                               //x coordinate
                            PANE_HEIGHT / 2.0 - AIM_HEIGHT * (row * 2 + 1),                                             //y coordinate
                            row,                                                                                        //color
                            true                                                                                        //breakable
                    );
            }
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
