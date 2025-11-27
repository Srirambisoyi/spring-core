package IocContainer;

public class Vehicle {
    public static void main(String[] args) {
        Vehicle vehicle=new Vehicle();
//        vehicle.createFortuner();
        vehicle.createInnova();
    }
    public void createFortuner() {
//        DiselEngine engine = new DiselEngine();
//        MrfTyre tyre = new MrfTyre();
        PetrolEngine engine = new PetrolEngine();
        CeatTyre tyre = new CeatTyre();
        engine.start();
        tyre.rotate();
        System.out.println("Fortuner vehicle created");
    }
    public void createInnova() {
       EngineFactory engineFactory=new EngineFactory();
         TyreFactory tyreFactory=new TyreFactory();
            Engine engine= engineFactory.getEngine("petrol");
            Tyre tyre= tyreFactory.getTyre("ceat");
        engine.start();
        tyre.rotate();
        System.out.println("Innova vehicle created");
    }
}
