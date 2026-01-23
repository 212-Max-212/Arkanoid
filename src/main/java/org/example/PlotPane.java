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
    private static final String MUSIC = "plot";                                                                         //name of plot music
    private static final Turtle PLOT = new Turtle();                                                                    //making turtle to show text
    private static final int HINT_WIDTH = SKIP_HINT.getWidth();                                                         //hint width
    private static final int HINT_HEIGHT = SKIP_HINT.getHeight();                                                       //hint height
    private static final int ANIMATION_DELAY_MS = 50;                                                                   //animation delay
    private static final int ANIMATION_SPEED = 2;                                                                       //animation speed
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
        PLOT.setShape(PLOT_SHAPE);
        this.add(PLOT);
        PLOT.setY(PANE_HEIGHT * 1.5);                                                                                   //setting plot under window to move it upper


        while (PLOT.getY() >= PANE_HEIGHT / 2.0) {                                                                      //animating plot before it isn`t full on screen
            JPAZUtilities.delay(ANIMATION_DELAY_MS);
            PLOT.setY(PLOT.getY() - ANIMATION_SPEED);
        }


        PLOT.stamp();                                                                                                   //drawing plot image
        this.remove(PLOT);
        this.addHint();                                                                                                 //adding hint on screen
    }


    //go to level
    public void goToLevel() {
        if (PLOT.getY() > PANE_HEIGHT / 2.0)
            return;                                                                                                     //check if plot is full on screen


        Sound.clearMem(MUSIC);                                                                                          //removing plot music from memory
        this.goToLevel = true;                                                                                          //setting go to level to true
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


    //debugging tool for skip plot animation
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            PLOT.setY(PANE_HEIGHT / 2.0);
        }
    }


    //going to level
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.goToLevel();
        }
    }
}
