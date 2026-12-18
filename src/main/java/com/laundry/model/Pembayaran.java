/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.model;

/**
 *
 * @author USER
 */

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pembayaran {
    private Long idPembayaran;
    private Long idPesanan;
    private LocalDateTime tanggalBayar;
    private BigDecimal jumlahBayar;
    private String metodeBayar;
    private String statusBayar;

    public Pembayaran() {}

    public Pembayaran(Long idPembayaran, Long idPesanan, LocalDateTime tanggalBayar, BigDecimal jumlahBayar, String metodeBayar, String statusBayar) {
        this.idPembayaran = idPembayaran;
        this.idPesanan = idPesanan;
        this.tanggalBayar = tanggalBayar;
        this.jumlahBayar = jumlahBayar;
        this.metodeBayar = metodeBayar;
        this.statusBayar = statusBayar;
    }

    public Long getIdPembayaran() { return idPembayaran; }
    public void setIdPembayaran(Long idPembayaran) { this.idPembayaran = idPembayaran; }
    public Long getIdPesanan() { return idPesanan; }
    public void setIdPesanan(Long idPesanan) { this.idPesanan = idPesanan; }
    public LocalDateTime getTanggalBayar() { return tanggalBayar; }
    public void setTanggalBayar(LocalDateTime tanggalBayar) { this.tanggalBayar = tanggalBayar; }
    public BigDecimal getJumlahBayar() { return jumlahBayar; }
    public void setJumlahBayar(BigDecimal jumlahBayar) { this.jumlahBayar = jumlahBayar; }
    public String getMetodeBayar() { return metodeBayar; }
    public void setMetodeBayar(String metodeBayar) { this.metodeBayar = metodeBayar; }
    public String getStatusBayar() { return statusBayar; }
    public void setStatusBayar(String statusBayar) { this.statusBayar = statusBayar; }
}