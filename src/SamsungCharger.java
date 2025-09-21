public class SamsungCharger implements ICharger {
    @Override
    public void charge() {
        System.out.println("Using 45W Samsung Super Fast Charger. Adaptive charging enabled.");
    }
}
