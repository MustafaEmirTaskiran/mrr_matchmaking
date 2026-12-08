package model;

public class Player extends Oyuncu {
    private int mmr;
    private int kazanma;
    private int kaybetme;
    private String rol;

    public Player(int id, String kullaniciAdi, int mmr, int kazanma, int kaybetme, String rol) {
        super(id, kullaniciAdi);
        this.mmr = mmr;
        this.kazanma = kazanma;
        this.kaybetme = kaybetme;
        this.rol = rol;
    }

    public int getMmr() {
        return mmr;
    }

    public void setMmr(int mmr) {
        this.mmr = mmr;
    }

    public int getKazanma() {
        return kazanma;
    }

    public void setKazanma(int kazanma) {
        this.kazanma = kazanma;
    }

    public int getKaybetme() {
        return kaybetme;
    }

    public void setKaybetme(int kaybetme) {
        this.kaybetme = kaybetme;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
