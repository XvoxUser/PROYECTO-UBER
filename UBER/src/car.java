public class car {
    Integer id;
    String License;
    Account driver;
    Integer passenger;

    public car(String license, Account driver) {
        this.License = license;
        this.driver = driver;
    }
    public car (int id, String tmt184c) {
    }

    public void printDataCar(){
        System.out.println("license" + License + "name driver" + driver.name + "passenger" + passenger);
    }
}




