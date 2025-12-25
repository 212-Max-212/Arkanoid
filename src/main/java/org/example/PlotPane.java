package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.JPAZUtilities;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class PlotPane extends DefaultPane {


    private static final ImageShape BACKGROUND = new ImageShape(PlotPane.class.getResource("/arkanoid.png"));     //image of background
    private static final ImageShape PLOT_SHAPE = new ImageShape(PlotPane.class.getResource("/plot.png"));         //image of plot
    private static final ImageShape SKIP_HINT = new ImageShape(PlotPane.class.getResource("/skip_hint.png"));     //image of skip hint


    private static final String PLOT_MUSIC = "/sounds/plot.wav";                                                        //music path for plot


    private static final int HINT_WIDTH = SKIP_HINT.getWidth();                                                         //hint width
    private static final int HINT_HEIGHT = SKIP_HINT.getHeight();                                                       //hint height


    private final Turtle plot = new Turtle();                                                                           //making turtle to show text


    private boolean goToLevel;                                                                                          //boolean to go to level


    //hint to move to level
    public void addHint() {
        Turtle painter = new Turtle();
        painter.setShape(SKIP_HINT);
        this.add(painter);
        painter.setPosition(PANE_WIDTH - (HINT_WIDTH + HINT_HEIGHT) / 2.0, PANE_HEIGHT - HINT_HEIGHT);            //setting position of hint
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);
    }


    //plot moving
    public void movingText() {
        this.plot.setShape(PLOT_SHAPE);
        this.add(this.plot);
        this.plot.setY(PANE_HEIGHT + PANE_HEIGHT / 2.0);                                                                //setting plot under window to move it upper


        while (this.plot.getY() >= PANE_HEIGHT / 2.0) {                                                                 //animating plot before it isn`t full on screen
            JPAZUtilities.delay(50);
            this.plot.setY(plot.getY() - 2);
        }
        this.plot.stamp();                                                                                              //drawing plot image
        this.remove(this.plot);


        this.addHint();
    }


    //go to level
    public void goToLevel() {
        if (this.plot.getY() > PANE_HEIGHT / 2.0)
            return;                                                                                                     //check if plot is full on screen


        this.stopMusic();                                                                                               //stop plot music
        this.goToLevel = true;
    }


    //getter of goToLevel
    public boolean isGoToLevel() {
        return goToLevel;
    }


    //setting background
    @Override
    protected ImageShape setBackgroundShape() {
        return BACKGROUND;
    }


    //setter of music
    @Override
    protected String setMusic() {
        return PLOT_MUSIC;
    }


    //debugging tool for skip plot animation
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            plot.setY(PANE_HEIGHT / 2.0);
        }
    }


    //going to level
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            goToLevel();
        }
    }


    //going to level (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            goToLevel();
        }
    }
}
