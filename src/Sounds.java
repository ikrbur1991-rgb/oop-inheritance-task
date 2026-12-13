public class Sounds extends Electronics {
    private int powerWatts;

    public Sounds() {
    }

    public Sounds(String brand, double price, int powerWatts) {
        super(brand, price);
        this.powerWatts = powerWatts;
    }

    public int getPowerWatts() {
        return powerWatts;
    }

    public void setPowerWatts(int powerWatts) {
        this.powerWatts = powerWatts;
    }

    @Override
    public String getInfo() {
        return "Sounds{brend='" + getBrand() + "', narx=" + getPrice() +
                ", quvvat=" + powerWatts + "W}";
    }
}
