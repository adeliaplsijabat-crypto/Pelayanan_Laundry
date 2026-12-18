/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.laundry.dao;

/**
 *
 * @author USER
 */
import com.laundry.model.Pembayaran;
import java.util.List;
import java.util.Optional;

public interface PembayaranDao {
    Long tambah(Pembayaran pembayaran);
    Optional<Pembayaran> cariByIdPesanan(Long idPesanan);
    List<Pembayaran> tampilSemua();
    boolean hapus(Long idPembayaran);
}
