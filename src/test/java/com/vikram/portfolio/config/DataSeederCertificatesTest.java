package com.vikram.portfolio.config;

import com.vikram.portfolio.model.Certificate;
import com.vikram.portfolio.repository.CertificateRepository;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.*;

class DataSeederCertificatesTest {

    private CertificateRepository inMemoryRepository(List<Certificate> store) {
        AtomicLong seq = new AtomicLong(100);
        return (CertificateRepository) Proxy.newProxyInstance(
                CertificateRepository.class.getClassLoader(),
                new Class<?>[]{CertificateRepository.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "findAll":
                            return new ArrayList<>(store);
                        case "count":
                            return (long) store.size();
                        case "saveAll": {
                            Iterable<Certificate> batch = (Iterable<Certificate>) args[0];
                            List<Certificate> saved = new ArrayList<>();
                            for (Certificate cert : batch) {
                                if (cert.getId() == null) {
                                    cert.setId(seq.incrementAndGet());
                                    store.add(cert);
                                }
                                saved.add(cert);
                            }
                            return saved;
                        }
                        default:
                            throw new UnsupportedOperationException("Unexpected call: " + method.getName());
                    }
                }
        );
    }

    @Test
    void insertsAllCertificatesWhenTableIsEmptyAndIsIdempotent() {
        List<Certificate> store = new ArrayList<>();
        DataSeeder seeder = new DataSeeder(null, null, null, null, null, inMemoryRepository(store), null);

        seeder.seedCertificates();
        assertEquals(11, store.size());

        // Re-running should insert zero duplicates
        seeder.seedCertificates();
        assertEquals(11, store.size());
    }

    @Test
    void insertsOnlyMissingCertificatesAndBackfillsBlankMetadata() {
        List<Certificate> store = new ArrayList<>();

        // Existing cert matched by title (case-insensitive) with missing category & credentialId
        Certificate existingByTitle = new Certificate(
                "  java (basic) skill certification ",
                "HackerRank",
                "Mar 2026",
                "https://drive.google.com/file/d/12lFDJ1nYYNYr4W4cgcpNtO74n_dOIaVJ/view?usp=drive_web",
                "",
                null,
                null
        );
        existingByTitle.setId(1L);
        store.add(existingByTitle);

        // Existing cert matched by Google Drive file URL despite different ?usp= query param and custom title
        Certificate existingByUrl = new Certificate(
                "Java Certificate",
                "Intellipaat Academy",
                "2026",
                "https://drive.google.com/file/d/13kyxvQQvngXtEeEHWTbiqe32C7LtROJj/view?usp=drive_web",
                "",
                "Custom Category",
                "CUSTOM-ID"
        );
        existingByUrl.setId(2L);
        store.add(existingByUrl);

        // Unrelated admin-managed row should be preserved untouched
        Certificate customRow = new Certificate(
                "My Custom Certificate",
                "Custom Org",
                "2026",
                "#",
                "",
                "Other",
                ""
        );
        customRow.setId(3L);
        store.add(customRow);

        DataSeeder seeder = new DataSeeder(null, null, null, null, null, inMemoryRepository(store), null);
        seeder.seedCertificates();

        // 3 existing + 9 missing = 12 total
        assertEquals(12, store.size());

        // Blank metadata was backfilled on title match
        assertEquals("Backend, Databases & Core Tech", existingByTitle.getCategory());
        assertEquals("4F9FEB7437DD", existingByTitle.getCredentialId());

        // Populated metadata on URL match was NOT overwritten
        assertEquals("Custom Category", existingByUrl.getCategory());
        assertEquals("CUSTOM-ID", existingByUrl.getCredentialId());

        // Unrelated row untouched
        assertEquals("My Custom Certificate", customRow.getTitle());

        // Running again inserts nothing
        seeder.seedCertificates();
        assertEquals(12, store.size());
    }
}
