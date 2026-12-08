package model;

public class Lobby {
    private Team takim1;
    private Team takim2;

    public Lobby(Team takim1, Team takim2) {
        this.takim1 = takim1;
        this.takim2 = takim2;
    }

    public Team getTakim1() {
        return takim1;
    }

    public Team getTakim2() {
        return takim2;
    }

    public int getMmrFarki() {
        // TODO: İki takım arasındaki MMR farkını hesapla
        return 0;
    }
}
