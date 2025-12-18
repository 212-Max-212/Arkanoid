package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class MenuPane extends DefaultPane {


    //coordinates for height position of buttons and logo
    private final static int BUTTON_PLAY_Y = 380;
    private final static int BUTTON_QUIT_Y = 516;
    private final static int BUTTON_WIDTH = 80;
    private final static int BUTTON_HEIGHT = 40;


    //game logo, play and quit buttons images
    private final static ImageShape GAME_LOGO_IMAGE = new ImageShape(MenuPane.class.getResource("/game_logo.png"));
    private final static ImageShape PLAY_BUTTON_IMAGE = new ImageShape(MenuPane.class.getResource("/play_button.png"));
    private final static ImageShape QUIT_LOGO_IMAGE = new ImageShape(MenuPane.class.getResource("/quit_button.png"));


    //boolean for check if we pressed on play
    private boolean play = false;


    //MenuPane constructor
    public MenuPane() {
        super();                                                                                                        //setting title
        this.draw_Logo();                                                                                               //drawing logo of game
        this.draw_Buttons();                                                                                            //drawing play and quit buttons
    }


    //mechanic for drawing logo
    public void draw_Logo() {
        int logo_Y = 164;                                                                                               //logo y coordinate


        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(GAME_LOGO_IMAGE);                                                                              //setting image of logo
        painter.setPosition(WINDOW_WIDTH / 2.0, logo_Y);                                                             //setting position for logo
        painter.stamp();                                                                                                //drawing logo


        this.remove(painter);                                                                                           ////removing turtle
    }


    //mechanic for drawing buttons
    public void draw_Buttons() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MenuPane
        painter.penUp();                                                                                                //upping pen for not drawing lines


        //drawing play button
        painter.setShape(PLAY_BUTTON_IMAGE);                                                                            //image for button
        painter.setPosition(WINDOW_WIDTH / 2.0, BUTTON_PLAY_Y);                                                      //center of button
        painter.stamp();                                                                                                //drawing button


        //drawing quit button
        painter.setShape(QUIT_LOGO_IMAGE);
        painter.setPosition(WINDOW_WIDTH / 2.0, BUTTON_QUIT_Y);
        painter.stamp();


        this.remove(painter);                                                                                           ////removing turtle
    }


    //pressing buttons play or quit
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {

        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {

            this.checkPressedButton(x, y);
        }
    }


    //check pressed button
    public void checkPressedButton(int x, int y) {


        //checking if we pressed on quit button
        if (x >= WINDOW_WIDTH / 2.0 - BUTTON_WIDTH && x <= WINDOW_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_QUIT_Y - BUTTON_HEIGHT && y <= BUTTON_QUIT_Y + BUTTON_HEIGHT) {
            System.exit(0);                                                                                       ////quiting
        }


        //checking if we pressed on play button
        else if (x >= WINDOW_WIDTH / 2.0 - BUTTON_WIDTH && x <= WINDOW_WIDTH / 2.0 + BUTTON_WIDTH &&
                y >= BUTTON_PLAY_Y - BUTTON_HEIGHT && y <= BUTTON_PLAY_Y + BUTTON_HEIGHT) {
            setPlay(true);                                                                                              ////playing
        }
    }


    //getter of pressing on button play
    public boolean isPlay() {
        return play;
    }


    //setter of pressing on button play
    public void setPlay(boolean play) {
        this.play = play;
    }
}
