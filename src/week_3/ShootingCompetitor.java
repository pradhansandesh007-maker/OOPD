package week_3;


public class ShootingCompetitor extends Competitor {

    public ShootingCompetitor(int id, String name) {
        super(id, name);
    }

    @Override
    public double getOverallScore() {
        return 88;
    }

    public void takeShot() {
        System.out.println("Taking a shot.");
    }
}
