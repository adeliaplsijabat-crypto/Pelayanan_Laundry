/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.laundry.dao;

/**
 *
 * @author USER
 */

import com.laundry.model.Pegawai;
import java.util.List;
import java.util.Optional;

public interface PegawaiDao {
    Long tambah(Pegawai pegawai);
    Optional<Pegawai> cariById(Long idPegawai);
    List<Pegawai> tampilSemua();
    boolean ubah(Pegawai pegawai);
    boolean hapus(Long idPegawai);
}
