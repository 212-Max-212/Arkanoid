package org.example;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_1 extends GamePane {


    //adding and drawing aims
    @Override
    public void addingAims() {


        //drawing not even rows
        for (int aim = 0; aim < 8; aim++) {                                                                             //for aims on not even rows
            for (int row = 0; row < 4; row++) {                                                                         //for not even rows
                createAim(AIM_WIDTH * (2 + aim) - WALL_BLOCK_SIZE,
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * row * 2,
                        row, true);
            }
        }


        //drawing even rows
        for (int aim = 0; aim < 7; aim++) {                                                                             //for aims on even rows
            for (int row = 0; row < 4; row++) {                                                                         //for even rows
                createAim(AIM_WIDTH * (2 + aim),
                        PANE_HEIGHT / 2.0 - AIM_HEIGHT * (row * 2 + 1),
                        row, true);
            }
        }
    }
}
