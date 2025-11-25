package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Turtle;
import sk.upjs.jpaz2.WinPane;

import java.awt.*;
import java.awt.event.MouseEvent;

public class MainWindow extends WinPane {


    //window width and height
    private final static int window_Width = 640;
    private final static int window_Height = 672;


    //coordinates for height position of buttons and logo
    private final static int button_PlayY = 380;
    private final static int button_QuitY = 516;
    private final static int logo_Y = 164;


    public MainWindow() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();                                             //getting size of screen


        //coordinates of GameWindow for centering it
        double x = (screenSize.getWidth() - window_Width) / 2.0;
        double y = (screenSize.getHeight() - window_Height) / 2.0;

        //changing size of window and setting unresizable
        this.resize(window_Width, window_Height);
        this.setResizable(false);


        //centring GameWindow
        this.setPosition(x, y);


        this.setTitle("Arkanoid - Menu");                                                                               //setting title
        this.setBackgroundColor(new Color(183, 169, 74));                                                      //setting background color
        this.draw_Logo();                                                                                               //drawing logo of game
        this.draw_Buttons();                                                                                            //drawing play and quit buttons
        this.draw_Autor();                                                                                              //drawing autor`s name
    }


    //mechanic for drawing logo
    public void draw_Logo() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MainWindow
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(new ImageShape(getClass().getResource("/game_logo.png")));                               //setting image of logo
        painter.setPosition(window_Width / 2.0, logo_Y);                                                             //setting position for logo
        painter.stamp();                                                                                                //drawing logo

        this.remove(painter);                                                                                           ////removing turtle
    }


    //mechanic for drawing autor`s name
    public void draw_Autor() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        this.add(painter);                                                                                              //adding turtle to MainWindow
        painter.penUp();                                                                                                //upping pen for not drawing lines


        painter.setShape(new ImageShape(getClass().getResource("/autor.png")));                                   //setting image of autor`s name
        painter.setPosition(window_Width / 2.0, window_Height - 32);                                              //setting position for drawing autor`s name
        painter.stamp();                                                                                                //drawing autor`s name


        painter.setShape(new ImageShape(getClass().getResource("/little_dou.png")));                              //setting image for drawing dou
        painter.setPosition(window_Width / 2.0 + 134, window_Height - 32);                                        //setting position for drawing right dou
        painter.stamp();                                                                                                //drawing dou


        painter.setPosition(window_Width / 2.0 - 134, window_Height - 32);                                        //setting position for drawing left dou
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
        painter.setPosition(window_Width / 2.0, button_PlayY);                                                       //center of button
        painter.stamp();                                                                                                //drawing button

        //drawing quit button
        painter.setShape(new ImageShape(getClass().getResource("/quit_button.png")));
        painter.setPosition(window_Width / 2.0, button_QuitY);
        painter.stamp();

        this.remove(painter);                                                                                           ////removing turtle
    }


    //TODO playbutton mechanic
    protected void onMouseClicked(int x, int y, MouseEvent mouseEvent) {

        if (mouseEvent.getButton() == MouseEvent.BUTTON1) {

            //checking if we pressed on quit button
            if (x >= window_Width / 2 - 80 && x <= window_Width / 2 + 80 &&
                    y >= button_QuitY - 40 && y <= button_QuitY + 40) {
                System.exit(0);                                                                                   ////quiting
            }

            //checking if we pressed on play button
            else if (x >= window_Width / 2 - 80 && x <= window_Width / 2 + 80 &&
                    y >= button_PlayY - 40 && y <= button_PlayY + 40) {
                System.out.println("Do it");                                                                            ////TODO
            }
        }
    }
}
