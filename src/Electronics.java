public class Electronics {
    private String brand;
    private double price;

    public Electronics() {
    }

    public Electronics(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getInfo() {
        return "Electronics{brend='" + brand + "', narx=" + price + "}";
    }

    public void printInfo() {
        System.out.println(getInfo());
    }
}
