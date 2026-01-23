package org.example;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class Sound {


    //sounds paths
    private static final String MENU_MUSIC_PATH = "/sounds/menu.wav";
    private static final String FINAL_MUSIC_PATH = "/sounds/final.wav";
    private static final String WIN_SOUND_PATH = "/sounds/win.wav";
    private static final String LOSE_SOUND_PATH = "/sounds/lose.wav";
    private static final String FALL_SOUND_PATH = "/sounds/fall.wav";
    private static final String LEVEL_1_MUSIC_PATH = "/sounds/level_1.wav";
    private static final String LEVEL_2_MUSIC_PATH = "/sounds/level_2.wav";
    private static final String LEVEL_3_MUSIC_PATH = "/sounds/level_3.wav";
    private static final String LEVEL_4_MUSIC_PATH = "/sounds/level_4.wav";
    private static final String LEVEL_5_MUSIC_PATH = "/sounds/level_5.wav";
    private static final String PLOT_MUSIC_PATH = "/sounds/plot.wav";
    private static final String HIT_SOUND_PATH = "/sounds/hit.wav";


    private static final Map<String, Clip> NAME_CLIP_MAP = new HashMap<>();                                             //map of names and sounds clips
    private static final Map<String, String> NAME_PATH_MAP = new HashMap<>();                                           //map of names and sounds paths


    public static boolean turnedOn = true;                                                                              //boolean to turn on or turn off sound


    //writing to NAME_PATH_MAP music names and paths
    static {
        NAME_PATH_MAP.put("win", WIN_SOUND_PATH);
        NAME_PATH_MAP.put("lose", LOSE_SOUND_PATH);
        NAME_PATH_MAP.put("fall", FALL_SOUND_PATH);
        NAME_PATH_MAP.put("hit", HIT_SOUND_PATH);
        NAME_PATH_MAP.put("menu", MENU_MUSIC_PATH);
        NAME_PATH_MAP.put("final", FINAL_MUSIC_PATH);
        NAME_PATH_MAP.put("plot", PLOT_MUSIC_PATH);
        NAME_PATH_MAP.put("level_1", LEVEL_1_MUSIC_PATH);
        NAME_PATH_MAP.put("level_2", LEVEL_2_MUSIC_PATH);
        NAME_PATH_MAP.put("level_3", LEVEL_3_MUSIC_PATH);
        NAME_PATH_MAP.put("level_4", LEVEL_4_MUSIC_PATH);
        NAME_PATH_MAP.put("level_5", LEVEL_5_MUSIC_PATH);
    }


    //Sound constructor (private to call sound as static)
    private Sound() {
    }


    //initialize sounds
    public static void initialize(String soundName) {
        if (!turnedOn ||                                                                                                //do not initialize if sound is turned off
                soundName == null ||                                                                                    //or if wrong sound name
                NAME_CLIP_MAP.containsKey(soundName))                                                                   //or if it is initialized
            return;


        String path = NAME_PATH_MAP.get(soundName);                                                                     //getting path of sound by name
        if (path == null)                                                                                               //checking if path exist
            return;


        Clip clip = loadClip(path);                                                                                     //loading clip from path
        if (clip != null) {                                                                                             //if right clip
            NAME_CLIP_MAP.put(soundName, clip);                                                                         //putting clip and name to map
        }
    }


    //loading clip from path
    private static Clip loadClip(String path) {
        if (path == null)
            return null;                                                                                                //if wrong path


        try {
            InputStream input = Sound.class.getResourceAsStream(path);                                                  //loading sound file from resources as stream


            if (input == null)
                return null;                                                                                            //if sound file not found


            BufferedInputStream bufferedIn = new BufferedInputStream(input);                                            //wrapping stream in buffer for efficient reading
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn);                                 //converting stream to audio format
            Clip clip = AudioSystem.getClip();                                                                          //creating empty audio clip object
            clip.open(audioStream);                                                                                     //loading audio data into clip memory


            return clip;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    //correcting sound before starting
    private static Clip correctingBeforePlaying(String soundName) {
        if (!turnedOn || soundName == null)
            return null;                                                                                                //if sounds turned off or wrong name


        if (!NAME_CLIP_MAP.containsKey(soundName))
            initialize(soundName);                                                                                      //if clip is not initialized


        Clip clip = NAME_CLIP_MAP.get(soundName);                                                                       //initialize clip


        clip.stop();                                                                                                    //stopping sound
        clip.setFramePosition(0);                                                                                       //starting sound from beginning
        return clip;
    }


    //playing sound
    public static void play(String soundName) {
        Clip clip = Sound.correctingBeforePlaying(soundName);
        if (clip == null)
            return;                                                                                                     //correcting problem if clip is null
        clip.start();                                                                                                   //playing sound
    }


    //looping sound
    public static void loop(String soundName) {
        Clip clip = Sound.correctingBeforePlaying(soundName);
        if (clip == null)
            return;                                                                                                     //correcting problem if clip is null
        clip.loop(Clip.LOOP_CONTINUOUSLY);                                                                              //looping sound
    }


    //stopping music
    public static void stop(String soundName) {
        if (soundName == null)
            return;                                                                                                     //if wrong name


        Clip clip = NAME_CLIP_MAP.get(soundName);                                                                       //initialize clip
        if (clip != null)
            clip.stop();                                                                                                //stopping clip
    }


    //stopping all music
    public static void stopAll() {
        for (Clip clip : NAME_CLIP_MAP.values()) {                                                                      //going through all clips for stop them
            if (clip != null)
                clip.stop();                                                                                            //stopping clip
        }
    }


    //clearing sound from memory
    public static void clearMem(String soundName) {
        if (soundName == null)
            return;                                                                                                     //if wrong name


        Clip clip = NAME_CLIP_MAP.remove(soundName);                                                                    //removing clip from map
        if (clip != null) {
            clip.stop();                                                                                                //stopping clip
            clip.close();                                                                                               //closing clip
        }
    }
}
