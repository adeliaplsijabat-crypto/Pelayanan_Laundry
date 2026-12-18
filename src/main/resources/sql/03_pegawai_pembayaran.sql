CREATE TABLE pegawai (
    id_pegawai BIGSERIAL PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    jabatan VARCHAR(50) NOT NULL,
    no_hp VARCHAR(20)
);

CREATE TABLE pembayaran (
    id_pembayaran BIGSERIAL PRIMARY KEY,
    id_pesanan BIGINT NOT NULL REFERENCES pesanan(id_pesanan) ON DELETE CASCADE,
    tanggal_bayar TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    jumlah_bayar NUMERIC(12,2) NOT NULL CHECK (jumlah_bayar >= 0),
    metode_bayar VARCHAR(30) NOT NULL,
    status_bayar VARCHAR(20) DEFAULT 'Lunas'
);
