package model;

public class Team {
    private Player[] oyuncular;
    private int toplamMmr;
    private double ortalamaMmr;

    public Team() {
        this.oyuncular = new Player[5];
    }

    public Team(Player[] oyuncular) {
        this.oyuncular = oyuncular;
        // TODO: toplamMmr ve ortalamaMmr hesapla
    }

    public Player[] getOyuncular() {
        return oyuncular;
    }

    public int getToplamMmr() {
        return toplamMmr;
    }

    public double getOrtalamaMmr() {
        return ortalamaMmr;
    }
}
