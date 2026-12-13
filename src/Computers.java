public class Computers extends Electronics {
    private String processor;
    private int ramGb;

    public Computers() {
    }

    public Computers(String brand, double price, String processor, int ramGb) {
        super(brand, price);
        this.processor = processor;
        this.ramGb = ramGb;
    }

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public int getRamGb() {
        return ramGb;
    }

    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    @Override
    public String getInfo() {
        return "Computers{brend='" + getBrand() + "', narx=" + getPrice() +
                ", protsessor='" + processor + "', RAM=" + ramGb + "GB}";
    }
}
