package org.example;

import sk.upjs.jpaz2.*;

public class Window extends JPAZWindow {


    private static TickTimer tickTimer = new TickTimer();
    private boolean pressedPlay;


    public Window(MenuPane menu) {

        this.setSize(640, 672);
        this.setIconImage(new ImageShape("/icon.png"));
        this.setResizable(false);
        this.setTitle("Menu");
        this.center();


        this.setPane(menu);
        while (!menu.isPlay()) {
            JPAZUtilities.delay(0);
        }
        Turtle loading = new Turtle();
        loading.setShape(new ImageShape("/loading.png"));
        menu.add(loading);

        Level_1 lvl = new Level_1();
        JPAZUtilities.delay(150);
        this.setTitle("Level 1");
        this.setPane(lvl);


        tickTimer = new TickTimer(this.toString()) {
            protected void onTick() {
                Window.this.onTick();
            }
        };
        setTickPeriod(32);

    }


    public void setTickPeriod(long tickPeriod) {
        synchronized (JPAZUtilities.getJPAZLock()) {
            tickTimer.setTickPeriod(tickPeriod);
        }
    }


    public void checkToPlay(MenuPane menu) {
        if (menu == null || !menu.isPlay()) return;
        pressedPlay = true;
        Turtle loading = new Turtle();
        loading.setShape(new ImageShape("/loading.png"));
        menu.add(loading);
        Level_1 lvl = new Level_1();
        JPAZUtilities.delay(150);
        this.setTitle("Level 1");
        this.setPane(lvl);
    }


    protected void onTick() {
        if (!pressedPlay) return;
        {
            this.checkToPlay((MenuPane) this.getPane());
        }
    }
}
