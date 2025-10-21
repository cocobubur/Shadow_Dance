public class Level1 extends Level {
    public Level1() {
        super();
        super.setCSVFile("res/level1.csv");
        super.setClearScore(150);
        readCsv();
    }
}
