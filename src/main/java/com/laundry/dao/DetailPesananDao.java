/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao;

import com.laundry.model.DetailPesanan;
import java.util.List;

public interface DetailPesananDao {
    void tambah(DetailPesanan detail);
    List<DetailPesanan> cariByIdPesanan(Long idPesanan);
    boolean hapusByIdPesanan(Long idPesanan);
}
