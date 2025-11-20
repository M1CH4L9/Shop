package scripts;

import enums.GENRE;
import main.Program;

import java.util.ArrayList;
import java.util.List;

public class Pricelist {
    private static Pricelist instance;
    private final List<RuleEntry> entries = new ArrayList<>();

    private Pricelist() {}

    public static Pricelist getPricelist() {
        if (instance == null) {
            instance = new Pricelist();
        }
        return instance;
    }

    private static class RuleEntry{
        GENRE genre;
        String title;
        Pricingrule rule;
        RuleEntry(GENRE g, String t, Pricingrule r) {
            genre = g;
            title = t;
            rule = r;
        }
    }

    public void add(GENRE genre, String title, int nonAbove, int nonBelow, int limit, int subPrice){
        entries.removeIf(e -> e.genre.equals(genre) && e.title.equals(title));
        entries.add(new RuleEntry(genre, title, new CalculatePrice(6, nonAbove, nonBelow, limit, subPrice)));
    }
    public void add (GENRE genre, String title, int nonAbove, int nonBelow, int limit){
        entries.removeIf(e -> e.genre.equals(genre) && e.title.equals(title));
        entries.add(new RuleEntry(genre, title, new CalculatePrice(5, nonAbove, nonBelow, limit, 0)));
    }
    public void add (GENRE genre, String title, int nonSubPerDevice, int subPerDevice){
        entries.removeIf(e -> e.genre.equals(genre) && e.title.equals(title));
        entries.add(new RuleEntry(genre, title, new CalculatePrice(4, nonSubPerDevice, subPerDevice, 0, 0)));
    }
    public void add (GENRE genre, String title, int pricePerDevice){
        entries.removeIf(e -> e.genre.equals(genre) && e.title.equals(title));
        entries.add(new RuleEntry(genre, title, new CalculatePrice(3, pricePerDevice, 0, 0, 0)));
    }


    public void remove(GENRE genre, String title) {
        entries.removeIf(e -> e.genre == genre && e.title.equals(title));
    }

    public double getPrice(Program program, boolean hasSubscription) {
        for (RuleEntry entry : entries) {
            if (entry.genre == program.getGenre() && entry.title.equals(program.getTitle())) {
                return entry.rule.calculatePrice(program.getNumDevices(), hasSubscription);
            }
        }
        return -1;
    }

    public int getRuleType(Program program) {
        for (RuleEntry entry : entries) {
            if (entry.genre == program.getGenre() && entry.title.equals(program.getTitle())) {
                return entry.rule.getRuleType();
            }
        }
        return -1;
    }
}