/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao;

import com.laundry.model.Layanan;
import java.util.List;
import java.util.Optional;

public interface LayananDao {
    Long tambah(Layanan layanan);
    Optional<Layanan> cariById(Long idLayanan);
    List<Layanan> tampilSemua();
    boolean ubah(Layanan layanan);
    boolean hapus(Long idLayanan);
}