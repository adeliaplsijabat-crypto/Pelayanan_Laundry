/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.PesananDao;
import com.laundry.model.Pesanan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PesananDaoJdbc implements PesananDao {
    @Override
    public Long tambah(Pesanan p) {
        String sql = "INSERT INTO pesanan (kode_pesanan, id_pelanggan, id_pegawai, status_pesanan) "
                   + "VALUES (?, ?, ?, ?) RETURNING id_pesanan";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getKodePesanan());
            ps.setLong(2, p.getIdPelanggan());
            if (p.getIdPegawai() != null) {
                ps.setLong(3, p.getIdPegawai());
            } else {
                ps.setNull(3, Types.BIGINT);
            }
            ps.setString(4, p.getStatusPesanan() != null ? p.getStatusPesanan() : "Menunggu");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id_pesanan");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah pesanan: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Optional<Pesanan> cariById(Long idPesanan) {
        String sql = "SELECT * FROM pesanan WHERE id_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPesanan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari pesanan: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Pesanan> cariByKode(String kodePesanan) {
        String sql = "SELECT * FROM pesanan WHERE kode_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kodePesanan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari pesanan berdasarkan kode: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Pesanan> tampilSemua() {
        String sql = "SELECT * FROM pesanan ORDER BY id_pesanan DESC";
        List<Pesanan> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil daftar pesanan: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean ubahStatus(Long idPesanan, String statusBaru) {
        String sql = "UPDATE pesanan SET status_pesanan = ? WHERE id_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, statusBaru);
            ps.setLong(2, idPesanan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengubah status pesanan: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean hapus(Long idPesanan) {
        String sql = "DELETE FROM pesanan WHERE id_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPesanan);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus pesanan: " + e.getMessage(), e);
        }
    }

    private Pesanan mapRow(ResultSet rs) throws SQLException {
        Pesanan p = new Pesanan();
        p.setIdPesanan(rs.getLong("id_pesanan"));
        p.setKodePesanan(rs.getString("kode_pesanan"));
        p.setIdPelanggan(rs.getLong("id_pelanggan"));
        long idPegawai = rs.getLong("id_pegawai");
        p.setIdPegawai(rs.wasNull() ? null : idPegawai);
        Timestamp tglMasuk = rs.getTimestamp("tanggal_masuk");
        p.setTanggalMasuk(tglMasuk != null ? tglMasuk.toLocalDateTime() : null);
        p.setStatusPesanan(rs.getString("status_pesanan"));
        return p;
    }
}
