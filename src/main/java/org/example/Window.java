package org.example;

import sk.upjs.jpaz2.*;

public class Window extends JPAZWindow {


    public Window(MenuPane menu) {


        this.setSize(640, 672);
        this.setIconImage(new ImageShape("/icon.png"));
        this.setResizable(false);
        this.setTitle("Menu");
        this.center();


        this.setPane(menu);


        while (!menu.play) {
            JPAZUtilities.delay(0);
        }

//        PlotPane p = new PlotPane();
//        this.setPane(p);
//        p.movingText();


        Turtle loading = new Turtle();
        loading.setShape(new ImageShape("/loading.png"));
        menu.add(loading);


//        Level_2 lvl = new Level_2();
//        JPAZUtilities.delay(150);
//        this.setTitle("Level 2");
//        this.setPane(lvl);

        Level_1 lvl = new Level_1();
        JPAZUtilities.delay(150);
        this.setTitle("Level 1");
        this.setPane(lvl);

//        Level_3 lvl = new Level_3();
//        JPAZUtilities.delay(150);
//        this.setTitle("Level 3");
//        this.setPane(lvl);
    }
}
