public class Subwoofer extends Sounds {
    private int minFrequencyHz;

    public Subwoofer() {
    }

    public Subwoofer(String brand, double price, int powerWatts, int minFrequencyHz) {
        super(brand, price, powerWatts);
        this.minFrequencyHz = minFrequencyHz;
    }

    public int getMinFrequencyHz() {
        return minFrequencyHz;
    }

    public void setMinFrequencyHz(int minFrequencyHz) {
        this.minFrequencyHz = minFrequencyHz;
    }

    @Override
    public String getInfo() {
        return "Subwoofer{brend='" + getBrand() + "', narx=" + getPrice() +
                ", quvvat=" + getPowerWatts() + "W, minChastota=" + minFrequencyHz + "Hz}";
    }
}
