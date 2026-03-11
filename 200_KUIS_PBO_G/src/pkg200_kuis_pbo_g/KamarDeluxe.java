/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg200_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class KamarDeluxe extends Reservasi implements LayananEksklusif{
    public KamarDeluxe(String kodeReservasi, DataTamu dataTamu, double lamaMenginap) throws DataTidakValidException{
            super(kodeReservasi, dataTamu, lamaMenginap);
        }
    
    @Override
    public double hitungHarga(){
        return lamaMenginap * 700000;
    }
    
    public String getFasilitasTambahan(){
        return "Sarapan Prasmanan";
    }
}
