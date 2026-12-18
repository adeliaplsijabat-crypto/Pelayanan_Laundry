CREATE TABLE pesanan (
    id_pesanan BIGSERIAL PRIMARY KEY,
    kode_pesanan VARCHAR(30) UNIQUE NOT NULL,
    id_pelanggan BIGINT NOT NULL REFERENCES pelanggan(id_pelanggan),
    id_pegawai BIGINT NOT NULL REFERENCES pegawai(id_pegawai),
    tanggal_masuk TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    tanggal_estimasi_selesai DATE,
    status_pesanan VARCHAR(25) DEFAULT 'Menunggu',
    catatan TEXT
);

CREATE TABLE detail_pesanan (
    id_detail BIGSERIAL PRIMARY KEY,
    id_pesanan BIGINT NOT NULL REFERENCES pesanan(id_pesanan) ON DELETE CASCADE,
    id_layanan BIGINT NOT NULL REFERENCES layanan(id_layanan),
    jumlah NUMERIC(10,2) NOT NULL CHECK (jumlah > 0),
    harga_satuan NUMERIC(12,2) NOT NULL,
    subtotal NUMERIC(12,2) NOT NULL
);
