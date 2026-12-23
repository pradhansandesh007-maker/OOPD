package week_3;


public class AdvancedCompetitor extends XXXCompetitor {

    public AdvancedCompetitor(int id, Name name,
                              String country, double[] scores) {

        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.1;
    }

    public void extraTraining() {
        System.out.println("Advanced competitor is doing extra training.");
    }
}
