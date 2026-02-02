package org.example;

import sk.upjs.jpaz2.ImageShape;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class PlotPane extends DefaultPane {


    private static final ImageShape BACKGROUND = new ImageShape(PlotPane.class.getResource("/images/arkanoid.png"));//image of background
    private static final String MUSIC = "plot";                                                                         //name of plot music
    private boolean goToLevel;                                                                                          //boolean to go to level


    //method to end plot
    public void endOfPlot() {
        Sound.clearMem(MUSIC);                                                                                          //removing plot music from memory
        this.goToLevel = true;                                                                                          //setting true to move to level
    }


    //getter of goToLevel
    public boolean isGoToLevel() {
        return this.goToLevel;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }


    //setting music
    @Override
    protected String setMusic() {
        return MUSIC;
    }


    //going to level
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            this.endOfPlot();
        }
    }


    //going to level
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.endOfPlot();
        }
    }


    //going to level
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        this.endOfPlot();
    }
}
