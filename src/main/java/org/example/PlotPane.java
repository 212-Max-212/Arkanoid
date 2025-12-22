package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.JPAZUtilities;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.io.PrintWriter;

public class PlotPane extends DefaultPane {


    private static final ImageShape BACKGROUND = new ImageShape(PlotPane.class.getResource("/arkanoid.png"));     //image of background
    private static final ImageShape PLOT_SHAPE = new ImageShape(PlotPane.class.getResource("/plot.png"));         //image of plot
    private static final ImageShape SKIP_HINT = new ImageShape(PlotPane.class.getResource("/skip_hint.png"));     //image of skip hint
    private boolean goToLevel;                                                                                          //boolean to go to level
    private static final int FIRST_LEVEL = 1;                                                                           //index of first level
    Turtle plot;                                                                                                        //making turtle to show text


    //hint to move to level
    public void addHint() {
        int hintHeight = 16;
        int hintWidth = 66;


        Turtle painter = new Turtle();
        painter.setShape(SKIP_HINT);
        this.add(painter);
        painter.setPosition(PANE_WIDTH - hintWidth, PANE_HEIGHT - hintHeight);                                    //setting position of hint
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);
    }


    //plot moving
    public void movingText() {
        this.plot = new Turtle();
        this.plot.setShape(PLOT_SHAPE);
        this.add(this.plot);
        this.plot.setY(PANE_HEIGHT + PANE_HEIGHT / 2.0);                                                                //setting plot under window to move it upper


        while (this.plot.getY() >= PANE_HEIGHT / 2.0) {                                                                 //animating plot before it isn`t full on screen
            JPAZUtilities.delay(50);
            this.plot.setY(plot.getY() - 1);
        }
        this.plot.stamp();                                                                                              //drawing plot image
        this.remove(this.plot);


        this.addHint();
    }


    //go to level
    public void goToLevel() {
        if (this.plot.getY() > PANE_HEIGHT / 2.0)
            return;                                                                                                     //check if plot is full on screen


        //writing level 1 to file with levels
        try (PrintWriter pw = new PrintWriter("Levels.txt")) {
            pw.flush();                                                                                                 //deleting old data
            pw.println(FIRST_LEVEL);                                                                                    //setting first level
        } catch (IOException e) {
            throw new RuntimeException();
        }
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
