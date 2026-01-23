package org.example;

import sk.upjs.jpaz2.ImageShape;

import static org.example.Boss.*;

public class Level_5 extends GamePane {


    protected static final ImageShape BACKGROUND = new ImageShape(Level_5.class.getResource("/level_5.png"));     //background for Level_5
    private static final String MUSIC = "level_5";                                                                      //name of level music
    private String direction = "LEFT";                                                                                  //starting direction
    private Boss boss;                                                                                                  //making boss


    //boss movement
    public void bossMovement() {
        byte speed = 1;                                                                                                 //boss speed


        switch (direction) {                                                                                            //changing directions
            case "LEFT":
                boss.setX(boss.getX() - speed);
                if (boss.getX() - BOSS_WIDTH / 2.0 < 2 * WALL_SIZE)                                                     //changing direction
                    direction = "UP";
                break;
            case "UP":
                boss.setY(boss.getY() - speed);
                if (boss.getY() - BOSS_HEIGHT / 2.0 + BOSS_HEIGHT_BORDER < 2 * WALL_SIZE)                               //changing direction
                    direction = "RIGHT";
                break;
            case "RIGHT":
                boss.setX(boss.getX() + speed);
                if (boss.getX() + BOSS_WIDTH / 2.0 > PANE_WIDTH - 2 * WALL_SIZE)                                        //changing direction
                    direction = "DOWN";
                break;
            case "DOWN":
                boss.setY(boss.getY() + speed);
                if (boss.getY() - BOSS_HEIGHT_BORDER > PANE_HEIGHT / 2.0)                                               //changing direction
                    direction = "LEFT";
                break;
        }
    }


    //adding boss
    @Override
    public void addBoss() {
        this.boss = new Boss();
        this.setBoss(this.boss);
        this.add(this.boss);
        this.boss.setPosition(PANE_WIDTH / 2.0, PANE_HEIGHT / 2.0);
    }


    //setting aimCount to 1 for correct onTick method
    @Override
    public void countBreakableAims() {
        this.setAimCount(1);
    }


    //removing boss
    @Override
    public void removeAll() {
        this.remove(this.boss);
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


    //game loop corrected to boss fight
    @Override
    protected void onTick() {
        if (this.getAimCount() == 0) return;


        if (this.boss.getLives() != 0) {                                                                                //if boss has lives
            super.onTick();
            this.bossMovement();
        } else {                                                                                                        //if boss han`t lives
            this.setAimCount(0);
            this.checkWin();
        }
    }
}
