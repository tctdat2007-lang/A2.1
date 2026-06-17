public class CarDriver {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota Corolla", 60, 30);

        myCar.fillTank();

        System.out.println(myCar.getTypeName() + ": gasoline level is " + myCar.getGasolineLevel());
        System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");

        myCar.accelerate();
        System.out.println(myCar.getTypeName() + ": speed is " + myCar.getSpeed() + " km/h");
    }
}