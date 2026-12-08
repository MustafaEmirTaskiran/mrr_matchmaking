package model;

public abstract class Oyuncu {
    protected int id;
    protected String kullaniciAdi;

    public Oyuncu(int id, String kullaniciAdi) {
        this.id = id;
        this.kullaniciAdi = kullaniciAdi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }
}
