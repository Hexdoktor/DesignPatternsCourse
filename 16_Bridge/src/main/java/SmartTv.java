public class SmartTV implements Device {

    private boolean enabled;
    private int volume;
    private int channel;

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public void enable() {
        enabled = true;
    }

    @Override
    public void disable() {
        enabled = false;
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public int getChannel() {
        return channel;
    }

    @Override
    public void setChannel(int channel) {
        this.channel = channel;
    }

    @Override
    public void printStatus() {

        System.out.println("Smart TV Status");
        System.out.println("Power: " +
                (enabled ? "ON" : "OFF"));
        System.out.println("Volume: " + volume);
        System.out.println("Channel: " + channel);
    }

    public void browseInternet() {

        if (enabled) {

            System.out.println(
                    "Opening web browser..."
            );

        } else {

            System.out.println(
                    "Turn on the SmartTV first."
            );
        }
    }
}
