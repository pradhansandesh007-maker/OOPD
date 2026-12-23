package week_3;


import java.util.ArrayList;

public class Workshop3Demo {

    public static void main(String[] args) {

        // QUESTION 1 AND 2
        System.out.println("QUESTION 1 AND 2");

        XXXCompetitor c1 = new XXXCompetitor(
            101,
            new Name("Sandesh", "Pradhan"),
            "Beginner",
            "Nepal",
            new double[]{70, 80, 90}
        );

        System.out.println(c1.getFullDetails());

        c1.setCountry("India");

        System.out.println("Updated country: " +
                           c1.getCountry());

        try {
            c1.setLevel("Expert");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid level: " + e.getMessage());
        }


        // QUESTION 3
        System.out.println("\nQUESTION 3");

        Name n = new Name("Ram", "Sharma");

        System.out.println("Name: " + n);


        // QUESTION 4
        System.out.println("\nQUESTION 4");

        BeginnerCompetitor beginner =
            new BeginnerCompetitor(
                102, new Name("Hari", "Rai"),
                "Nepal", new double[]{70, 80, 90}
            );

        IntermediateCompetitor intermediate =
            new IntermediateCompetitor(
                103, new Name("Sita", "Gurung"),
                "Nepal", new double[]{70, 80, 90}
            );

        AdvancedCompetitor advanced =
            new AdvancedCompetitor(
                104, new Name("Nima", "Lama"),
                "Nepal", new double[]{70, 80, 90}
            );

        System.out.println(beginner.getOverallScore());
        System.out.println(intermediate.getOverallScore());
        System.out.println(advanced.getOverallScore());


        // QUESTION 5
        System.out.println("\nQUESTION 5");

        XXXCompetitor c = advanced;

        System.out.println("Polymorphism: " +
                           c.getOverallScore());

        double[] marks = {70, 80, 90};
        double[] weights = {1, 2, 3};

        System.out.println("Average: " +
                           c.getOverallScore(marks));

        System.out.println("Weighted average: " +
                           c.getOverallScore(marks, weights));


        // QUESTION 6
        System.out.println("\nQUESTION 6");

        System.out.println("Final ID: " +
                           c.getCompetitorID());

        // c.competitorID = 200;
        // Compilation error because competitorID is final and private.


        // QUESTION 7
        System.out.println("\nQUESTION 7");

        CompetitionRules rules = new CompetitionRules();

        rules.displayRules();


        // QUESTION 8
        System.out.println("\nQUESTION 8");

        XXXCompetitor upcast = advanced;

        System.out.println(upcast.getOverallScore());

        ((AdvancedCompetitor) upcast).extraTraining();


        // QUESTION 9
        System.out.println("\nQUESTION 9");

        Competitor archery =
            new ArcheryCompetitor(201, "Bikash");

        System.out.println(archery.getOverallScore());

        ((ArcheryCompetitor) archery).shootArrow();


        // QUESTION 10
        System.out.println("\nQUESTION 10");

        ArrayList<Competitor> list = new ArrayList<>();

        list.add(new ArcheryCompetitor(202, "Sita"));
        list.add(new EsportsCompetitor(203, "Aarav"));
        list.add(new ShootingCompetitor(204, "Rita"));

        for (Competitor competitor : list) {
            System.out.println(competitor.getFullDetails());
        }


        // QUESTION 11 AND 12
        System.out.println("\nQUESTION 11 AND 12");

        for (Competitor competitor : list) {

            if (competitor instanceof ArcheryCompetitor) {

                ((ArcheryCompetitor) competitor).shootArrow();

            } else if (competitor instanceof EsportsCompetitor) {

                ((EsportsCompetitor) competitor).playGame();

            } else if (competitor instanceof ShootingCompetitor) {

                ((ShootingCompetitor) competitor).takeShot();
            }
        }


        // QUESTION 13
        System.out.println("\nQUESTION 13");

        Competitor esports =
            new EsportsCompetitor(205, "Kiran");

        if (esports instanceof EsportsCompetitor) {

            EsportsCompetitor e =
                (EsportsCompetitor) esports;

            System.out.println("Game: " +
                               e.getGamePlayed());
        }


        // QUESTION 14
        System.out.println("\nQUESTION 14");

        Competitor archeryObject =
            new ArcheryCompetitor(206, "Manish");

        try {

            EsportsCompetitor wrongCast =
                (EsportsCompetitor) archeryObject;

            System.out.println(wrongCast.getGamePlayed());

        } catch (ClassCastException e) {

            System.out.println("Invalid downcasting caught!");
        }

        System.out.println("\nALL QUESTIONS COMPLETED!");
    }
}
