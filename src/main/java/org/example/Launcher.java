package org.example;

import sk.upjs.jpaz2.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Launcher {

    public static void main(String[] args) {
        //making file to changing levels
        File file = new File("Levels.txt");
        if (!file.exists()) {
            try (PrintWriter pw = new PrintWriter(file)) {
                pw.println(0);
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        MenuPane menu = new MenuPane();
        Window window = new Window(menu);
    }
}