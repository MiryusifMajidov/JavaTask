public class CarWithEngine{
    Engine engine;

    CarWithEngine(Engine engine) {
        this.engine = engine;
    }

    void startCar() {
        engine.startEngine();
        System.out.println("Car is moving...");
    }
}
