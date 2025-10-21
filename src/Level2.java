public class Level2 extends Level {
    public Level2() {
        super();
        super.setCSVFile("res/level2.csv");
        super.setClearScore(400);
        readCsv();
    }
}
