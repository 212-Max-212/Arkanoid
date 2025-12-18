package org.example;

public class Level_1 extends GamePane {


    //constructor for Level_1
    public Level_1() {
        super();
        addingAims();                                                                                                   //adding aims
    }


    //adding and drawing aims
    public void addingAims() {


        //drawing not even rows
        for (int i = 0; i < 8; i++) {                                                                                   //for aims on not even
            for (int row = 0; row < 4; row++) {                                                                         //for not even rows
                createAim(Aim.getAim_Width() * (2 + i) - WALL_BLOCK_SIZE,
                        WINDOW_HEIGHT / 2.0 - Aim.getAim_Height() * row * 2,
                        row);
            }
        }


        //drawing even rows
        for (int i = 0; i < 7; i++) {                                                                                   //for aims on even
            for (int row = 0; row < 4; row++) {                                                                         //for even rows
                createAim(Aim.getAim_Width() * (2 + i),
                        WINDOW_HEIGHT / 2.0 - Aim.getAim_Height() * (row * 2 + 1),
                        row);
            }
        }
    }


    //creating aim on position x y
    public void createAim(double x, double y, int n) {
        Aim aim = new Aim(true, n);                                                                             //creating aim
        this.add(aim);                                                                                                  //adding aim
        aim.setPosition(x, y);                                                                                          //setting position
        this.aims.add(aim);                                                                                             //adding aim to pane
    }
}
