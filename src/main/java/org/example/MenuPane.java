package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class MenuPane extends DefaultPane {


    private static final ImageShape LOGO = new ImageShape(MenuPane.class.getResource("/game_logo.png"));          //image of logo
    private static final ImageShape PLAY_BUTTON = new ImageShape(MenuPane.class.getResource("/play_button.png")); //image of play button
    private static final ImageShape QUIT_BUTTON = new ImageShape(MenuPane.class.getResource("/quit_button.png")); //image of quit button
    private static final ImageShape HINT = new ImageShape(MenuPane.class.getResource("/mouse_hint.png"));         //image of hint


    private static final String MENU_MUSIC = "/sounds/menu.wav";                                                        //music path for menu


    private static final int LOGO_HEIGHT = LOGO.getHeight();                                                            //logo height
    private static final int BUTTON_WIDTH = PLAY_BUTTON.getWidth();                                                     //button width (play and quit buttons have same width)
    private static final int BUTTON_HEIGHT = PLAY_BUTTON.getHeight();                                                   //button height (play and quit buttons have same height)
    private static final int BUTTON_PLAY_Y = LOGO_HEIGHT / 2 + 300;                                                     //y coordinate for button play
    private static final int BUTTON_QUIT_Y = BUTTON_PLAY_Y + 2 * BUTTON_HEIGHT;                                         //y coordinate for button quit
    private static final int HINT_HEIGHT = HINT.getHeight();                                                            //hint height


    private boolean isPlayPressed = false;                                                                              //boolean for check if we pressed on play


    //MenuPane constructor
    public MenuPane() {
        super();
        this.drawLogo();
        this.drawButtons();
        this.drawHint();
    }


    //drawing logo
    public void drawLogo() {
        Turtle painter = new Turtle();
        painter.setShape(LOGO);
        this.add(painter);
        painter.setPosition(PANE_WIDTH / 2.0, LOGO_HEIGHT / 2.0 + 100);
        painter.stamp();
        this.remove(painter);
    }


    //mechanic for drawing buttons
    public void drawButtons() {
        Turtle painter = new Turtle();
        this.add(painter);


        //drawing play button
        painter.setShape(PLAY_BUTTON);
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_PLAY_Y);
        painter.stamp();


        //drawing quit button
        painter.setShape(QUIT_BUTTON);
        painter.setPosition(PANE_WIDTH / 2.0, BUTTON_QUIT_Y);
        painter.stamp();


        this.remove(painter);
    }


    //drawing control hint
    public void drawHint() {
        Turtle painter = new Turtle();
        painter.setShape(HINT);
        this.add(painter);
        painter.setPosition(PANE_WIDTH / 2.0, PANE_HEIGHT - HINT_HEIGHT / 2.0);
        painter.stamp();
        this.remove(painter);
    }


    //getter for play pressed
    public boolean isPlayPressed() {
        return isPlayPressed;
    }


    //check if inside button
    private boolean isInsideButton(int x, int y, int centerY) {
        return x >= (PANE_WIDTH - BUTTON_WIDTH) / 2.0 &&
                x <= (PANE_WIDTH + BUTTON_WIDTH) / 2.0 &&
                y >= centerY - BUTTON_HEIGHT / 2.0 &&
                y <= centerY + BUTTON_HEIGHT / 2.0;
    }


    //check pressed button
    public void checkPressedButton(int x, int y) {
        if (isInsideButton(x, y, BUTTON_QUIT_Y)) {                                                                      //checking if we pressed on quit button
            System.exit(0);                                                                                       //quit
        } else if (isInsideButton(x, y, BUTTON_PLAY_Y)) {                                                               //checking if we pressed on play button
            this.isPlayPressed = true;                                                                                  //play
            this.stopMusic();                                                                                           //stop menu music
        }
    }


    //pressing buttons play or quit
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {
            this.checkPressedButton(x, y);
        }
    }


    //pressing buttons play or quit (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.checkPressedButton(x, y);
    }


    //setting menu music
    @Override
    protected String setMusic() {
        return MENU_MUSIC;
    }
}
