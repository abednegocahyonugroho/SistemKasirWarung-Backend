package com.warung.kasir.barang;

import com.warung.kasir.common.DuplicateResourceException;
import com.warung.kasir.common.ResourceNotFoundException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BarangService {

    private final BarangRepository barangRepository;

    public BarangService(BarangRepository barangRepository) {
        this.barangRepository = barangRepository;
    }

    @Transactional(readOnly = true)
    public List<BarangResponse> getAllBarang() {
        return barangRepository.findAll(Sort.by(Sort.Direction.ASC, "idBarang"))
                .stream()
                .map(BarangResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public BarangResponse getBarangById(String idBarang) {
        Barang barang = barangRepository.findById(idBarang)
                .orElseThrow(() -> new ResourceNotFoundException("Barang dengan ID '" + idBarang + "' tidak ditemukan"));
        return BarangResponse.fromEntity(barang);
    }

    @Transactional
    public BarangResponse createBarang(BarangRequest request) {
        String id = request.idBarang().trim();
        if (barangRepository.existsById(id)) {
            throw new DuplicateResourceException("Barang dengan ID '" + id + "' sudah ada");
        }

        Barang barang = new Barang(
                id,
                request.namaBarang().trim(),
                request.hargaJual(),
                request.stokBarang(),
                request.batasStokMinimum()
        );
        Barang saved = barangRepository.save(barang);
        return BarangResponse.fromEntity(saved);
    }

    @Transactional
    public BarangResponse updateBarang(String idBarang, BarangUpdateRequest request) {
        Barang existing = barangRepository.findById(idBarang)
                .orElseThrow(() -> new ResourceNotFoundException("Barang dengan ID '" + idBarang + "' tidak ditemukan"));

        existing.setNamaBarang(request.namaBarang().trim());
        existing.setHargaJual(request.hargaJual());
        existing.setStokBarang(request.stokBarang());
        existing.setBatasStokMinimum(request.batasStokMinimum());

        Barang saved = barangRepository.save(existing);
        return BarangResponse.fromEntity(saved);
    }

    @Transactional
    public void deleteBarang(String idBarang) {
        if (!barangRepository.existsById(idBarang)) {
            throw new ResourceNotFoundException("Barang dengan ID '" + idBarang + "' tidak ditemukan");
        }
        barangRepository.deleteById(idBarang);
    }
}
