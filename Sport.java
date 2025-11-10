class Sport {
    String sportName;
    String location;

    // Constructor untuk class Sport
    Sport(String sportName, String location) {
        this.sportName = sportName;
        this.location = location;
    }

    void printInfo() {
        System.out.println("Sport Name: " + sportName);
        System.out.println("Location: " + location);
    }
}

// SubClass 1
class Player extends Sport {
    String playerName;
    String team;

    // Constructor untuk class Player
    Player(String sportName, String location, String playerName, String team) {
        super(sportName, location);
        this.playerName = playerName;
        this.team = team;
    }

    void showPlayer() {
        printInfo();
        System.out.println("Player Name: " + playerName);
        System.out.println("Team: " + team);
    }
}

// SubClass 2
class Coach extends Sport {
    String coachName;
    int experience;

    // Constructor untuk class Coach
    Coach(String sportName, String location, String coachName, int experience) {
        super(sportName, location);
        this.coachName = coachName;
        this.experience = experience;
    }

    void showCoach() {
        printInfo();
        System.out.println("Coach Name: " + coachName);
        System.out.println("Experience: " + experience + " years");
    }
}

// Subclass 3 (turunan dari Player)
class FootballPlayer extends Player {
    String position;
    int goals;

    // Constructor untuk class FootballPlayer
    FootballPlayer(String sportName, String location, String playerName, String team, String position, int goals) {
        super(sportName, location, playerName, team);
        this.position = position;
        this.goals = goals;
    }

    void showFootballStats() {
        showPlayer();
        System.out.println("Position: " + position);
        System.out.println("Goals: " + goals);
    }
}
