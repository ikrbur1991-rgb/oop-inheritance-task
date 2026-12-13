public class Main {
    public static void main(String[] args) {
        System.out.println("=== A SXEMA: Doctor -> Xirurg, Lor ===");
        Xirurg xirurg = new Xirurg("Alisher Karimov", 12, "Bosh jarroh", 145);
        Lor lor = new Lor("Madina Rustamova", 8, "Katta lor shifokori", "Quloq-burun");

        xirurg.printInfo();
        lor.printInfo();

        System.out.println();
        System.out.println("=== B SXEMA: Electronics -> Computers (PC, Laptop), Sounds (Subwoofer, Loudspeaker) ===");

        PC pc = new PC("Dell", 1250.0, "Intel Core i7", 16, true);
        Laptop laptop = new Laptop("Lenovo", 980.0, "AMD Ryzen 7", 16, 15.6);
        Subwoofer subwoofer = new Subwoofer("JBL", 320.0, 250, 35);
        Loudspeaker loudspeaker = new Loudspeaker("Sony", 460.0, 180, 2);

        pc.printInfo();
        laptop.printInfo();
        subwoofer.printInfo();
        loudspeaker.printInfo();
    }
}