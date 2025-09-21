public class SamsungFactory implements IPhoneFactory {
    @Override
    public IPhone createPhone() {
        return new SamsungPhone();
    }

    @Override
    public ICharger createCharger() {
        return new SamsungCharger();
    }
}
