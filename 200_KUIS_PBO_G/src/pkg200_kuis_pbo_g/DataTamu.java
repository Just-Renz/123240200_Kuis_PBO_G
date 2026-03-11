/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg200_kuis_pbo_g;

/**
 *
 * @author Lab Informatika
 */
public class DataTamu {
    private int nik;
    private String nama;
    private int nomorTelp;
    
    public DataTamu(int nik, String nama, int nomorTelp){
        this.nik = nik;
        this.nama = nama;
        this.nomorTelp = nomorTelp;
    }
    
    public String GetDetailTamu(){
        return nik + " " + nama + " " + nomorTelp + " ";
    }
}
