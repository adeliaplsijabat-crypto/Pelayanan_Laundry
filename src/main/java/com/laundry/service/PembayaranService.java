/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.service;

import com.laundry.dao.PembayaranDao;
import com.laundry.model.Pembayaran;
import java.util.List;

public class PembayaranService {
    private final PembayaranDao pembayaranDao;

    public PembayaranService(PembayaranDao pembayaranDao) {
        this.pembayaranDao = pembayaranDao;
    }

    public List<Pembayaran> semuaPembayaran() {
        return pembayaranDao.tampilSemua();
    }
}
