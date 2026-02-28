package com.example.controller;

import com.example.model.Metadata;
import com.example.service.MetadataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.extensions.Extension;
import io.swagger.v3.oas.annotations.extensions.ExtensionProperty;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metadata")
public class MetadataController {

    private final MetadataService metadataService;

    public MetadataController(MetadataService metadataService) {
        this.metadataService = metadataService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get metadata by ID", extensions = @Extension(properties = @ExtensionProperty(name = "x-required-roles", value = "[\"USER\",\"read\"]")))
    public ResponseEntity<Metadata> getMetadataById(@PathVariable Long id) {
        return metadataService.getMetadataById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all metadata", extensions = @Extension(properties = @ExtensionProperty(name = "x-required-roles", value = "[\"USER\",\"write\"]")))
    public ResponseEntity<List<Metadata>> getAllMetadata() {
        List<Metadata> metadataList = metadataService.getAllMetadata();
        return ResponseEntity.ok(metadataList);
    }

    @PostMapping
    @Operation(summary = "Create metadata", extensions = @Extension(properties = @ExtensionProperty(name = "x-required-roles", value = "[\"write\"]")))
    public ResponseEntity<Metadata> createMetadata(@RequestBody Metadata metadata) {
        Metadata created = metadataService.createMetadata(metadata);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
