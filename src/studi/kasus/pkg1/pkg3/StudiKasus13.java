/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studi.kasus.pkg1.pkg3;

import java.util.Scanner;

/**
 *punya nino fajri
 * @author ninof
 */
public class StudiKasus13 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama barang 1: ");
        String Barang1 = input.nextLine();
        System.out.print("Masukkan jumlah barang: ");
        int Jumlah1 = input.nextInt();
        System.out.print("Masukkan harga barang : ");
        int Harga1 = input.nextInt(); 
        input.nextLine();
        System.out.print("Masukkan nama barang 2: ");
        String Barang2 = input.nextLine();
        System.out.print("Masukkan jumlah barang: ");
        int Jumlah2 = input.nextInt();
        System.out.print("Masukkan harga barang : ");
        int Harga2 = input.nextInt();
        input.nextLine();
       
        int dis ;
       
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.printf("%23s\n", "FILKOM-MART");
        System.out.printf("%26s\n", "JL VETERAN MALANG");
        System.out.printf("%26s\n", "Telp: 0341-577911");
        System.out.print("21 September 2025");
        System.out.printf("%16s\n", "15.55");
        System.out.printf("Receipt Number :%17s\n","127988");
        System.out.printf("Order ID       :%17s\n","FM003");
        System.out.printf("Collected by   :%-13s"," ");
        //nama maksimal 4 huruf jika ingin rapi
        String Kasir = input.nextLine();
        System.out.printf("%33s\n", "=================================");
        System.out.println(Barang1);
        System.out.print(Jumlah1+ "x");
        System.out.printf("%11d", Harga1);
        int sub1 = Jumlah1*Harga1;
        System.out.printf("%20d\n", sub1);
        System.out.println(Barang2);
        System.out.print(Jumlah2+ "x");
        System.out.printf("%11d", Harga2);
        int sub2 = Jumlah2*Harga2;
        System.out.printf("%20d\n", sub2);
        System.out.printf("%33s\n", "=================================");
        System.out.print("Subtotal");
        System.out.printf("%17s", "Rp.");
        int Subtotal = sub1 + sub2;
        if (Subtotal >= 500000) {
            int disc = 20;
            dis = Subtotal*20/100;
            System.out.printf("%8d\n", Subtotal);
            System.out.println("Diskon");
            System.out.print(disc +"%");
            System.out.printf("%22s", "-Rp.");
            System.out.printf("%8d\n", dis);
        } else if (Subtotal >= 100000) {
            int disc = 10;
            dis = Subtotal*10/100;
            System.out.printf("%8d\n", Subtotal);
            System.out.println("Diskon");
            System.out.print(disc +"%");
            System.out.printf("%22s", "-Rp.");
            System.out.printf("%8d\n", dis);
        } else if (Subtotal >= 50000) {
            int disc = 5;
            dis = Subtotal*5/100;
            System.out.printf("%8d\n", Subtotal);
            System.out.println("Diskon");
            System.out.print(disc +"%");
            System.out.printf("%23s", "-Rp.");
            System.out.printf("%8d\n", dis);
        } else {
            int disc = 0;
            dis = Subtotal*0;
            System.out.printf("%8d\n", Subtotal);
            System.out.println("Diskon");
            System.out.print(disc +"%");
            System.out.printf("%23s", "-Rp.");
            System.out.printf("%8d\n", dis);
        }
        System.out.printf("%33s\n", "=================================");
        System.out.print("Total");
        System.out.printf("%20s", "Rp.");
        int Total = Subtotal - dis;
        System.out.printf("%8d\n", Total);
        System.out.print("Bayar");
        System.out.printf("%22s", "Rp.  ");
        int bayar = input.nextInt();
        System.out.printf("%33s\n", "=================================");
        System.out.print("Kembali");
        System.out.printf("%18s", "Rp.");
        int kembali = bayar - Total;
        System.out.printf("%8d\n", kembali);
        System.out.printf("%33s\n", "=================================");
        System.out.printf("%33s\n", "Terima Kasih Telah Berbelanja di");
        System.out.printf("%23s\n", "FILKOM-MART");
        input.close();
    }
    
}
