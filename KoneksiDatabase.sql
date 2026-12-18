-- ==========================================
-- 1. BUAT SEMUA TABEL
-- ==========================================
CREATE TABLE IF NOT EXISTS pelanggan (
    id_pelanggan BIGSERIAL PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    no_hp VARCHAR(20) NOT NULL,
    alamat TEXT
);

CREATE TABLE IF NOT EXISTS layanan (
    id_layanan BIGSERIAL PRIMARY KEY,
    nama_layanan VARCHAR(100) NOT NULL,
    satuan VARCHAR(20) NOT NULL,
    harga NUMERIC(12,2) NOT NULL CHECK (harga >= 0)
);

CREATE TABLE IF NOT EXISTS pegawai (
    id_pegawai BIGSERIAL PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jabatan VARCHAR(50) NOT NULL,
    no_hp VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS pesanan (
    id_pesanan BIGSERIAL PRIMARY KEY,
    kode_pesanan VARCHAR(30) UNIQUE NOT NULL,
    id_pelanggan BIGINT NOT NULL REFERENCES pelanggan(id_pelanggan),
    id_pegawai BIGINT REFERENCES pegawai(id_pegawai),
    tanggal_masuk TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    tanggal_selesai TIMESTAMP,
    status_pesanan VARCHAR(20) DEFAULT 'Menunggu',
    total_harga NUMERIC(12,2) DEFAULT 0 CHECK (total_harga >= 0)
);

CREATE TABLE IF NOT EXISTS detail_pesanan (
    id_detail BIGSERIAL PRIMARY KEY,
    id_pesanan BIGINT NOT NULL REFERENCES pesanan(id_pesanan) ON DELETE CASCADE,
    id_layanan BIGINT NOT NULL REFERENCES layanan(id_layanan),
    jumlah NUMERIC(10,2) NOT NULL CHECK (jumlah > 0),
    harga_satuan NUMERIC(12,2) NOT NULL CHECK (harga_satuan >= 0),
    subtotal NUMERIC(12,2) NOT NULL CHECK (subtotal >= 0)
);

CREATE TABLE IF NOT EXISTS pembayaran (
    id_pembayaran BIGSERIAL PRIMARY KEY,
    id_pesanan BIGINT NOT NULL REFERENCES pesanan(id_pesanan) ON DELETE CASCADE,
    tanggal_bayar TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    jumlah_bayar NUMERIC(12,2) NOT NULL CHECK (jumlah_bayar >= 0),
    metode_bayar VARCHAR(30) NOT NULL,
    status_bayar VARCHAR(20) DEFAULT 'Lunas'
);

-- ==========================================
-- 2. ISI DATA AWAL (SEED DATA)
-- ==========================================
INSERT INTO pelanggan (nama, no_hp, alamat) VALUES
('Budi Santoso', '081234567890', 'Jl. Merdeka No. 1'),
('Siti Aminah', '082345678901', 'Jl. Sudirman No. 5');

INSERT INTO layanan (nama_layanan, satuan, harga) VALUES
('Cuci Kering', 'kg', 6000.00),
('Cuci Setrika', 'kg', 8000.00),
('Setrika Saja', 'kg', 5000.00);

INSERT INTO pegawai (nama, jabatan, no_hp) VALUES
('Andi Wijaya', 'Kasir', '081111222333'),
('Rina Marlina', 'Operator', '082222333444');

INSERT INTO pesanan (kode_pesanan, id_pelanggan, id_pegawai, status_pesanan, total_harga) VALUES
('ORD-001', 1, 1, 'Proses', 24000.00),
('ORD-002', 2, 1, 'Menunggu', 12000.00);

INSERT INTO detail_pesanan (id_pesanan, id_layanan, jumlah, harga_satuan, subtotal) VALUES
(1, 2, 3.00, 8000.00, 24000.00),
(2, 1, 2.00, 6000.00, 12000.00);

INSERT INTO pembayaran (id_pesanan, jumlah_bayar, metode_bayar, status_bayar) VALUES
(1, 24000.00, 'Tunai', 'Lunas');

-- ==========================================
-- 3. CEK SEMUA DATA (OPSIONAL)
-- ==========================================
SELECT * FROM pelanggan;
SELECT * FROM layanan;
SELECT * FROM pegawai;
SELECT * FROM pesanan;
SELECT * FROM detail_pesanan;
SELECT * FROM pembayaran;