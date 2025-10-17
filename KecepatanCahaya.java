/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author nfali
 */
public class KecepatanCahaya {
    public static void main(String[] args) {
        double kecepatanCahaya = 300000; 
        double jarakBulan = 384400; 
        double jarakMatahari = 152.1e6; 

        double waktuKeBulan = jarakBulan / kecepatanCahaya;
        double waktuKeMatahari = jarakMatahari / kecepatanCahaya;

        System.out.println("Waktu ke Bulan = " + waktuKeBulan + " detik");
        System.out.println("Waktu ke Matahari = " + waktuKeMatahari + " detik");
    }
}
    

