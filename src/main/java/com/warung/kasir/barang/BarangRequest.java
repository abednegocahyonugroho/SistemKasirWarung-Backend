package com.warung.kasir.barang;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record BarangRequest(
        @NotBlank(message = "ID barang wajib diisi")
        @Size(max = 20, message = "ID barang maksimal 20 karakter")
        String idBarang,

        @NotBlank(message = "Nama barang wajib diisi")
        @Size(max = 100, message = "Nama barang maksimal 100 karakter")
        String namaBarang,

        @NotNull(message = "Harga jual wajib diisi")
        @Min(value = 0, message = "Harga jual tidak boleh negatif")
        Integer hargaJual,

        @NotNull(message = "Stok barang wajib diisi")
        @Min(value = 0, message = "Stok barang tidak boleh negatif")
        Integer stokBarang,

        @NotNull(message = "Batas stok minimum wajib diisi")
        @Min(value = 0, message = "Batas stok minimum tidak boleh negatif")
        Integer batasStokMinimum
) {
}
