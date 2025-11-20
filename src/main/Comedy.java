package main;

import enums.GENRE;

public class Comedy extends Program {
    public Comedy(String title, int numDevices) {
        super(title, GENRE.COMEDY, numDevices);
    }
}
