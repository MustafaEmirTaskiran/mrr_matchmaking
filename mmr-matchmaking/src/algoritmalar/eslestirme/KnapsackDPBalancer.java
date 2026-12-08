package algoritmalar.eslestirme;

import algoritmalar.AbstractAlgoritma;
import model.Lobby;
import model.Player;

public class KnapsackDPBalancer extends AbstractAlgoritma implements TakimDengeleyici {

    public KnapsackDPBalancer() {
        super("Knapsack DP Balancer");
    }

    @Override
    public Lobby dengele(Player[] onOyuncu) {
        // TODO: Dinamik programlamayla toplam MMR'nin yarısına en yakın 5 kişilik grubu bul
        return null;
    }
}
