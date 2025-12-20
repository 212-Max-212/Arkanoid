package org.example;

import static org.example.Aim.AIM_HEIGHT;
import static org.example.Aim.AIM_WIDTH;

public class Level_2 extends GamePane {


    //drawing heart
    @Override
    public void addingAims() {


        //center of x and y coordinates for adding aims
        double centerX = PANE_WIDTH / 2.0;
        double centerY = PANE_HEIGHT / 1.5;


        //rows for adding aims to draw heart
        int[] rows = {1, 2, 3, 4, 5, 6, 7, 8, 8, 8};


        //height for upper things of heart
        int height = rows.length;


        //drawing rows before upper things of heart
        for (int row = 0; row < rows.length; row++) {


            int countOfAimInRow = rows[row];                                                                            //count of aim in a single row
            double startX = centerX - (countOfAimInRow - 1) * AIM_WIDTH / 2.0;                                          //starting coordinate to draw a row


            for (int i = 0; i < countOfAimInRow; i++) {                                                                 //drawing row
                this.createAim(startX + i * AIM_WIDTH, centerY - row * AIM_HEIGHT, 1, true);       //creating breakable aims on x and y coordinates with color red
            }
        }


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
}
