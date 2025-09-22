/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPraktikum5;

/**
 *
 * @author SYSTEM SSSD SATA
 */
public class Main {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        kucing.nama = "Lucy";
        kucing.jenis = "Persia";

        Anjing anjing = new Anjing();
        anjing.nama = "Onel";
        anjing.jenis = "Samoyed";

        System.out.println("=== Data Kucing ===");
        kucing.tampilkanInfo();

        System.out.println("\n=== Data Anjing ===");
        anjing.tampilkanInfo();
    }
}