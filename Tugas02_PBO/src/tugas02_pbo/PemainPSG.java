public class PemainPSG {

    String nama;
    int nomorPunggung;
    String posisi;

    public PemainPSG() {
        nama = "Vitinha";
        nomorPunggung = 17;
        posisi = "Gelandang";
    }

    public PemainPSG(String nama, int nomorPunggung, String posisi) {
        this.nama = nama;
        this.nomorPunggung = nomorPunggung;
        this.posisi = posisi;
    }

    public void tampilData() {
        System.out.println("Nama Pemain     : " + nama);
        System.out.println("Nomor Punggung  : " + nomorPunggung);
        System.out.println("Posisi          : " + posisi);
    }

    public String statusPemain() {
        if(posisi.equalsIgnoreCase("Penyerang")) {
            return "Pemain Utama";
        } else {
            return "Pemain Utama";
        }
    }
}