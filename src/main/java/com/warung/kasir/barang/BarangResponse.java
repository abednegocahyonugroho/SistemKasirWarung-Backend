package com.warung.kasir.barang;

public record BarangResponse(
        String idBarang,
        String namaBarang,
        Integer hargaJual,
        Integer stokBarang,
        Integer batasStokMinimum
) {
    public static BarangResponse fromEntity(Barang barang) {
        return new BarangResponse(
                barang.getIdBarang(),
                barang.getNamaBarang(),
                barang.getHargaJual(),
                barang.getStokBarang(),
                barang.getBatasStokMinimum()
        );
    }
}
