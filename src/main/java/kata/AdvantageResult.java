package kata;

import kata.domain.Player;
import kata.infrastructure.AdvantageFormatter;
import kata.infrastructure.WinFormatter;

public class AdvantageResult implements Result{
    private final Player player1;
    private final Player player2;

    public AdvantageResult(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
    }

    @Override
    public boolean canApply() {
        return player1.isAdvantage() || player2.isAdvantage();
    }

    @Override
    public String execute() {
        int minusResult = player1.scoreDifferenceThan(player2);

        if (minusResult == 1) {
            return player1.advantageResult(new AdvantageFormatter());
        }

        if (minusResult == -1) {
            return player2.advantageResult(new AdvantageFormatter());
        }

        if (minusResult >= 2) {
            return player1.winResult(new WinFormatter());
        }

        return player2.winResult(new WinFormatter());
    }
}
