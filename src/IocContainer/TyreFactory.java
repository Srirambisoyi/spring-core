package IocContainer;

public class TyreFactory {
    public Tyre getTyre(String tyreType) {
        if (tyreType.equalsIgnoreCase("CEAT")) {
            return new CeatTyre();
        }
        if (tyreType.equalsIgnoreCase("MRF")) {
            return new MrfTyre();
        }
        // Additional tyre types can be added here
        return null;
    }
}
