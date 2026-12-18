/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.PelangganDao;
import com.laundry.model.Pelanggan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PelangganDaoJdbc implements PelangganDao {
    @Override
    public Long tambah(Pelanggan p) {
        String sql = "INSERT INTO pelanggan (nama, no_hp, alamat) VALUES (?, ?, ?) RETURNING id_pelanggan";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getAlamat());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id_pelanggan");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah pelanggan: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Optional<Pelanggan> cariById(Long id) {
        String sql = "SELECT * FROM pelanggan WHERE id_pelanggan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new Pelanggan(rs.getLong("id_pelanggan"), rs.getString("nama"), rs.getString("no_hp"), rs.getString("alamat")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari pelanggan: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Pelanggan> tampilSemua() {
        String sql = "SELECT * FROM pelanggan ORDER BY id_pelanggan ASC";
        List<Pelanggan> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Pelanggan(rs.getLong("id_pelanggan"), rs.getString("nama"), rs.getString("no_hp"), rs.getString("alamat")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil pelanggan: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean ubah(Pelanggan p) {
        String sql = "UPDATE pelanggan SET nama = ?, no_hp = ?, alamat = ? WHERE id_pelanggan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getNoHp());
            ps.setString(3, p.getAlamat());
            ps.setLong(4, p.getIdPelanggan());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah pelanggan: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean hapus(Long id) {
        String sql = "DELETE FROM pelanggan WHERE id_pelanggan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus pelanggan: " + e.getMessage(), e);
        }
    }
}
