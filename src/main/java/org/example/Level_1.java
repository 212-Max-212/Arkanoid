package org.example;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_1 extends GamePane {


    //drawing lines
    @Override
    public void addingAims() {
        int aims = (PANE_WIDTH - 2 * WALL_BLOCK_SIZE - AIM_WIDTH) / AIM_WIDTH;                                          //count of aims in row


        for (int aim = 0; aim < aims; aim++) {                                                                          //drawing aims on not even rows
            for (int row = 0; row < 4; row++) {                                                                         //drawing not even rows
                createAim(AIM_WIDTH * (2 + aim) - WALL_BLOCK_SIZE,
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * row * 2,
                        row, true);
            }
        }


        for (int aim = 0; aim < aims - 1; aim++) {                                                                      //drawing aims on even rows
            for (int row = 0; row < 4; row++) {                                                                         //drawing even rows
                createAim(AIM_WIDTH * (2 + aim),
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * (row * 2 + 1),
                        row, true);
            }
        }
    }
}
