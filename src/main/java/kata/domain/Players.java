package kata.domain;

import kata.infrastructure.AdvantageFormatter;
import kata.infrastructure.TieFormatter;
import kata.infrastructure.WinFormatter;

import java.util.List;

public class Players {
    private final List<Player> playerList;

    public Players(List<Player> players) {
        this.playerList = players;
    }

    public void assignPointToPlayer(Player player) {
        if (this.playerList.get(0).equals(player)) {
            this.playerList.get(0).point();
            return;
        }
        this.playerList.get(1).point();
    }

    public boolean areTie() {
        return playerList.get(0).isTieThan(playerList.get(1));
    }

    public String showTieResult() {
        return playerList.get(0).tieResult(new TieFormatter());
    }

    public boolean areAdvantage() {
        return playerList.get(0).isAdvantage() || playerList.get(1).isAdvantage();
    }

    public String[] formatPlayersScore() {
        return new String[]{ playerList.get(0).formattedScore(), playerList.get(1).formattedScore()};
    }

    public boolean advantageIsPlusOne() {
        return scoreDifference() == 1;
    }

    public boolean advantageIsMinusOne() {
        return scoreDifference() == -1;
    }

    public boolean advantageIsMoreOne() {
        return scoreDifference() >= 2;
    }

    public String advantageResultWhenPlusOne() {
        return playerList.get(0).advantageResult(new AdvantageFormatter());
    }

    public String advantageResultWhenMinusOne() {
        return playerList.get(1).advantageResult(new AdvantageFormatter());
    }

    public String advantageResultWhenMoreOne() {
        return playerList.get(0).winResult(new WinFormatter());
    }

    public String advantageResultWhenLessMinusOne() {
        return playerList.get(1).winResult(new WinFormatter());
    }

    private int scoreDifference() {
        return playerList.get(0).scoreDifferenceThan(playerList.get(1));
    }
}
