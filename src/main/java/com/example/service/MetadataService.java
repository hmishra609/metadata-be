package com.example.service;

import com.example.model.Metadata;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MetadataService {

    private final Map<Long, Metadata> metadataStore = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(4); // start after hardcoded entries

    // Initialize with hardcoded data
    public MetadataService() {
        metadataStore.put(1L, new Metadata(1L, "User Profile Schema",
                "Schema definition for user profile data", "SCHEMA", "2026-01-15T10:30:00"));

        metadataStore.put(2L, new Metadata(2L, "Product Catalog Config",
                "Configuration metadata for the product catalog service", "CONFIG", "2026-02-01T14:00:00"));

        metadataStore.put(3L, new Metadata(3L, "API Rate Limit Policy",
                "Rate limiting rules for external API consumers", "POLICY", "2026-02-20T09:15:00"));
    }

    /**
     * Get metadata by ID.
     */
    public Optional<Metadata> getMetadataById(Long id) {
        return Optional.ofNullable(metadataStore.get(id));
    }

    /**
     * Get all metadata entries.
     */
    public List<Metadata> getAllMetadata() {
        return new ArrayList<>(metadataStore.values());
    }

    /**
     * Create a new metadata entry.
     */
    public Metadata createMetadata(Metadata metadata) {
        Long newId = idCounter.getAndIncrement();
        metadata.setId(newId);
        metadata.setCreatedAt(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        metadataStore.put(newId, metadata);
        return metadata;
    }
}
