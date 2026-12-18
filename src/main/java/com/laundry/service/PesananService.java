/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.service;

import com.laundry.dao.DetailPesananDao;
import com.laundry.dao.PesananDao;
import com.laundry.model.DetailPesanan;
import com.laundry.model.Pesanan;
import java.math.BigDecimal;
import java.util.List;

public class PesananService {
    private final PesananDao pesananDao;
    private final DetailPesananDao detailDao;

    public PesananService(PesananDao pesananDao, DetailPesananDao detailDao) {
        this.pesananDao = pesananDao;
        this.detailDao = detailDao;
    }

    public Long buatPesanan(Pesanan pesanan, List<DetailPesanan> details) {
        Long idPesanan = pesananDao.tambah(pesanan);
        for (DetailPesanan d : details) {
            d.setIdPesanan(idPesanan);
            d.setSubtotal(d.getJumlah().multiply(d.getHargaSatuan()));
            detailDao.tambah(d);
        }
        return idPesanan;
    }

    public BigDecimal hitungTotal(Long idPesanan) {
        BigDecimal total = BigDecimal.ZERO;
        for (DetailPesanan d : detailDao.cariByIdPesanan(idPesanan)) {
            total = total.add(d.getSubtotal());
        }
        return total;
    }

    public List<Pesanan> semuaPesanan() {
        return pesananDao.tampilSemua();
    }

    public boolean updateStatus(Long idPesanan, String statusBaru) {
        return pesananDao.ubahStatus(idPesanan, statusBaru);
    }
}