package main;

import enums.GENRE;

public class Action extends Program {
    public Action(String title, int numDevices) {
        super(title, GENRE.ACTION, numDevices);
    }
}
