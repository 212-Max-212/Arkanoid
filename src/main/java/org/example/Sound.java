package org.example;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class Sound {


    private static final String MENU_MUSIC = "/sounds/menu.wav";                                                        //music path for menu
    private static final String FINAL_MUSIC = "/sounds/final.wav";                                                      //winning music
    private static final String WIN_SOUND = "/sounds/win.wav";                                                          //win sound
    private static final String LOSE_SOUND = "/sounds/lose.wav";                                                        //lose sound
    private static final String FALL_SOUND = "/sounds/fall.wav";                                                        //fall sound
    private static final String LEVEL_1_MUSIC = "/sounds/level_1.wav";                                                  //music path for Level_1
    private static final String LEVEL_2_MUSIC = "/sounds/level_2.wav";                                                  //music path for Level_2
    private static final String LEVEL_3_MUSIC = "/sounds/level_3.wav";                                                  //music path for Level_3
    private static final String LEVEL_4_MUSIC = "/sounds/level_4.wav";                                                  //music path for Level_4
    private static final String LEVEL_5_MUSIC = "/sounds/level_5.wav";                                                  //music path for Level_5
    private static final String PLOT_MUSIC = "/sounds/plot.wav";                                                        //music path for plot
    private static final String HIT_SOUND = "/sounds/hit.wav";                                                          //hit sound


    private static final Map<String, Clip> clips = new HashMap<>();                                                     //map of names and sounds clips
    private static final Map<String, String> soundPaths = new HashMap<>();                                              //map of names and sounds paths


    public static boolean turnedOn = true;                                                                              //to turn on or turn off sound


    //writing to soundPaths music names and paths
    static {
        soundPaths.put("win", WIN_SOUND);
        soundPaths.put("lose", LOSE_SOUND);
        soundPaths.put("fall", FALL_SOUND);
        soundPaths.put("hit", HIT_SOUND);
        soundPaths.put("menu", MENU_MUSIC);
        soundPaths.put("final", FINAL_MUSIC);
        soundPaths.put("plot", PLOT_MUSIC);
        soundPaths.put("level_1", LEVEL_1_MUSIC);
        soundPaths.put("level_2", LEVEL_2_MUSIC);
        soundPaths.put("level_3", LEVEL_3_MUSIC);
        soundPaths.put("level_4", LEVEL_4_MUSIC);
        soundPaths.put("level_5", LEVEL_5_MUSIC);
    }


    //Sound constructor (private to call sound as static)
    private Sound() {
    }


    //initialize sounds
    public static void initialize(String soundName) {
        if (!turnedOn || soundName == null || clips.containsKey(soundName)) {                                           //do not initialize if sound is turned off or if wrong name
            return;                                                                                                     //or if it is initialized
        }


        String path = soundPaths.get(soundName);                                                                        //getting path of sound by name
        if (path == null) {                                                                                             //checking if it isn`t wrong path
            return;
        }


        Clip clip = loadClip(path);                                                                                     //loading clip from path
        if (clip != null) {                                                                                             //if right clip
            clips.put(soundName, clip);                                                                                 //putting clip and name to map
        }
    }


    //loading clip from path
    private static Clip loadClip(String path) {
        if (path == null) {                                                                                             //if wrong path
            return null;
        }


        try {
            InputStream input = Sound.class.getResourceAsStream(path);                                                  //getting audio as input


            if (input == null) {                                                                                        //if wrong audio
                return null;
            }


            BufferedInputStream bufferedIn = new BufferedInputStream(input);                                            //buffering audio
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);                                 //making input as audio
            Clip clip = AudioSystem.getClip();                                                                          //initialize clip
            clip.open(audioStream);                                                                                     //opening clip


            return clip;                                                                                                //returning clip from path
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    //playing sound
    public static void play(String soundName) {
        if (!turnedOn || soundName == null) {                                                                           //if sounds turned off or wrong name
            return;
        }


        if (!clips.containsKey(soundName)) {                                                                            //if clip is not initialized
            initialize(soundName);
        }


        Clip clip = clips.get(soundName);                                                                               //initialize clip
        if (clip == null) {                                                                                             //for wrong sound
            return;
        }


        clip.stop();                                                                                                    //stopping sound
        clip.setFramePosition(0);                                                                                       //starting sound from beginning
        clip.start();                                                                                                   //playing sound
    }


    //looping sound
    public static void loop(String soundName) {
        if (!turnedOn || soundName == null) {                                                                           //if sounds turned off or wrong name
            return;
        }


        if (!clips.containsKey(soundName)) {                                                                            //if clip is not initialized
            initialize(soundName);
        }


        Clip clip = clips.get(soundName);                                                                               //initialize clip
        if (clip == null) {                                                                                             //for wrong sound
            return;
        }

        clip.loop(Clip.LOOP_CONTINUOUSLY);                                                                              //looping sound
    }


    //stopping music
    public static void stop(String soundName) {
        if (soundName == null) {                                                                                        //if wrong name
            return;
        }

        Clip clip = clips.get(soundName);                                                                               //initialize clip
        if (clip != null) {
            clip.stop();                                                                                                //stopping clip
        }
    }


    //stopping all music
    public static void stopAll() {
        for (Clip clip : clips.values()) {                                                                              //going through all clips for stop them
            if (clip != null) {
                clip.stop();                                                                                            //stopping clip
            }
        }
    }


    //clearing sound from memory
    public static void clearMem(String soundName) {
        if (soundName == null) {                                                                                        //if wrong name
            return;
        }

        Clip clip = clips.remove(soundName);                                                                            //removing clip
        if (clip != null) {
            clip.stop();                                                                                                //stopping clip
            clip.close();                                                                                               //closing clip
        }
    }
}
