package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.Pane;
import sk.upjs.jpaz2.Turtle;

abstract class DefaultPane extends Pane {


    private static final ImageShape BACKGROUND = new ImageShape(DefaultPane.class.getResource("/background.png"));//background


    private static Sound sound;                                                                                         //making sound


    protected static final int PANE_WIDTH = BACKGROUND.getWidth();                                                      //pane width
    protected static final int PANE_HEIGHT = BACKGROUND.getHeight();                                                    //pane height


    protected static final int WALL_SIZE = 22;                                                                          //size of wall_Block


    //DefaultPane constructor
    public DefaultPane() {
        this.resize(PANE_WIDTH, PANE_HEIGHT);                                                                           //changing size of pane
        this.drawBackground();                                                                                          //setting background
        this.playMusic();                                                                                               //playing music
    }


    //playing music
    private void playMusic() {
        if (this.setMusic() == null) return;
        sound = new Sound(this.setMusic());
        sound.loop();
    }


    //stoping music
    protected void stopMusic() {
        sound.stop();
    }


    //setter of music
    protected String setMusic() {
        return null;
    }


    //drawing background
    private void drawBackground() {
        if (setBackgroundShape() == null)
            return;


        Turtle painter = new Turtle();
        painter.setShape(setBackgroundShape());
        this.add(painter);
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);
    }


    //changing background
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }
}
