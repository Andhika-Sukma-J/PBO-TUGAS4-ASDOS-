public class Main {
    public static void main(String[] args){
        BangungRuang kubus = new Kubus(4); 
        BangungRuang balok = new Balok(5, 3, 2); 

        System.out.println("Kubus:");
        System.out.println("Volume Kubus: " + kubus.hitungVolume());
        System.out.println("Luas Permukaan Kubus: " + kubus.hitungLuasPermukaan());

        // Menghitung dan menampilkan hasil untuk Balok
        System.out.println("\nBalok:");
        System.out.println("Volume Balok: " + balok.hitungVolume());
        System.out.println("Luas Permukaan Balok: " + balok.hitungLuasPermukaan());
    }
}

    