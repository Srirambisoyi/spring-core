package IocContainer;

public class EngineFactory {
    public  Engine getEngine(String type) {
        if (type.equalsIgnoreCase("disel")) {
            return new DiselEngine();
        } else if (type.equalsIgnoreCase("petrol")) {
            return new PetrolEngine();

        }
        return null;
    }
}
