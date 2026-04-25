public class MainHub {
    public static void main(String[] args) {
        // Upcasting: SmartLamp disimpan dalam wadah SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.1");

        // Memanggil method turnOn
        device.turnOn();

        // Downcasting: Mengembalikan wadah SmartDevice ke tipe asal SmartLamp
        // agar method connectWifi() bisa diakses
        ((SmartLamp) device).connectWifi();
    }
}