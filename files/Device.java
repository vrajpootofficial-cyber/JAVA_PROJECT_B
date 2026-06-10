public class Device {
    private String deviceName;
    private boolean status;

    public Device(String deviceName) {
        this.deviceName = deviceName;
        this.status = false;
    }

    public String getDeviceName() { return deviceName; }
    public boolean getStatus() { return status; }
    protected void setStatus(boolean status) { this.status = status; }

    public void turnOn() {
        this.status = true;
        System.out.println(deviceName + " is ON");
    }

    public void turnOff() {
        this.status = false;
        System.out.println(deviceName + " is OFF");
    }

    public void displayStatus() {
        System.out.println("  " + deviceName + " --> " + (status ? "ON" : "OFF"));
    }
}
