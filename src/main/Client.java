package main;

import enums.GENRE;
import scripts.*;

import java.util.*;

public class Client {
    private final String client_name;
    private double wallet;
    private final boolean has_subscription;
    public static final boolean YES = true;
    public static final boolean NO = false;
    private final Wishlist wishlist;
    private final Basket basket;
    public static final String CARD = "CARD";
    public static final String TRANSFER = "TRANSFER";
    private List<Program> lastTransaction = new ArrayList<>();

    public Client(String client_name, double wallet, boolean has_subscription) {
        this.client_name = client_name;
        this.wallet = wallet;
        this.has_subscription = has_subscription;

        this.wishlist = new Wishlist(this.client_name, this.has_subscription);
        this.basket = new Basket(this, this.client_name, this.has_subscription);
    }


    public void pack() {
        basket.clear();
        List<Program> programs_to_move = new ArrayList<>();
        for (Program program : wishlist.getPrograms()) {
            double price = Pricelist.getPricelist().getPrice(program, has_subscription);
            if (price != -1) {
                programs_to_move.add(program);
            }
        }

        for (Program program : programs_to_move) {
            basket.add(program);
            wishlist.remove(program);
        }
    }

    public void returnVOD(GENRE genre, String title, int num_devices_to_return) {
        Program bought = lastTransaction.stream()
                .filter(p -> p.getGenre() == genre && p.getTitle().equals(title))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Brak zakupionego programu do zwrotu"));

        int boughtDevices = bought.getNumDevices();
        int toReturn = Math.min(num_devices_to_return, boughtDevices);

        double unitPrice = Pricelist.getPricelist().getPrice(bought, has_subscription)/boughtDevices;
        wallet += unitPrice * toReturn;

        bought.setNumDevices(boughtDevices-toReturn);

        basket.add(genre.create(title, toReturn));
    }


    public void pay(String payment_method, boolean partial_payment) {
        double total = basket.calculateTotal();

        if (payment_method.equals(CARD)) {
            total = total + (total * 0.02);
        }

        if (wallet >= total) {
            wallet -= total;
            lastTransaction = new ArrayList<>(basket.getPrograms());
            basket.clear();
            return;
        }

        if (!partial_payment) {
            basket.clear();
            wishlist.getPrograms().clear();
            return;
        }

        List<Program> original = new ArrayList<>(basket.getPrograms());
        List<Program> bought = new ArrayList<>();
        List<Program> leftover  = new ArrayList<>();
        double remaining = wallet;

        original.sort((p1, p2) -> {
            double u1 = Pricelist.getPricelist().getPrice(p1, has_subscription) / p1.getNumDevices();
            double u2 = Pricelist.getPricelist().getPrice(p2, has_subscription) / p2.getNumDevices();
            return Double.compare(u2, u1);
        });

        for (Program p : original) {
            double fullPrice = Pricelist.getPricelist().getPrice(p, has_subscription);
            double unitPrice = fullPrice / p.getNumDevices();

            int payDevices = (int)(remaining / unitPrice);
            if (payDevices > p.getNumDevices()) {
                payDevices = p.getNumDevices();
            }

            remaining -= payDevices * unitPrice;

            if (payDevices > 0) {
                bought.add(p.getGenre().create(p.getTitle(), payDevices));
            }

            int left = p.getNumDevices() - payDevices;
            if (left > 0) {
                leftover.add(p.getGenre().create(p.getTitle(), left));
            }
        }

        basket.clear();
        leftover.forEach(basket::add);
        wallet = remaining;
        lastTransaction = bought;
    }

    public void add(Program program) {
        wishlist.add(program);
    }

    public Wishlist getWishlist() {
        return wishlist;
    }

    public Basket getBasket() {
        return basket;
    }

    public boolean hasSubscription() {
        return has_subscription;
    }

    public String getWallet() {
        return String.format("%.2f", wallet);
    }
}