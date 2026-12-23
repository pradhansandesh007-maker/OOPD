package week_3;


public class Competitor {

    private int id;
    private String name;

    public Competitor(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public double getOverallScore() {
        return 0;
    }

    public String getFullDetails() {

        return "ID: " + id +
               ", Name: " + name +
               ", Score: " + getOverallScore();
    }
}
