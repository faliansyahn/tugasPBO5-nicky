/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas;

/**
 *
 * @author nfali
 */
public class SegitigaPythagoras {
    public static void main(String[] args) {
        double a = 6, b = 8;
        double c = Math.sqrt((a * a) + (b * b));
        double keliling = a + b + c;

        System.out.println("Sisi miring (c) = " + c);
        System.out.println("Keliling Segitiga = " + keliling);
    }
}
