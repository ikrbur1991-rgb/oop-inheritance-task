public class PC extends Computers {
    private boolean hasMonitor;

    public PC() {
    }

    public PC(String brand, double price, String processor, int ramGb, boolean hasMonitor) {
        super(brand, price, processor, ramGb);
        this.hasMonitor = hasMonitor;
    }

    public boolean isHasMonitor() {
        return hasMonitor;
    }

    public void setHasMonitor(boolean hasMonitor) {
        this.hasMonitor = hasMonitor;
    }

    @Override
    public String getInfo() {
        return "PC{brend='" + getBrand() + "', narx=" + getPrice() +
                ", protsessor='" + getProcessor() + "', RAM=" + getRamGb() +
                "GB, monitorBor=" + (hasMonitor ? "Ha" : "Yo'q") + "}";
    }
}
