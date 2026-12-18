/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Pesanan {
    private Long idPesanan;
    private String kodePesanan;
    private Long idPelanggan;
    private Long idPegawai;
    private LocalDateTime tanggalMasuk;
    private LocalDate tanggalEstimasiSelesai;
    private String statusPesanan;
    private String catatan;

    public Pesanan() {}

    public Pesanan(Long idPesanan, String kodePesanan, Long idPelanggan, Long idPegawai,
                   LocalDateTime tanggalMasuk, LocalDate tanggalEstimasiSelesai,
                   String statusPesanan, String catatan) {
        this.idPesanan = idPesanan;
        this.kodePesanan = kodePesanan;
        this.idPelanggan = idPelanggan;
        this.idPegawai = idPegawai;
        this.tanggalMasuk = tanggalMasuk;
        this.tanggalEstimasiSelesai = tanggalEstimasiSelesai;
        this.statusPesanan = statusPesanan;
        this.catatan = catatan;
    }

    public Long getIdPesanan() { return idPesanan; }
    public void setIdPesanan(Long idPesanan) { this.idPesanan = idPesanan; }

    public String getKodePesanan() { return kodePesanan; }
    public void setKodePesanan(String kodePesanan) { this.kodePesanan = kodePesanan; }

    public Long getIdPelanggan() { return idPelanggan; }
    public void setIdPelanggan(Long idPelanggan) { this.idPelanggan = idPelanggan; }

    public Long getIdPegawai() { return idPegawai; }
    public void setIdPegawai(Long idPegawai) { this.idPegawai = idPegawai; }

    public LocalDateTime getTanggalMasuk() { return tanggalMasuk; }
    public void setTanggalMasuk(LocalDateTime tanggalMasuk) { this.tanggalMasuk = tanggalMasuk; }

    public LocalDate getTanggalEstimasiSelesai() { return tanggalEstimasiSelesai; }
    public void setTanggalEstimasiSelesai(LocalDate tanggalEstimasiSelesai) { this.tanggalEstimasiSelesai = tanggalEstimasiSelesai; }

    public String getStatusPesanan() { return statusPesanan; }
    public void setStatusPesanan(String statusPesanan) { this.statusPesanan = statusPesanan; }

    public String getCatatan() { return catatan; }
    public void setCatatan(String catatan) { this.catatan = catatan; }
}
