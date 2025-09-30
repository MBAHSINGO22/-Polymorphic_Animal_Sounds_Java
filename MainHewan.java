package Modul_9;

class MainHewan {
    public static void main(String[] args) {
        Hewan kewan = new Anjing();
        kewan.suara();
        kewan = new Kucing();
        kewan.suara();
        kewan = new Bebek();
        kewan.suara();
        kewan = new Harimau();
        kewan.suara();
    }
}
