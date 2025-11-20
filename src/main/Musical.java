package main;

import enums.GENRE;

public class Musical extends Program {
    public Musical(String title, int numDevices) {
        super(title, GENRE.MUSICAL, numDevices);
    }
}
