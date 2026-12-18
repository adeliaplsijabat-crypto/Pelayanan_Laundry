package com.laundry;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import com.laundry.controller.PesananController;
import com.laundry.dao.jdbc.*;
import com.laundry.model.Pesanan;
import com.laundry.service.PesananService;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PesananService pesananService = new PesananService(new PesananDaoJdbc(), new DetailPesananDaoJdbc());
        PesananController pesananController = new PesananController(pesananService);
        PelangganDaoJdbc pelangganDao = new PelangganDaoJdbc();
        LayananDaoJdbc layananDao = new LayananDaoJdbc();

        int pilih;
        do {
            System.out.println("\n=== SISTEM PELAYANAN LAUNDRY ===");
            System.out.println("1. Lihat Pelanggan");
            System.out.println("2. Lihat Layanan");
            System.out.println("3. Lihat Pesanan");
            System.out.println("4. Ubah Status Pesanan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1 -> pelangganDao.tampilSemua().forEach(p ->
                        System.out.println(p.getIdPelanggan() + " - " + p.getNama() + " (" + p.getNoHp() + ")"));
                case 2 -> layananDao.tampilSemua().forEach(l ->
                        System.out.println(l.getIdLayanan() + " - " + l.getNamaLayanan() + " Rp" + l.getHarga() + "/" + l.getSatuan()));
                case 3 -> {
                    List<Pesanan> list = pesananController.getDaftarPesanan();
                    list.forEach(p -> System.out.println(p.getIdPesanan() + " | " + p.getKodePesanan() + " | " + p.getStatusPesanan()));
                }
                case 4 -> {
                    System.out.print("ID Pesanan: ");
                    Long id = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Status Baru (Menunggu/Proses/Selesai): ");
                    String status = sc.nextLine();
                    System.out.println(pesananController.ubahStatusPesanan(id, status) ? "Berhasil diubah." : "Gagal diubah.");
                }
                case 0 -> System.out.println("Keluar.");
                default -> System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 0);
        sc.close();
    }
}