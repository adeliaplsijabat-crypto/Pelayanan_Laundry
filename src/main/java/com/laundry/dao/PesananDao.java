/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.laundry.dao;

import com.laundry.model.Pesanan;
import java.util.List;
import java.util.Optional;

public interface PesananDao {
    Long tambah(Pesanan pesanan);
    Optional<Pesanan> cariById(Long idPesanan);
    Optional<Pesanan> cariByKode(String kodePesanan);
    List<Pesanan> tampilSemua();
    boolean ubahStatus(Long idPesanan, String statusBaru);
    boolean hapus(Long idPesanan);
}