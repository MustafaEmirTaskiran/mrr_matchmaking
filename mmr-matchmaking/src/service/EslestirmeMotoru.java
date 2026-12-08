package service;

import algoritmalar.arama.AramaAlgoritmasi;
import algoritmalar.eslestirme.TakimDengeleyici;
import algoritmalar.siralama.SiralamaAlgoritmasi;
import model.Lobby;
import model.Player;

public class EslestirmeMotoru {
    private SiralamaAlgoritmasi siralamaAlgoritmasi;
    private AramaAlgoritmasi aramaAlgoritmasi;
    private TakimDengeleyici takimDengeleyici;

    public EslestirmeMotoru(SiralamaAlgoritmasi siralamaAlgoritmasi,
                            AramaAlgoritmasi aramaAlgoritmasi,
                            TakimDengeleyici takimDengeleyici) {
        this.siralamaAlgoritmasi = siralamaAlgoritmasi;
        this.aramaAlgoritmasi = aramaAlgoritmasi;
        this.takimDengeleyici = takimDengeleyici;
    }

    public Lobby lobiOlustur(Player[] kuyruk, int hedefMmr) {
        // TODO: Kuyruktaki oyuncuları sırala, aday ara, 10 kişiyi seç ve dengeleyiciyle lobiyi oluştur
        return null;
    }
}
