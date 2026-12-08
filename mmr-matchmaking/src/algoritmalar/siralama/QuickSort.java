package algoritmalar.siralama;

import algoritmalar.AbstractAlgoritma;
import model.Player;

public class QuickSort extends AbstractAlgoritma implements SiralamaAlgoritmasi {

    public QuickSort() {
        super("Quick Sort");
    }

    @Override
    public void sirala(Player[] oyuncular) {
        // TODO: Pivot seçip diziyi bölerek sırala (ortalama O(n log n))
    }
}
