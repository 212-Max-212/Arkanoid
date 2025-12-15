package org.example;

import sk.upjs.jpaz2.*;

public class Launcher {

    public static void main(String[] args) {
        //MainWindow mainWindow = new MainWindow("Menu");
        //GameWindow window = new GameWindow("Arkanoid");
        //Level_1 lvl1 = new Level_1("Level 1");


        MenuPane menu = new MenuPane();



        JPAZWindow window = new JPAZWindow();
        window.setSize(640, 672);
        window.setIconImage(new ImageShape("/icon.png"));


        window.setTitle("Menu");
        window.setPane(menu);

        while (!menu.isPlay()) {
            JPAZUtilities.delay(0);
        }

        Turtle loading = new Turtle();
        loading.setShape(new ImageShape("/loading.png"));


        menu.add(loading);
        Level_1 Level_1 = new Level_1();
        JPAZUtilities.delay(250);

        window.setTitle("Level_1");
        window.setPane(Level_1);
    }
}