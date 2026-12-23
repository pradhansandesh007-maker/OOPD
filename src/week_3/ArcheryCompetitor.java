package week_3;


public class ArcheryCompetitor extends Competitor {

    public ArcheryCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 85;
    }

    public void shootArrow() {
        System.out.println("Shooting an arrow.");
    }
}
