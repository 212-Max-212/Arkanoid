package org.example;

import java.util.Iterator;
import java.util.LinkedList;

public class Level_1 extends GameWindow {


    private LinkedList<Aim> aims = new LinkedList<>();


    private int count_On_Row1 = 17;
    private int count_On_Row2 = 16;


    public Level_1(String title) {
        super(title);
        for (int i = 0; i < count_On_Row1; i++) {
            Aim aim = new Aim(true);
            this.add(aim);
            aim.setPosition(32 * (2 + i), window_Height / 2.0);
            this.aims.add(aim);
        }
        for (int i = 0; i < count_On_Row2; i++) {
            Aim aim = new Aim(true);
            this.add(aim);
            aim.setPosition(16+32 * (2 + i), window_Height / 2.0 -16);
            this.aims.add(aim);
        }
    }


    @Override
    protected void onTick() {
        super.onTick();


        boolean bounced = false;


        Iterator<Aim> it = aims.iterator();

        while (it.hasNext()) {

            Aim aim = it.next();

            if (this.ball.check_Aim_Collision(aim)) {


                if(aim.isBreackable()){
                it.remove();
                this.remove(aim);
                }


                if (!bounced) {
                    this.ball.aim_Bounce(aim);
                    bounced = true;
                }
            }
        }
    }
}
