package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

import static org.example.Sound.turnedOn;

public class MenuPane extends DefaultPane {


    private static final ImageShape SOUND_OFF = new ImageShape(MenuPane.class.getResource("/sound_off.png"));     //image of sound off button
    private static final String MUSIC = "menu";                                                                         //name of menu music
    private final Turtle PAINTER;                                                                                       //making turtle
    private static final int PLAY_QUIT_BUTTON_WIDTH = 160;                                                              //play and quit button width
    private static final int PLAY_QUIT_BUTTON_HEIGHT = 80;                                                              //play and quit button height
    private static final int SOUND_BUTTON_WIDTH_HEIGHT = 32;                                                            //sound on and off button width and height
    private static final int SOUND_BUTTON_X = 608;                                                                      //x coordinate for sound on and off
    private static final int SOUND_BUTTON_Y = 640;                                                                      //y coordinate for sound on and off
    private static final double PLAY_QUIT_BUTTON_X = PANE_WIDTH / 2.0;                                                  //x coordinate for play and quit buttons
    private static final int BUTTON_PLAY_Y = 364;                                                                       //y coordinate for button play
    private static final int BUTTON_QUIT_Y = 524;                                                                       //y coordinate for button quit
    private boolean isPlayPressed = false;                                                                              //boolean for check if we pressed on play


    //MenuPane constructor
    public MenuPane() {
        super();
        PAINTER = new Turtle();
        PAINTER.setShape(SOUND_OFF);                                                                                    //setting shape of sound off for turtle
    }


    //check if inside button
    private boolean isInsideButton(int x, int y, double centerX, double centerY, int width, int height) {
        return x >= centerX - width / 2.0 &&
                x <= centerX + width / 2.0 &&
                y >= centerY - height / 2.0 &&
                y <= centerY + height / 2.0;
    }


    //check pressed button
    public void checkPressedButton(int x, int y) {
        if (isInsideButton(x, y,
                PLAY_QUIT_BUTTON_X, BUTTON_QUIT_Y,
                PLAY_QUIT_BUTTON_WIDTH, PLAY_QUIT_BUTTON_HEIGHT)) {                                                     //checking if we pressed on quit button
            System.exit(0);                                                                                       //quit
        } else if (isInsideButton(x, y,
                PLAY_QUIT_BUTTON_X, BUTTON_PLAY_Y,
                PLAY_QUIT_BUTTON_WIDTH, PLAY_QUIT_BUTTON_HEIGHT)) {                                                     //checking if we pressed on play button
            this.isPlayPressed = true;                                                                                  //play
            Sound.clearMem(MUSIC);                                                                                      //removing menu music from memory
        } else if (isInsideButton(x, y,
                SOUND_BUTTON_X, SOUND_BUTTON_Y,
                SOUND_BUTTON_WIDTH_HEIGHT, SOUND_BUTTON_WIDTH_HEIGHT)) {                                                //checking if we pressed on sound button
            turnedOn = !turnedOn;                                                                                       //turning on or off button


            if (turnedOn) {
                this.remove(PAINTER);                                                                                   //removing sound off image
                Sound.loop(MUSIC);                                                                                      //starting new loop
            } else {
                this.add(PAINTER);                                                                                      //adding sound off image
                PAINTER.setPosition(SOUND_BUTTON_X, SOUND_BUTTON_Y);                                                    //setting position for turtle on sound image
                Sound.stop(MUSIC);                                                                                      //stopping loop
            }
        }
    }


    //getter for play pressed
    public boolean isPlayPressed() {
        return this.isPlayPressed;
    }


    //setting music
    @Override
    protected String setMusic() {
        return MUSIC;
    }


    //pressing buttons
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {
            this.checkPressedButton(x, y);
        }
    }


    //pressing buttons
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.checkPressedButton(x, y);
    }
}
