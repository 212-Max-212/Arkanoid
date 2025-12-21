package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class MenuPane extends DefaultPane {


    private static final ImageShape LOGO = new ImageShape(MenuPane.class.getResource("/game_logo.png"));          //image of logo
    private static final ImageShape PLAY_BUTTON = new ImageShape(MenuPane.class.getResource("/play_button.png")); //image of play button
    private static final ImageShape QUIT_BUTTON = new ImageShape(MenuPane.class.getResource("/quit_button.png")); //image of quit button
    private static final ImageShape HINT = new ImageShape(MenuPane.class.getResource("/mouse_hint.png"));         //image of hint
    private static final int BUTTON_WIDTH = 80;                                                                         //button width
    private static final int BUTTON_HEIGHT = 40;                                                                        //button height
    private static final int BUTTON_PLAY_Y = 380;                                                                       //y coordinate for height position of button play
    private static final int BUTTON_QUIT_Y = BUTTON_PLAY_Y + 4 * BUTTON_HEIGHT;                                         //y coordinate for height position of button quit
    private boolean isPlayPressed = false;                                                                              //boolean for check if we pressed on play


    //MenuPane constructor
    public MenuPane() {
        super();
        this.drawLogo();                                                                                                //drawing logo
        this.drawButtons();                                                                                             //drawing play and quit buttons
        this.drawHint();                                                                                                //drawing control hint
    }


    //drawing logo
    public void drawLogo() {
        int logoY = 164;                                                                                                //y coordinate for height position of logo


        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(LOGO);                                                                                         //setting image of logo
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.setPosition(PANE_WIDTH / 2.0, logoY);                                                                //setting position for logo
        painter.stamp();                                                                                                //drawing logo
        this.remove(painter);                                                                                           //removing turtle
    }


    //mechanic for drawing buttons
    public void drawButtons() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MenuPane


        //drawing play button
        painter.setShape(PLAY_BUTTON);                                                                                  //image for button
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_PLAY_Y);                                                        //setting position for logo
        painter.stamp();                                                                                                //drawing button


        //drawing quit button
        painter.setShape(QUIT_BUTTON);
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_QUIT_Y);
        painter.stamp();


        this.remove(painter);                                                                                           //removing turtle
    }


    //drawing control hint
    public void drawHint() {
        int hintHeight = 16;
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(HINT);                                                                                         //setting hint image
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.setPosition(PANE_WIDTH / 2.0, PANE_HEIGHT - hintHeight);                                          //setting position for hint
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);                                                                                           //removing turtle
    }


    //getter for play pressed
    public boolean isPlayPressed() {
        return isPlayPressed;
    }


    //setter for play pressed
    public void setPlayPressed(boolean playPressed) {
        isPlayPressed = playPressed;
    }


    //check pressed button
    public void checkPressedButton(int x, int y) {
        if (x >= PANE_WIDTH / 2.0 - BUTTON_WIDTH && x <= PANE_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_QUIT_Y - BUTTON_HEIGHT && y <= BUTTON_QUIT_Y + BUTTON_HEIGHT) {                             //checking if we pressed on quit button
            System.exit(0);                                                                                       ////quiting
        } else if (x >= PANE_WIDTH / 2.0 - BUTTON_WIDTH && x <= PANE_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_PLAY_Y - BUTTON_HEIGHT && y <= BUTTON_PLAY_Y + BUTTON_HEIGHT) {                             //checking if we pressed on play button
            this.setPlayPressed(true);                                                                                  ////playing
        }
    }


    //pressing buttons play or quit
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {
            this.checkPressedButton(x, y);                                                                              //check which button we pressed
        }
    }


    //pressing buttons play or quit (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.checkPressedButton(x, y);                                                                                  //check which button we pressed
    }
}
