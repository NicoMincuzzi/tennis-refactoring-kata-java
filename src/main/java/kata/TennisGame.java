package kata;

public class TennisGame {

    private int m_score1 = 0;
    private int m_score2 = 0;
    private String player1Name;
    private String player2Name;

    public TennisGame(String player1Name, String player2Name) {
        this.player1Name = player1Name;
        this.player2Name = player2Name;
    }

    public void wonPoint(String playerName) {
        if (playerName == "player1") {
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
        return formatScoreBy(m_score1)
                .concat("-")
                .concat(formatScoreBy(m_score2));
    }

    private static String formatScoreBy(int tempScore) {
        switch (tempScore) {
            case 0:
                return "Love";
            case 1:
                return "Fifteen";
            case 2:
                return "Thirty";
            case 3:
                return "Forty";
        }
        return "";
    }
}
