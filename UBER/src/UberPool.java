public class UberPool extends  car{
    String brand;
    String model;
    public UberPool(String License, Account driver, String brand, String model){
        super(License, driver);
        this.brand=brand;
        this.model =model;
    }
}
