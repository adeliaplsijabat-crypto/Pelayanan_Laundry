/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.controller;


import com.laundry.model.Pembayaran;
import com.laundry.service.PembayaranService;
import com.laundry.view.PembayaranView;
import java.util.List;

public class PembayaranController {
    private final PembayaranService service;
    private final PembayaranView view;

    public PembayaranController(PembayaranService service, PembayaranView view) {
        this.service = service;
        this.view = view;
    }

    public List<Pembayaran> getDaftarPembayaran() {
        List<Pembayaran> list = service.semuaPembayaran();
        view.tampilkanDaftarPembayaran(list);
        return list;
    }
}



