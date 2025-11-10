public class SportTest {
    public static void main(String[] args) {
        FootballPlayer f1 = new FootballPlayer("Football", "Bali", "Rafael", "Dewa United", "Striker", 35);
        f1.showFootballStats();

        System.out.println("\n---\n");

        Coach c1 = new Coach("Football", "Jakarta", "Ridho", 10);
        c1.showCoach();
    }
}
