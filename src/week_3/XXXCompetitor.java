package week_3;


public class XXXCompetitor {

    private final int competitorID;
    private Name name;
    private String level;
    private String country;
    private double[] scores;

    public XXXCompetitor(int competitorID, Name name,
                         String level, String country,
                         double[] scores) {

        if (competitorID < 0) {
            throw new IllegalArgumentException("Invalid ID");
        }

        this.competitorID = competitorID;
        setName(name);
        setLevel(level);
        setCountry(country);
        setScores(scores);
    }

    // Getters

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public double[] getScores() {
        return scores.clone();
    }

    // Setters

    public void setName(Name name) {
        this.name = name;
    }

    public void setLevel(String level) {

        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {

            this.level = level;

        } else {
            throw new IllegalArgumentException("Invalid level");
        }
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setScores(double[] scores) {
        this.scores = scores.clone();
    }

    // Overall score
    public double getOverallScore() {
        return getOverallScore(scores);
    }

    // Simple average
    public double getOverallScore(double[] marks) {

        double total = 0;

        for (double mark : marks) {
            total += mark;
        }

        return total / marks.length;
    }

    // Weighted average
    public double getOverallScore(double[] marks,
                                  double[] weights) {

        double total = 0;
        double totalWeight = 0;

        for (int i = 0; i < marks.length; i++) {
            total += marks[i] * weights[i];
            totalWeight += weights[i];
        }

        return total / totalWeight;
    }

    public String getFullDetails() {

        return "ID: " + competitorID +
               "\nName: " + name +
               "\nLevel: " + level +
               "\nCountry: " + country +
               "\nScore: " + getOverallScore();
    }
}
