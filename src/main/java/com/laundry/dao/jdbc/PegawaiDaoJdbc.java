/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.PegawaiDao;
import com.laundry.model.Pegawai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PegawaiDaoJdbc implements PegawaiDao {
    @Override
    public Long tambah(Pegawai p) {
        String sql = "INSERT INTO pegawai (nama, jabatan, no_hp) VALUES (?, ?, ?) RETURNING id_pegawai";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getJabatan());
            ps.setString(3, p.getNoHp());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id_pegawai");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah pegawai: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Optional<Pegawai> cariById(Long id) {
        String sql = "SELECT * FROM pegawai WHERE id_pegawai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(new Pegawai(rs.getLong("id_pegawai"), rs.getString("nama"), rs.getString("jabatan"), rs.getString("no_hp")));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari pegawai: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Pegawai> tampilSemua() {
        String sql = "SELECT * FROM pegawai ORDER BY id_pegawai ASC";
        List<Pegawai> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(new Pegawai(rs.getLong("id_pegawai"), rs.getString("nama"), rs.getString("jabatan"), rs.getString("no_hp")));
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil pegawai: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean ubah(Pegawai p) {
        String sql = "UPDATE pegawai SET nama = ?, jabatan = ?, no_hp = ? WHERE id_pegawai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNama());
            ps.setString(2, p.getJabatan());
            ps.setString(3, p.getNoHp());
            ps.setLong(4, p.getIdPegawai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah pegawai: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean hapus(Long id) {
        String sql = "DELETE FROM pegawai WHERE id_pegawai = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus pegawai: " + e.getMessage(), e);
        }
    }
}
