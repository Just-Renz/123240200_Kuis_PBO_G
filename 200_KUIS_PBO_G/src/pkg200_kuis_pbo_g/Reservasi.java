/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg200_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public abstract class Reservasi {
    private String kodeReservasi;
    private DataTamu dataTamu;
    protected double lamaMenginap;
    
    public Reservasi(String kodeReservasi, DataTamu dataTamu, double lamaMenginap) throws DataTidakValidException{
        if(lamaMenginap <= 0 ){
            throw new DataTidakValidException("Harga Tidak Boleh Kurang Dari 0");
        }
        
        if(!kodeReservasi.startsWith("HTL")){
            throw new DataTidakValidException("Kode Tiket Harus Diawalu HTL");
        }
        this.kodeReservasi = kodeReservasi;
        this.dataTamu = dataTamu;
        this.lamaMenginap = lamaMenginap;
    }
    public String getkodeReservasi(){
        return kodeReservasi;
    }
    
    public String GetDetailTamu(){
        return dataTamu.GetDetailTamu();
    }
    public abstract double hitungHarga();
    
}
