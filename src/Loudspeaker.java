public class Loudspeaker extends Sounds {
    private int channels;

    public Loudspeaker() {
    }

    public Loudspeaker(String brand, double price, int powerWatts, int channels) {
        super(brand, price, powerWatts);
        this.channels = channels;
    }

    public int getChannels() {
        return channels;
    }

    public void setChannels(int channels) {
        this.channels = channels;
    }

    @Override
    public String getInfo() {
        return "Loudspeaker{brend='" + getBrand() + "', narx=" + getPrice() +
                ", quvvat=" + getPowerWatts() + "W, kanallar=" + channels + "}";
    }
}
