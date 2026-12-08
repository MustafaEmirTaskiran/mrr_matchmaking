package algoritmalar.eslestirme;

import model.Lobby;
import model.Player;

public interface TakimDengeleyici {
    Lobby dengele(Player[] onOyuncu);
}
