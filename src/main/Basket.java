package main;

import scripts.Pricelist;

import java.util.*;


public class Basket {
    private final List<Program> programs = new ArrayList<>();
    private final Client client;
    private final String client_name;
    private final boolean has_subscription;

    public Basket(Client client, String client_name, boolean has_subscription) {
        this.client = client;
        this.client_name = client_name;
        this.has_subscription = has_subscription;
    }

    public void add(Program program) {
        programs.add(program);
    }
    public void clear() {
        programs.clear();
    }
    public List<Program> getPrograms() {
        return programs;
    }
    public Client getClient() {
        return client;
    }

    public double calculateTotal() {
        double total = 0;
        for (Program program : programs) {
            double price = Pricelist.getPricelist().getPrice(program, has_subscription);
            if (price != -1) total += price;
        }
        return total;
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
            } else {
                //System.out.println(ruleType);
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