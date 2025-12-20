package org.example;

import sk.upjs.jpaz2.ImageShape;
import sk.upjs.jpaz2.JPAZUtilities;
import sk.upjs.jpaz2.Turtle;

import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;

public class PlotPane extends DefaultPane {


    Turtle plot;


    //plot moving
    public void movingText() {
        this.plot = new Turtle();                                                                                       //making turtle to show plot
        this.plot.setShape(new ImageShape(getClass().getResource("/plot.png")));                                  //setting image of plot
        this.add(this.plot);                                                                                            //adding turtle to PlotPane
        this.plot.setY(PANE_HEIGHT + PANE_HEIGHT / 2.0);                                                                //setting plot under window to move it upper


        while (this.plot.getY() >= PANE_HEIGHT / 2.0) {                                                                 //animating plot before it isn`t full on screen
            JPAZUtilities.delay(50);
            this.plot.setY(plot.getY() - 1);
        }
    }


    //skipping plot animation
    @Override
    protected void onKeyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            plot.setY(PANE_HEIGHT / 2.0);
        }
    }


    //go to level
    @Override
    protected void onMouseClicked(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.goToLevel();
        }
    }


    //go to level (for better experience)
    @Override
    protected void onMouseDragged(int x, int y, MouseEvent detail) {
        if (detail.getButton() == MouseEvent.BUTTON1) {
            this.goToLevel();
        }
    }


    //TODO go to level
    public void goToLevel() {
        if (plot.getY() <= PANE_HEIGHT / 2.0) {
            System.out.println("GO TO LEVEL");
        }
    }


    @Override
    public void setBackground() {
        Turtle painter = new Turtle();                                                                                  //initialize painter
        painter.setShape(new ImageShape(getClass().getResource("/arkanoid_with_dou_darker.png")));                //setting image of background
        this.add(painter);                                                                                              //adding turtle to DefaultPane
    }
}
