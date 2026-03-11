/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg200_kuis_pbo_g;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner input = new Scanner(System.in);
        
        Reservasi[] daftarReservasi = new Reservasi[100];
            int jumlah = 0;
            String lanjut = "y";
            System.out.println("=== Hotel Zakaria Gokil ===");
            
            while(lanjut.equalsIgnoreCase("y")){
                try{
                    System.out.print("Kode Booking (Diawali HTL): ");
                    String kode = input.nextLine();
                    
                    System.out.print("NIK = ");
                    int nik = input.nextInt();
                    
                    System.out.print("Nama Lengkap = ");
                    String nama = input.nextLine();
                    
                    System.out.print("Nomor Telepon = ");
                    int nomorTelp = input.nextInt();
                    
                    System.out.print("Berapa Lama Anda Menginap? = ");
                    double lamaMenginap = input.nextDouble();
                    
                    System.out.print("Pilihan Kamar 1 = Standar, 2 = Deluxe, 3 = Suite : ");
                    int kamar = input.nextInt();
                    
                    DataTamu dataTamu = new DataTamu(nik, nama, nomorTelp);
                    
                    Reservasi reservasiKamar;
                    
                    if(kamar == 1){
                        reservasiKamar = new KamarStandar(kode, dataTamu, lamaMenginap);
                    }
                    else if(kamar == 2){
                        reservasiKamar = new KamarDeluxe(kode, dataTamu, lamaMenginap);
                    }
                    else if(kamar == 3){
                        reservasiKamar = new KamarSuite(kode, dataTamu, lamaMenginap);
                    }
                    else{
                        throw new DataTidakValidException("Jenis Kamar Tidak tersedia");
                    }
                    
                    daftarReservasi[jumlah] = reservasiKamar;
                    jumlah++;
                    
                    System.out.println("[sukses]Kamu Berhasil Reservasi Kamar!");                    
                } catch (Exception e){
                    System.out.println("[error] Data Tidak Valid. Gagal Reservasi");
                }
                System.out.println("\nPesan Kamar Lagi? (y/n)");
                lanjut = input.nextLine();
            }
            
            System.out.println(" =============================== ");
            System.out.println("          Data Reservasi         ");
            System.out.println(" =============================== ");
            
            for (int i = 0; i < jumlah; i++){
                System.out.println("Kode Reservasi " + daftarReservasi[i].getkodeReservasi());
                System.out.println("Data Tamu : " + daftarReservasi[i].GetDetailTamu());
                System.out.println("Total Harga : Rp " + daftarReservasi[i].hitungHarga());
                
                if(daftarReservasi[i] instanceof LayananEksklusif){
                LayananEksklusif layanan = (LayananEksklusif) daftarReservasi[i];
                    System.out.println("Fasilitas : " + layanan.getFasilitasTambahan());
                    System.out.println("---------------------------------------------------");
                    System.out.println("Sesi Reservasi Berakhir.");
                    input.close();
            }
            }
    }
    
}
