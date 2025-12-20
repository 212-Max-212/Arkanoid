package org.example;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_1 extends GamePane {


    //drawing lines
    @Override
    public void addingAims() {
        int aims = (PANE_WIDTH - 2 * WALL_BLOCK_SIZE - AIM_WIDTH) / AIM_WIDTH;


        //drawing not even rows
        for (int aim = 0; aim < aims; aim++) {                                                                          //for aims on not even rows
            for (int row = 0; row < 4; row++) {                                                                         //for not even rows
                createAim(AIM_WIDTH * (2 + aim) - WALL_BLOCK_SIZE,
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * row * 2,
                        row, true);
            }
        }


        //drawing even rows
        for (int aim = 0; aim < aims - 1; aim++) {                                                                      //for aims on even rows
            for (int row = 0; row < 4; row++) {                                                                         //for even rows
                createAim(AIM_WIDTH * (2 + aim),
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * (row * 2 + 1),
                        row, true);
            }
        }
    }
}
