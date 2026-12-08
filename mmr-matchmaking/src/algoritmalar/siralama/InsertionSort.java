package algoritmalar.siralama;

import algoritmalar.AbstractAlgoritma;
import model.Player;

public class InsertionSort extends AbstractAlgoritma implements SiralamaAlgoritmasi {

    public InsertionSort() {
        super("Insertion Sort");
    }

    @Override
    public void sirala(Player[] oyuncular) {
        // TODO: Oyuncuları ekleme yöntemiyle MMR'ye göre sırala (O(n^2))
    }
}
