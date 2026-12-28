package com.warung.kasir.barang;

import com.warung.kasir.common.DuplicateResourceException;
import com.warung.kasir.common.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BarangServiceTest {

    @Mock
    private BarangRepository barangRepository;

    @InjectMocks
    private BarangService barangService;

    @Test
    void getAllBarangReturnsMappedListSortedById() {
        Barang b1 = new Barang("BRG001", "Beras 5kg", 65000, 10, 3);
        when(barangRepository.findAll(any(Sort.class))).thenReturn(List.of(b1));

        List<BarangResponse> result = barangService.getAllBarang();

        assertEquals(1, result.size());
        assertEquals("BRG001", result.getFirst().idBarang());
        assertEquals("Beras 5kg", result.getFirst().namaBarang());
    }

    @Test
    void getBarangByIdReturnsItemWhenFound() {
        Barang b = new Barang("BRG001", "Gula 1kg", 17000, 12, 4);
        when(barangRepository.findById("BRG001")).thenReturn(Optional.of(b));

        BarangResponse result = barangService.getBarangById("BRG001");

        assertEquals("Gula 1kg", result.namaBarang());
        assertEquals(17000, result.hargaJual());
    }

    @Test
    void getBarangByIdThrowsNotFoundWhenMissing() {
        when(barangRepository.findById("UNKNOWN")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> barangService.getBarangById("UNKNOWN"));
    }

    @Test
    void createBarangSavesTrimmedEntityWhenIdIsUnique() {
        BarangRequest request = new BarangRequest(" BRG002 ", " Indomie Goreng ", 3500, 40, 10);
        when(barangRepository.existsById("BRG002")).thenReturn(false);
        when(barangRepository.save(any(Barang.class))).thenAnswer(inv -> inv.getArgument(0));

        BarangResponse created = barangService.createBarang(request);

        assertEquals("BRG002", created.idBarang());
        assertEquals("Indomie Goreng", created.namaBarang());
        verify(barangRepository).save(any(Barang.class));
    }

    @Test
    void createBarangThrowsConflictWhenIdAlreadyExists() {
        BarangRequest request = new BarangRequest("BRG001", "Minyak", 18000, 5, 2);
        when(barangRepository.existsById("BRG001")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> barangService.createBarang(request));
    }

    @Test
    void updateBarangUpdatesExistingRecord() {
        Barang existing = new Barang("BRG001", "Minyak Lama", 16000, 5, 2);
        BarangUpdateRequest request = new BarangUpdateRequest("Minyak Baru", 18500, 8, 3);
        when(barangRepository.findById("BRG001")).thenReturn(Optional.of(existing));
        when(barangRepository.save(any(Barang.class))).thenAnswer(inv -> inv.getArgument(0));

        BarangResponse updated = barangService.updateBarang("BRG001", request);

        assertEquals("Minyak Baru", updated.namaBarang());
        assertEquals(18500, updated.hargaJual());
        assertEquals(8, updated.stokBarang());
        assertEquals(3, updated.batasStokMinimum());
    }

    @Test
    void updateBarangThrowsNotFoundWhenMissing() {
        BarangUpdateRequest request = new BarangUpdateRequest("Minyak Baru", 18500, 8, 3);
        when(barangRepository.findById("BRG999")).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> barangService.updateBarang("BRG999", request));
    }

    @Test
    void deleteBarangDeletesWhenExists() {
        when(barangRepository.existsById("BRG001")).thenReturn(true);

        barangService.deleteBarang("BRG001");

        verify(barangRepository).deleteById("BRG001");
    }

    @Test
    void deleteBarangThrowsNotFoundWhenMissing() {
        when(barangRepository.existsById("BRG999")).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> barangService.deleteBarang("BRG999"));
    }
}
