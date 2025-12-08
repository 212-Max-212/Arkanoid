package org.example;

public class Level_1 extends GameWindow {


    private int count_On_Row1 = 17;
    private int count_On_Row2 = 16;


    public Level_1(String title) {
        super(title);
        for (int i = 0; i < count_On_Row1; i++) {
            Aim aim = new Aim(true);
            this.add(aim);
            aim.setPosition(32 * (2 + i), WINDOW_HEIGHT / 2.0);
            this.aims.add(aim);
        }
        for (int i = 0; i < count_On_Row2; i++) {
            Aim aim = new Aim(true);
            this.add(aim);
            aim.setPosition(16 + 32 * (2 + i), WINDOW_HEIGHT / 2.0 - 16);
            this.aims.add(aim);
        }
    }
}
