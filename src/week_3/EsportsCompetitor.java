package week_3;


public class EsportsCompetitor extends Competitor {

    public EsportsCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 90;
    }

    public String getGamePlayed() {
        return "Valorant";
    }

    public void playGame() {
        System.out.println("Playing Valorant.");
    }
}
