public class Laptop extends Computers {
    private double screenSize;

    public Laptop() {
    }

    public Laptop(String brand, double price, String processor, int ramGb, double screenSize) {
        super(brand, price, processor, ramGb);
        this.screenSize = screenSize;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = screenSize;
    }

    @Override
    public String getInfo() {
        return "Laptop{brend='" + getBrand() + "', narx=" + getPrice() +
                ", protsessor='" + getProcessor() + "', RAM=" + getRamGb() +
                "GB, ekran=" + screenSize + " dyuym}";
    }
}
