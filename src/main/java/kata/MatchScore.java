package kata;

public class MatchScore {
    private final Player player1;
    private final Player player2;

    public MatchScore(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    public void increaseScoreOf(String playerName) {
        Player player = this.player1.equals(new Player(playerName))
                ? player1
                : player2;

        player.increaseScore();
    }

    public String getCurrentScore() {
        if (player1.getScore() == player2.getScore()) {
            return calculteTie();
        }
        if (player1.getScore() >= 4 || player2.getScore() >= 4) {
            return calculateAdvantage();
        }
        return calculateScore();
    }

    private String calculateScore() {
        String score = "";
        int tempScore;
        for (int i = 1; i < 3; i++) {
            if (i == 1) tempScore = player1.getScore();
            else {
                score += "-";
                tempScore = player2.getScore();
            }
            switch (tempScore) {
                case 0:
                    score += "Love";
                    break;
                case 1:
                    score += "Fifteen";
                    break;
                case 2:
                    score += "Thirty";
                    break;
                case 3:
                    score += "Forty";
                    break;
            }
        }
        return score;
    }

    private String calculateAdvantage() {
        String score;
        int minusResult = player1.getScore() - player2.getScore();
        if (minusResult == 1) score = "Advantage player1";
        else if (minusResult == -1) score = "Advantage player2";
        else if (minusResult >= 2) score = "Win for player1";
        else score = "Win for player2";
        return score;
    }

    private String calculteTie() {
        String score;
        switch (player1.getScore()) {
            case 0:
                score = "Love-All";
                break;
            case 1:
                score = "Fifteen-All";
                break;
            case 2:
                score = "Thirty-All";
                break;
            default:
                score = "Deuce";
                break;

        }
        return score;
    }

}
