public class Main {
    public static void main(String[] args) {
        // Apple
        IPhoneFactory appleFactory = new AppleFactory();
        IPhone applePhone = appleFactory.createPhone();
        ICharger appleCharger = appleFactory.createCharger();

        applePhone.assemble();
        appleCharger.charge();

        System.out.println();

        // Samsung
        IPhoneFactory samsungFactory = new SamsungFactory();
        IPhone samsungPhone = samsungFactory.createPhone();
        ICharger samsungCharger = samsungFactory.createCharger();

        samsungPhone.assemble();
        samsungCharger.charge();
    }
}
