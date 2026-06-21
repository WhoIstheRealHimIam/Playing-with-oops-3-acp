class Level{
    private boolean goal;
    private int points;

    public Level(boolean g, int p)
    {
        goal = g;
        points = p;
    }
    public boolean goalReached()
    {
        return goal;
    }
    public int getPoints()
    {
        return points;
    }
}

public class Game{
    private Level levelOne;
    private Level levelTwo;
    private Level levelThree;

    public Game()
    {
        levelOne = new Level(true, 10);
        levelTwo = new Level(true, 20);
        levelThree = new Level(true, 30);
    }

    public boolean isBonus()
    {
        return true;
    }

    public void play()
    {
        
        System.out.println("Game playing....");
    }

    public int getScore()
    {
        int score = 0;

        if (levelOne.goalReached())
        {
            score += levelOne.getPoints();

            if (levelTwo.goalReached())
            {
                score += levelTwo.getPoints();

                if (levelThree.goalReached())
                {
                    score += levelThree.getPoints();
                }
            }
        }

        if (isBonus())
        {
            score *= 3;
        }

        return score;
    }

    public int playManyTimes(int num)
    {
        int highest = 0;

        for (int i = 0; i < num; i++)
        {
            play();

            int score = getScore();

            if (score > highest)
            {
                highest = score;
            }
        }

        return highest;
    }

    public static void main(String[] args)
    {
        Game g = new Game();

        System.out.println("Score: " + g.getScore());
        System.out.println("You played 2 times. Highest is");
        System.out.println("Highest Score:" + g.playManyTimes(2));
    }
}