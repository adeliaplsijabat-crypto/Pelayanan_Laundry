/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.LayananDao;
import com.laundry.model.Layanan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LayananDaoJdbc implements LayananDao {
    @Override
    public Long tambah(Layanan l) {
        String sql = "INSERT INTO layanan (nama_layanan, satuan, harga) VALUES (?, ?, ?) RETURNING id_layanan";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getNamaLayanan());
            ps.setString(2, l.getSatuan());
            ps.setBigDecimal(3, l.getHarga());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id_layanan");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah layanan: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Optional<Layanan> cariById(Long id) {
        String sql = "SELECT * FROM layanan WHERE id_layanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Layanan(rs.getLong("id_layanan"), rs.getString("nama_layanan"), rs.getString("satuan"), rs.getBigDecimal("harga")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari layanan: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Layanan> tampilSemua() {
        String sql = "SELECT * FROM layanan ORDER BY id_layanan ASC";
        List<Layanan> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Layanan(rs.getLong("id_layanan"), rs.getString("nama_layanan"), rs.getString("satuan"), rs.getBigDecimal("harga")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil layanan: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean ubah(Layanan l) {
        String sql = "UPDATE layanan SET nama_layanan = ?, satuan = ?, harga = ? WHERE id_layanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, l.getNamaLayanan());
            ps.setString(2, l.getSatuan());
            ps.setBigDecimal(3, l.getHarga());
            ps.setLong(4, l.getIdLayanan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah layanan: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean hapus(Long id) {
        String sql = "DELETE FROM layanan WHERE id_layanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus layanan: " + e.getMessage(), e);
        }
    }
}
