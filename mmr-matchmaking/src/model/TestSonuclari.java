package model;

public class TestSonuclari {
    private String algoritmaAdi;
    private int veriBoyutu;
    private long sureNs;
    private long bellekByte;
    private long karsilastirmaSayisi;

    public TestSonuclari(String algoritmaAdi, int veriBoyutu, long sureNs, long bellekByte, long karsilastirmaSayisi) {
        this.algoritmaAdi = algoritmaAdi;
        this.veriBoyutu = veriBoyutu;
        this.sureNs = sureNs;
        this.bellekByte = bellekByte;
        this.karsilastirmaSayisi = karsilastirmaSayisi;
    }

    public String getAlgoritmaAdi() {
        return algoritmaAdi;
    }

    public int getVeriBoyutu() {
        return veriBoyutu;
    }

    public long getSureNs() {
        return sureNs;
    }

    public long getBellekByte() {
        return bellekByte;
    }

    public long getKarsilastirmaSayisi() {
        return karsilastirmaSayisi;
    }
}
