package org.example;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;
import java.io.InputStream;

public class Sound {


    private Clip clip;                                                                                                  //making clip


    //Sound constructor
    public Sound(String path) {
        if (path == null) {
            return;
        }


        try {
            InputStream audioSrc = getClass().getResourceAsStream(path);                                                //getting audio as stream


            if (audioSrc == null) {
                return;
            }


            BufferedInputStream bufferedIn = new BufferedInputStream(audioSrc);                                         //buffering stream
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);                                 //working with audio
            clip = AudioSystem.getClip();                                                                               //setting clip
            clip.open(audioStream);                                                                                     //opening audio
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    //play sound
    public void play() {
        if (clip == null) {
            return;
        }


        clip.stop();                                                                                                    //stopping clip
        clip.setFramePosition(0);                                                                                       //starting from 0
        clip.start();                                                                                                   //starting clip once
    }


    //repeat sound
    public void loop() {
        if (clip == null) {
            return;
        }


        clip.loop(Clip.LOOP_CONTINUOUSLY);                                                                              //playing clip repeatedly
    }


    //stop sound
    public void stop() {
        if (clip != null) {
            clip.stop();
        }
    }
}
