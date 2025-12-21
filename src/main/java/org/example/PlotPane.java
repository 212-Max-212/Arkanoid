package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.JPAZUtilities;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.io.PrintWriter;

public class PlotPane extends DefaultPane {


    private static final ImageShape PLOT = new ImageShape(PlotPane.class.getResource("/plot.png"));               //image of plot
    private static final ImageShape HINT = new ImageShape(PlotPane.class.getResource("/skip_hint.png"));          //image of Hint
    Turtle plot;                                                                                                        //making turtle to show text
    private boolean goToLevel;                                                                                          //boolean to go to level


    //hint to move to level
    public void addHint() {
        int hintHeight = 16;
        int hintWidth = 66;
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(HINT);                                                                                         //setting image of skip hint
        this.add(painter);                                                                                              //adding turtle to PlotPane
        painter.setPosition(PANE_WIDTH - hintWidth, PANE_HEIGHT - hintHeight);                                    //setting position of hint
        painter.stamp();                                                                                                //drawing hint
        this.remove(painter);                                                                                           //removing turtle
    }


    //plot moving
    public void movingText() {
        this.plot = new Turtle();                                                                                       //initialize turtle
        this.plot.setShape(PLOT);                                                                                       //setting image of plot
        this.add(this.plot);                                                                                            //adding turtle to PlotPane
        this.plot.setY(PANE_HEIGHT + PANE_HEIGHT / 2.0);                                                                //setting plot under window to move it upper


        while (this.plot.getY() >= PANE_HEIGHT / 2.0) {                                                                 //animating plot before it isn`t full on screen
            JPAZUtilities.delay(50);
            this.plot.setY(plot.getY() - 1);
        }
        this.plot.stamp();                                                                                              //drawing plot image
        this.remove(this.plot);                                                                                         //removing turtle


        this.addHint();                                                                                                 //add hint to move to level
    }


    //go to level
    public void goToLevel() {
        if (this.plot.getY() > PANE_HEIGHT / 2.0)
            return;                                                                                                     //check if plot is full on screen


        //writing level 1 to file with levels
        try (PrintWriter pw = new PrintWriter("Levels.txt");) {
            pw.flush();                                                                                                 //deleting old data
            pw.println(1);                                                                                              //setting first level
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
    public void setBackground() {
        Turtle painter = new Turtle();                                                                                  //making turtle
        painter.setShape(new ImageShape(getClass().getResource("/arkanoid_with_dou_darker.png")));                //setting image of background
        this.add(painter);                                                                                              //adding turtle to PlotPane
        painter.stamp();                                                                                                //drawing background
        this.remove(painter);                                                                                           //removing turtle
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
