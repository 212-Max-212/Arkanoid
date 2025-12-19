package org.example;

import org.jetbrains.annotations.NotNull;
import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class MenuPane extends DefaultPane {


    //coordinates for height position of buttons and logo
    private final static int BUTTON_PLAY_Y = 380;
    private final static int BUTTON_QUIT_Y = 516;
    private final static int BUTTON_WIDTH = 80;
    private final static int BUTTON_HEIGHT = 40;


    //boolean for check if we pressed on play
    public boolean play = false;


    //MenuPane constructor
    public MenuPane() {
        super();                                                                                                        //setting title
        this.drawLogo();                                                                                                //drawing logo of game
        this.drawButtons();                                                                                             //drawing play and quit buttons
    }


    //mechanic for drawing logo
    public void drawLogo() {
        int logoY = 164;                                                                                               //logo y coordinate


        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(new ImageShape(getClass().getResource("/game_logo.png")));                               //setting image of logo
        painter.setPosition(PANE_WIDTH / 2.0, logoY);                                                                //setting position for logo
        painter.stamp();                                                                                                //drawing logo


        this.remove(painter);                                                                                           ////removing turtle
    }


    //mechanic for drawing buttons
    public void drawButtons() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.penUp();                                                                                                //upping pen for not drawing lines


        //drawing play button
        painter.setShape(new ImageShape(getClass().getResource("/play_button.png")));                             //image for button
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_PLAY_Y);                                                        //center of button
        painter.stamp();                                                                                                //drawing button


        //drawing quit button
        painter.setShape(new ImageShape(getClass().getResource("/quit_button.png")));
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_QUIT_Y);
        painter.stamp();


        this.remove(painter);                                                                                           ////removing turtle
    }


    //pressing buttons play or quit
    @Override
    protected void onMouseClicked(int x, int y, @NotNull MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {
            this.checkPressedButton(x, y);                                                                              //check which button we pressed
        }
    }


    //check pressed button
    public void checkPressedButton(int x, int y) {


        //checking if we pressed on quit button
        if (x >= PANE_WIDTH / 2.0 - BUTTON_WIDTH && x <= PANE_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_QUIT_Y - BUTTON_HEIGHT && y <= BUTTON_QUIT_Y + BUTTON_HEIGHT) {
            System.exit(0);                                                                                       ////quiting
        }


        //checking if we pressed on play button
        else if (x >= PANE_WIDTH / 2.0 - BUTTON_WIDTH && x <= PANE_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_PLAY_Y - BUTTON_HEIGHT && y <= BUTTON_PLAY_Y + BUTTON_HEIGHT) {
            this.play = true;                                                                                           ////playing
        }
    }
}
