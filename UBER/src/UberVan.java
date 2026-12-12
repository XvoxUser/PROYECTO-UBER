import java.util.Map;
import java.util.ArrayList;

public class UberVan  extends car{
    Map<String, Map<String, Integer>> typeCarAccepted;
    ArrayList<String> seatsMaterial;

    public UberVan(String License, Account driver,
                     Map<String, Map<String, Integer>> typeCarAccepted,
                     ArrayList<String> seatsMaterial){
        super(License, driver);
        this.typeCarAccepted = typeCarAccepted;
        this.seatsMaterial = seatsMaterial;
    }
}
