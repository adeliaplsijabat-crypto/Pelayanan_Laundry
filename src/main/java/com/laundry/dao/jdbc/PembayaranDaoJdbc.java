/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.laundry.dao.jdbc;

import com.laundry.config.KoneksiDatabase;
import com.laundry.dao.PembayaranDao;
import com.laundry.model.Pembayaran;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PembayaranDaoJdbc implements PembayaranDao {
    @Override
    public Long tambah(Pembayaran p) {
        String sql = "INSERT INTO pembayaran (id_pesanan, jumlah_bayar, metode_bayar, status_bayar) VALUES (?, ?, ?, ?) RETURNING id_pembayaran";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, p.getIdPesanan());
            ps.setBigDecimal(2, p.getJumlahBayar());
            ps.setString(3, p.getMetodeBayar());
            ps.setString(4, p.getStatusBayar() != null ? p.getStatusBayar() : "Lunas");
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getLong("id_pembayaran");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menambah pembayaran: " + e.getMessage(), e);
        }
        return null;
    }

    @Override
    public Optional<Pembayaran> cariByIdPesanan(Long idPesanan) {
        String sql = "SELECT * FROM pembayaran WHERE id_pesanan = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, idPesanan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mencari pembayaran: " + e.getMessage(), e);
        }
        return Optional.empty();
    }

    @Override
    public List<Pembayaran> tampilSemua() {
        String sql = "SELECT * FROM pembayaran ORDER BY id_pembayaran DESC";
        List<Pembayaran> list = new ArrayList<>();
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Gagal mengambil pembayaran: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean hapus(Long id) {
        String sql = "DELETE FROM pembayaran WHERE id_pembayaran = ?";
        try (Connection conn = KoneksiDatabase.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Gagal menghapus pembayaran: " + e.getMessage(), e);
        }
    }

    private Pembayaran mapRow(ResultSet rs) throws SQLException {
        Timestamp tgl = rs.getTimestamp("tanggal_bayar");
        return new Pembayaran(
            rs.getLong("id_pembayaran"),
            rs.getLong("id_pesanan"),
            tgl != null ? tgl.toLocalDateTime() : null,
            rs.getBigDecimal("jumlah_bayar"),
            rs.getString("metode_bayar"),
            rs.getString("status_bayar")
        );
    }
}