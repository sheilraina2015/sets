abstract class Player implements Comparable<Player> {
    int score;

    public Player(int score) {
        this.score = score;
    }

    public int compare(Player other) {
        return this.score - other.score;
    }
}
