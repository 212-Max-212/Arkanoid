package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.MouseEvent;

public class MainWindow extends DefaultPane {


    //coordinates for height position of buttons and logo
    private final static int BUTTON_PLAY_Y = 380;
    private final static int BUTTON_QUIT_Y = 516;
    private final static int BUTTON_WIDTH = 80;
    private final static int BUTTON_HEIGHT = 40;


    //MainWindow constructor
    public MainWindow(String title) {
        super(title);                                                                                                   //setting title
        this.draw_Logo();                                                                                               //drawing logo of game
        this.draw_Buttons();                                                                                            //drawing play and quit buttons
        this.draw_Autor();                                                                                              //drawing autor`s name
    }


    //mechanic for drawing logo
    public void draw_Logo() {
        int logo_Y = 164;                                                                                               //logo y coordinate


        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MainWindow
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(new ImageShape(getClass().getResource("/game_logo.png")));                               //setting image of logo
        painter.setPosition(WINDOW_WIDTH / 2.0, logo_Y);                                                             //setting position for logo
        painter.stamp();                                                                                                //drawing logo


        this.remove(painter);                                                                                           ////removing turtle
    }


    //mechanic for drawing autor`s name
    public void draw_Autor() {
        int logo_Width = 256;
        int dou_Width = 32;


        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MainWindow
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(new ImageShape(getClass().getResource("/autor.png")));                                   //setting image of autor`s name
        painter.setPosition(WINDOW_WIDTH / 2.0, WINDOW_HEIGHT - WALL_BLOCK_SIZE);                                 //setting position for drawing autor`s name
        painter.stamp();                                                                                                //drawing autor`s name


        painter.setShape(new ImageShape(getClass().getResource("/little_dou.png")));                              //setting image for drawing dou
        painter.setPosition(WINDOW_WIDTH / 2.0 + (logo_Width + dou_Width) / 2.0, WINDOW_HEIGHT - WALL_BLOCK_SIZE);//setting position for drawing right dou (134) is half size of autor + dou width/2
        painter.stamp();                                                                                                //drawing dou


        painter.setPosition(WINDOW_WIDTH / 2.0 - (logo_Width + dou_Width) / 2.0, WINDOW_HEIGHT - WALL_BLOCK_SIZE);//setting position for drawing left dou
        painter.stamp();                                                                                                //drawing dou


        this.remove(painter);                                                                                           ////removing turtle
    }


    //mechanic for drawing buttons
    public void draw_Buttons() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MainWindow
        painter.penUp();                                                                                                //upping pen for not drawing lines


        //drawing play button
        painter.setShape(new ImageShape(getClass().getResource("/play_button.png")));                             //image for button
        painter.setPosition(WINDOW_WIDTH / 2.0, BUTTON_PLAY_Y);                                                       //center of button
        painter.stamp();                                                                                                //drawing button


        //drawing quit button
        painter.setShape(new ImageShape(getClass().getResource("/quit_button.png")));
        painter.setPosition(WINDOW_WIDTH / 2.0, BUTTON_QUIT_Y);
        painter.stamp();


        this.remove(painter);                                                                                           ////removing turtle
    }


    //TODO playbutton mechanic
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {


        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {


            //checking if we pressed on quit button
            if (x >= WINDOW_WIDTH / 2.0 - BUTTON_WIDTH && x <= WINDOW_WIDTH / 2.0 + BUTTON_WIDTH &&
                    y >= BUTTON_QUIT_Y - BUTTON_HEIGHT && y <= BUTTON_QUIT_Y + BUTTON_HEIGHT) {
                System.exit(0);                                                                                   ////quiting
            }


            //checking if we pressed on play button
            else if (x >= WINDOW_WIDTH / 2.0 - BUTTON_WIDTH && x <= WINDOW_WIDTH / 2.0 + BUTTON_WIDTH &&
                    y >= BUTTON_PLAY_Y - BUTTON_HEIGHT && y <= BUTTON_PLAY_Y + BUTTON_HEIGHT) {
                System.out.println("Do it");                                                                            ////TODO
            }
        }
    }
}
