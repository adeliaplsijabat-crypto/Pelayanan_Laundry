/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.model;

import java.math.BigDecimal;

public class DetailPesanan {
    private Long idDetail;
    private Long idPesanan;
    private Long idLayanan;
    private BigDecimal jumlah;
    private BigDecimal hargaSatuan;
    private BigDecimal subtotal;

    public DetailPesanan() {}

    public DetailPesanan(Long idDetail, Long idPesanan, Long idLayanan,
                         BigDecimal jumlah, BigDecimal hargaSatuan, BigDecimal subtotal) {
        this.idDetail = idDetail;
        this.idPesanan = idPesanan;
        this.idLayanan = idLayanan;
        this.jumlah = jumlah;
        this.hargaSatuan = hargaSatuan;
        this.subtotal = subtotal;
    }

    public Long getIdDetail() { return idDetail; }
    public void setIdDetail(Long idDetail) { this.idDetail = idDetail; }

    public Long getIdPesanan() { return idPesanan; }
    public void setIdPesanan(Long idPesanan) { this.idPesanan = idPesanan; }

    public Long getIdLayanan() { return idLayanan; }
    public void setIdLayanan(Long idLayanan) { this.idLayanan = idLayanan; }

    public BigDecimal getJumlah() { return jumlah; }
    public void setJumlah(BigDecimal jumlah) { this.jumlah = jumlah; }

    public BigDecimal getHargaSatuan() { return hargaSatuan; }
    public void setHargaSatuan(BigDecimal hargaSatuan) { this.hargaSatuan = hargaSatuan; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}
