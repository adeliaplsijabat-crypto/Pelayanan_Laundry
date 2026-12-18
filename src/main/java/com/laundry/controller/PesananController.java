/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.controller;

import com.laundry.model.DetailPesanan;
import com.laundry.model.Pesanan;
import com.laundry.service.PesananService;
import java.math.BigDecimal;
import java.util.List;

public class PesananController {
    private final PesananService pesananService;

    public PesananController(PesananService pesananService) {
        this.pesananService = pesananService;
    }

    public Long simpanPesanan(Pesanan pesanan, List<DetailPesanan> details) {
        return pesananService.buatPesanan(pesanan, details);
    }

    public BigDecimal getTotalTagihan(Long idPesanan) {
        return pesananService.hitungTotal(idPesanan);
    }

    public List<Pesanan> getDaftarPesanan() {
        return pesananService.semuaPesanan();
    }

    public boolean ubahStatusPesanan(Long idPesanan, String statusBaru) {
        return pesananService.updateStatus(idPesanan, statusBaru);
    }
}
