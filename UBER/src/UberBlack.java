import java.util.Map;
import java.util.ArrayList;

public class UberBlack  extends car{
    Map<String, Map<String, Integer>> typeCarAccepted;
    ArrayList<String> seatsMaterial;

    public UberBlack(String License, Account driver,
                     Map<String, Map<String, Integer>> typeCarAccepted,
                     ArrayList<String> seatsMaterial){
        super(License, driver);
        this.typeCarAccepted = typeCarAccepted;
        this.seatsMaterial = seatsMaterial;
    }
}
