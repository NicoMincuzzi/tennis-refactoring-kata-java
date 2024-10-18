package kata;

import kata.domain.Player;
import kata.domain.Score;

import static kata.domain.Player.newPlayer;
import static kata.domain.Score.ScoreValue.formattedScore;

public class TennisGame {

    private int m_score1 = 0;
    private int m_score2 = 0;
    private Player player1;
    private Player player2;

    public TennisGame(String player1Name, String player2Name) {
        this.player1 = new Player(player1Name, new Score(0));
        this.player2 = new Player(player2Name, new Score(0));
    }

    public void wonPoint(String playerName) {
        if (this.player1.equals(newPlayer(playerName))) {
            m_score1 += 1;
            return;
        }
        m_score2 += 1;
    }

    public String getScore() {
        if (m_score1 == m_score2) {
            return tieResult();
        }

        if (m_score1 >= 4 || m_score2 >= 4) {
            return advantageResult();
        }

        return defautResult();
    }

    private String tieResult() {
        switch (m_score1) {
            case 0:
                return "Love-All";
            case 1:
                return "Fifteen-All";
            case 2:
                return "Thirty-All";
            default:
                return "Deuce";
        }
    }

    private String advantageResult() {
        int minusResult = m_score1 - m_score2;

        if (minusResult == 1) {
            return "Advantage player1";
        }
        if (minusResult == -1) {
            return "Advantage player2";
        }
        if (minusResult >= 2) {
            return "Win for player1";
        }

        return "Win for player2";
    }

    private String defautResult() {
        return formattedScore(m_score1)
                .concat("-")
                .concat(formattedScore(m_score2));
    }

}
