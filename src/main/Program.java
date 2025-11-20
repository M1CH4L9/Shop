package main;

import enums.GENRE;

public abstract class Program {
    private final String title;
    private final GENRE genre;
    private int numDevices;

    public Program(String title, GENRE genre, int numDevices) {
        this.title = title;
        this.genre = genre;
        this.numDevices = numDevices;
    }

    public String getTitle() {
        return title;
    }
    public GENRE getGenre() {
        return genre;
    }
    public int getNumDevices() {
        return numDevices;
    }
    public void setNumDevices(int numDevices) {
        this.numDevices = numDevices;
    }
}
