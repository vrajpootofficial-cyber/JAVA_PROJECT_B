public class Fan extends Device {
    private int speedLevel;

    public Fan(String deviceName) {
        super(deviceName);
        this.speedLevel = 0;
    }

    @Override
    public void turnOn() {
        setStatus(true);
        this.speedLevel = 2;
        System.out.println("Fan [" + getDeviceName() + "] is ON at speed " + speedLevel);
    }

    @Override
    public void turnOff() {
        setStatus(false);
        this.speedLevel = 0;
        System.out.println("Fan [" + getDeviceName() + "] is OFF");
    }

    public void setSpeed(int speed) {
        if (!getStatus()) { System.out.println("Turn on " + getDeviceName() + " first."); return; }
        if (speed < 1 || speed > 3) { System.out.println("Speed must be 1, 2, or 3."); return; }
        this.speedLevel = speed;
        System.out.println("Fan [" + getDeviceName() + "] speed set to " + speed);
    }
}
