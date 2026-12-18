/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.model;

import java.math.BigDecimal;

public class Layanan {
    private Long idLayanan;
    private String namaLayanan;
    private String satuan;
    private BigDecimal harga;

    public Layanan() {}

    public Layanan(Long idLayanan, String namaLayanan, String satuan, BigDecimal harga) {
        this.idLayanan = idLayanan;
        this.namaLayanan = namaLayanan;
        this.satuan = satuan;
        this.harga = harga;
    }

    public Long getIdLayanan() { return idLayanan; }
    public void setIdLayanan(Long idLayanan) { this.idLayanan = idLayanan; }
    public String getNamaLayanan() { return namaLayanan; }
    public void setNamaLayanan(String namaLayanan) { this.namaLayanan = namaLayanan; }
    public String getSatuan() { return satuan; }
    public void setSatuan(String satuan) { this.satuan = satuan; }
    public BigDecimal getHarga() { return harga; }
    public void setHarga(BigDecimal harga) { this.harga = harga; }
}
