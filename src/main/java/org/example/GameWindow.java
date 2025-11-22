package org.example;

import sk.upjs.jpaz2.WinPane;

import java.awt.*;

public class GameWindow extends WinPane {


    public GameWindow() {
        this.resize(640, 640);

        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();

        double width = (screenSize.getWidth()-this.getWidth())/2.0;
        double height = (screenSize.getHeight()-this.getHeight())/2.0;

        this.setPosition(width,height);
        this.setResizable(false);

        this.setTitle("Arkanoid");
        this.setBackgroundColor(new Color(183, 169, 74));
    }
}
