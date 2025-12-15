package org.example;


import javax.swing.*;

public class Level_1 extends GamePane {


    private boolean aimsCreated = false;


    //Level 1 constructor
    public Level_1() {
        super();
    }


    //drawing aims
    public void draw_Aims() {
        //drawing not even rows
        for (int i = 0; i < 8; i++) {                                                                                   //for aims on not even
            for (int row = 0; row < 5; row++) {                                                                         //for not even rows
                create_Aim(Aim.getAim_Width() * (2 + i) - WALL_BLOCK_SIZE,
                        WINDOW_HEIGHT / 2.0 - Aim.getAim_Height() * row * 2);
            }
        }


        //drawing even rows
        for (int i = 0; i < 7; i++) {                                                                                   //for aims on even
            for (int row = 0; row < 4; row++) {                                                                         //for even rows
                create_Aim(Aim.getAim_Width() * (2 + i),
                        WINDOW_HEIGHT / 2.0 - Aim.getAim_Height() * (row * 2 + 1));
            }
        }
    }


    //creating aim on position x y
    public void create_Aim(double x, double y) {
        Aim aim = new Aim(true);                                                                               //creating aim
        this.add(aim);                                                                                                  //adding aim
        aim.setPosition(x, y);                                                                                          //setting position
        this.aims.add(aim);                                                                                             //adding aim to pane
    }


    @Override
    protected void onTick() {
        super.onTick();

        if (!aimsCreated) {
            draw_Aims();
            aimsCreated = true;
        }
    }
}
