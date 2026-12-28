package com.warung.kasir.barang;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/barang")
public class BarangController {

    private final BarangService barangService;

    public BarangController(BarangService barangService) {
        this.barangService = barangService;
    }

    @GetMapping
    public ResponseEntity<List<BarangResponse>> getAllBarang() {
        return ResponseEntity.ok(barangService.getAllBarang());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BarangResponse> getBarangById(@PathVariable String id) {
        return ResponseEntity.ok(barangService.getBarangById(id));
    }

    @PostMapping
    public ResponseEntity<BarangResponse> createBarang(@Valid @RequestBody BarangRequest request) {
        BarangResponse created = barangService.createBarang(request);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(created.idBarang())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BarangResponse> updateBarang(
            @PathVariable String id,
            @Valid @RequestBody BarangUpdateRequest request
    ) {
        return ResponseEntity.ok(barangService.updateBarang(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBarang(@PathVariable String id) {
        barangService.deleteBarang(id);
        return ResponseEntity.noContent().build();
    }
}
