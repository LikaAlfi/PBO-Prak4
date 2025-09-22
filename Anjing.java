/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPraktikum5;

/**
 *
 * @author SYSTEM SSSD SATA
 */
// Kelas Turunan Anjing
class Anjing extends Hewan {

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo(); // panggil method dari induk
        System.out.println("Suara: Whoof Whoof...");
    }
}
