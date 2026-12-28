package com.warung.kasir.barang;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "barang")
public class Barang {

    @Id
    @Column(name = "id_barang", length = 20, nullable = false)
    private String idBarang;

    @Column(name = "nama_barang", length = 100, nullable = false)
    private String namaBarang;

    @Column(name = "harga_jual", nullable = false)
    private Integer hargaJual;

    @Column(name = "stok_barang", nullable = false)
    private Integer stokBarang;

    @Column(name = "batas_stok_minimum", nullable = false)
    private Integer batasStokMinimum;

    protected Barang() {
    }

    public Barang(String idBarang, String namaBarang, Integer hargaJual, Integer stokBarang, Integer batasStokMinimum) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.hargaJual = hargaJual;
        this.stokBarang = stokBarang;
        this.batasStokMinimum = batasStokMinimum;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public void setIdBarang(String idBarang) {
        this.idBarang = idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public Integer getHargaJual() {
        return hargaJual;
    }

    public void setHargaJual(Integer hargaJual) {
        this.hargaJual = hargaJual;
    }

    public Integer getStokBarang() {
        return stokBarang;
    }

    public void setStokBarang(Integer stokBarang) {
        this.stokBarang = stokBarang;
    }

    public Integer getBatasStokMinimum() {
        return batasStokMinimum;
    }

    public void setBatasStokMinimum(Integer batasStokMinimum) {
        this.batasStokMinimum = batasStokMinimum;
    }
}
