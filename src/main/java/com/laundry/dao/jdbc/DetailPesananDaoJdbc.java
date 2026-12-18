/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.DetailPesananDao;
import com.laundry.model.DetailPesanan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetailPesananDaoJdbc implements DetailPesananDao {
    @Override
    public void tambah(DetailPesanan d) {
        String sql = "INSERT INTO detail_pesanan (id_pesanan, id_layanan, jumlah, harga_satuan, subtotal) "
                   + "VALUES (?, ?, ?, ?, ?) RETURNING id_detail";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, d.getIdPesanan());
            ps.setLong(2, d.getIdLayanan());
            ps.setBigDecimal(3, d.getJumlah());
            ps.setBigDecimal(4, d.getHargaSatuan());
            ps.setBigDecimal(5, d.getSubtotal());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    d.setIdDetail(rs.getLong("id_detail"));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah detail pesanan: " + e.getMessage(), e);
        }
    }

    @Override
    public List<DetailPesanan> cariByIdPesanan(Long idPesanan) {
        String sql = "SELECT * FROM detail_pesanan WHERE id_pesanan = ? ORDER BY id_detail ASC";
        List<DetailPesanan> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPesanan);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DetailPesanan d = new DetailPesanan();
                    d.setIdDetail(rs.getLong("id_detail"));
                    d.setIdPesanan(rs.getLong("id_pesanan"));
                    d.setIdLayanan(rs.getLong("id_layanan"));
                    d.setJumlah(rs.getBigDecimal("jumlah"));
                    d.setHargaSatuan(rs.getBigDecimal("harga_satuan"));
                    d.setSubtotal(rs.getBigDecimal("subtotal"));
                    list.add(d);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil detail pesanan: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean hapusByIdPesanan(Long idPesanan) {
        String sql = "DELETE FROM detail_pesanan WHERE id_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPesanan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus detail pesanan: " + e.getMessage(), e);
        }
    }
}