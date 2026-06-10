public class Light extends Device {
    public Light(String deviceName) { super(deviceName); }

    @Override
    public void turnOn() {
        setStatus(true);
        System.out.println("Light [" + getDeviceName() + "] is ON");
    }

    @Override
    public void turnOff() {
        setStatus(false);
        System.out.println("Light [" + getDeviceName() + "] is OFF");
    }
}
