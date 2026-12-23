package week_3;


public class BeginnerCompetitor extends XXXCompetitor {

    public BeginnerCompetitor(int id, Name name,
                              String country, double[] scores) {

        super(id, name, "Beginner", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 0.9;
    }
}
