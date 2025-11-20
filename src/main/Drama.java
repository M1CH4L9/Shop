package main;

import enums.GENRE;

public class Drama extends Program {
    public Drama(String title, int numDevices) {
        super(title, GENRE.DRAMA, numDevices);
    }
}
