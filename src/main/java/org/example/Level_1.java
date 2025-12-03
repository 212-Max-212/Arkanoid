package org.example;


public class Level_1 extends GameWindow {


    private Aim[] aims = new Aim[17];


    public Level_1(String title) {
        super(title);
        for (int i = 0; i < aims.length; i++) {
            aims[i] = new Aim(true);
            this.add(aims[i]);
            aims[i].setPosition(32*(2+i),window_Height/2.0);
        }
    }

    public void remove_Aim(int delete){
        Aim [] newAims = new Aim[aims.length-1];
        System.arraycopy(aims,0,newAims,0,delete);
        System.arraycopy(aims,delete+1,newAims,delete,aims.length-delete-1);
        aims = newAims;
    }


    @Override
    protected void onTick() {
        super.onTick();
        for (int i = 0; i < aims.length; i++) {
            this.ball.check_Aim_Collision(aims[i],this);
            if(ball.isBroke()){
                this.remove_Aim(i);
                this.ball.setBroke(false);
            }
        }
    }
}
