package algoritmalar.arama;

import algoritmalar.AbstractAlgoritma;
import model.Player;

public class LinearSearch extends AbstractAlgoritma implements AramaAlgoritmasi {

    public LinearSearch() {
        super("Linear Search");
    }

    @Override
    public int ara(Player[] oyuncular, int hedefMmr) {
        // TODO: Diziyi baştan sona gezerek MMR'si istenen oyuncuyu bul (O(n))
        return -1;
    }
}
