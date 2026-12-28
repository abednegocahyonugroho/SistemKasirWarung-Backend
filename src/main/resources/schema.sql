-- Pastikan database sudah dibuat terlebih dahulu sebelum menjalankan aplikasi:
-- CREATE DATABASE IF NOT EXISTS db_warung_bu_wiwi;
-- USE db_warung_bu_wiwi;

CREATE TABLE IF NOT EXISTS barang (
    id_barang VARCHAR(20) NOT NULL,
    nama_barang VARCHAR(100) NOT NULL,
    harga_jual INT NOT NULL,
    stok_barang INT NOT NULL,
    batas_stok_minimum INT NOT NULL,
    PRIMARY KEY (id_barang)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
