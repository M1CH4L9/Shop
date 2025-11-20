package main;

import enums.GENRE;
import scripts.Pricelist;

import java.util.*;

public class Wishlist {
    private final String client_name;
    private final boolean has_subscription;
    private final List<Program> programs = new ArrayList<>();

    public Wishlist(String client_name, boolean has_subscription) {
        this.client_name = client_name;
        this.has_subscription = has_subscription;
    }
    public void add(Program p) {
        programs.add(p);
    }
    public void remove(Program p) {
        programs.remove(p);
    }
    public List<Program> getPrograms() {
        return programs;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(client_name).append(": ");
        if (programs.isEmpty()) {
            return sb.append("-- pusto\n").toString();
        }
        sb.append("\n");
        for (Program program : programs) {
            double total = Pricelist.getPricelist().getPrice(program, has_subscription);
            double unitPrice = total / program.getNumDevices();
            int ruleType = Pricelist.getPricelist().getRuleType(program);

            sb.append(program.getTitle());
            sb.append(", typ: ");
            sb.append(program.getGenre());
            sb.append(", ile: ");
            sb.append(program.getNumDevices());

            if(program.getNumDevices() == 1){
                sb.append(" urządzenie, ");
            }
            else {
                sb.append(" urządzenia, ");
            }

            if (total == -1) {
                sb.append("ceny brak");
            }
            else {
                //System.out.println("ruleType: " + ruleType);
                if(ruleType == 3){
                    sb.append("cena stała ");
                }
                else{
                    sb.append("cena ");
                }
                sb.append(String.format("%.2f", unitPrice));
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
