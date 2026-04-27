public class Main {

    public static void main(String[] args) {

        PemainPSG pemain1 = new PemainPSG();

        System.out.println("Data Pemain 1");
        pemain1.tampilData();
        System.out.println("Status          : " + pemain1.statusPemain());

        System.out.println("---------------------------------");

        PemainPSG pemain2 = new PemainPSG("Ousmane Dembele", 10, "Penyerang");

        System.out.println("Data Pemain 2");
        pemain2.tampilData();
        System.out.println("Status          : " + pemain2.statusPemain());
    }
}