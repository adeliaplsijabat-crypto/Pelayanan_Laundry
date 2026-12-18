CREATE TABLE pelanggan (
    id_pelanggan BIGSERIAL PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    no_hp VARCHAR(20) NOT NULL,
    alamat TEXT
);

CREATE TABLE layanan (
    id_layanan BIGSERIAL PRIMARY KEY,
    nama_layanan VARCHAR(100) NOT NULL,
    satuan VARCHAR(20) NOT NULL,
    harga NUMERIC(12,2) NOT NULL CHECK (harga >= 0)
);
