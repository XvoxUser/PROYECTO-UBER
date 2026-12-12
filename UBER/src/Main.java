import java.util.Map;

public class Main {
    public static void main(String[] args) {
        //car car= new car ( "AMQ123", new Account( "Julio",  "AND123") );
        //car.passenger=4;
        //car.printDataCar();

        UberX uberX = new UberX("AMQ123", new Account("Messi", "AND123"), "Ford", "Raptor");
        uberX.passenger = 4;
        uberX.printDataCar();
        UberPool uberPool = new UberPool("JDT123", new Account("Cristiano Ronaldo", "CR7"), "crevrolet", "DENALI");
        uberX.passenger = 4;
        uberX.printDataCar();

        Map<String, Map<String, Integer>> typeCarAccepted = Map.of(
                "Audi", Map.of("A6", 2018),
                "BMW", Map.of("Serie 3", 2020)
                );
    }
}

