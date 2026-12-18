/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao;

import com.laundry.model.Pelanggan;
import java.util.List;
import java.util.Optional;

public interface PelangganDao {
    Long tambah(Pelanggan pelanggan);
    Optional<Pelanggan> cariById(Long idPelanggan);
    List<Pelanggan> tampilSemua();
    boolean ubah(Pelanggan pelanggan);
    boolean hapus(Long idPelanggan);
}
