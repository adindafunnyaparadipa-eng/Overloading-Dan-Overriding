/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package minggu.pkg9;

/**
 *
 * @author ASUZ
 */
public class Calculator {
 // Method overload 1: 2 integer
    public int hitung(int a, int b) {
        return a + b;
    }

    // Method overload 2: 3 integer
    public int hitung(int a, int b, int c) {
        return a + b + c;
    }

    // Method overload 3: 2 double
    public double hitung(double a, double b) {
        return a * b;
    }

    // Method overload 4: String + integer
    public String hitung(String teks, int kali) {
        return teks.repeat(kali);
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.hitung(5, 10));        // 15
        System.out.println(calc.hitung(5, 10, 2));    // 17
        System.out.println(calc.hitung(3.5, 2.0));    // 7.0
        System.out.println(calc.hitung("Halo ", 3));   // Halo Halo Halo 
    }
}
  