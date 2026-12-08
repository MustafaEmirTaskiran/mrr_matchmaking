package algoritmalar.eslestirme;

import algoritmalar.AbstractAlgoritma;
import model.Lobby;
import model.Player;

public class GreedyBalancer extends AbstractAlgoritma implements TakimDengeleyici {

    public GreedyBalancer() {
        super("Greedy Balancer");
    }

    @Override
    public Lobby dengele(Player[] onOyuncu) {
        // TODO: Oyuncuları sıralayıp her birini o an MMR toplamı düşük olan takıma ekle
        return null;
    }
}
