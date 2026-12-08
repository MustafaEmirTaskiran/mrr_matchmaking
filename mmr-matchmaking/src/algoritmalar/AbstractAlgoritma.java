package algoritmalar;

public abstract class AbstractAlgoritma {
    protected long karsilastirmaSayisi;
    protected String ad;

    public AbstractAlgoritma(String ad) {
        this.ad = ad;
        this.karsilastirmaSayisi = 0;
    }

    public long getKarsilastirmaSayisi() {
        return karsilastirmaSayisi;
    }

    public void sifirla() {
        this.karsilastirmaSayisi = 0;
    }

    public String getAd() {
        return ad;
    }
}
