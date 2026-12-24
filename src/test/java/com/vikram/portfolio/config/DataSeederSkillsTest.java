package com.vikram.portfolio.config;

import com.vikram.portfolio.model.Skill;
import com.vikram.portfolio.repository.SkillRepository;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static org.junit.jupiter.api.Assertions.*;

class DataSeederSkillsTest {

    private SkillRepository inMemorySkillRepository(List<Skill> store) {
        AtomicLong seq = new AtomicLong(100);
        return (SkillRepository) Proxy.newProxyInstance(
                SkillRepository.class.getClassLoader(),
                new Class<?>[]{SkillRepository.class},
                (proxy, method, args) -> {
                    switch (method.getName()) {
                        case "findAll":
                            return new ArrayList<>(store);
                        case "count":
                            return (long) store.size();
                        case "saveAll": {
                            @SuppressWarnings("unchecked")
                            Iterable<Skill> batch = (Iterable<Skill>) args[0];
                            List<Skill> saved = new ArrayList<>();
                            for (Skill skill : batch) {
                                if (skill.getId() == null) {
                                    skill.setId(seq.incrementAndGet());
                                    store.add(skill);
                                }
                                saved.add(skill);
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
    void insertsAll22SkillsWhenEmptyAndIsIdempotent() {
        List<Skill> store = new ArrayList<>();
        DataSeeder seeder = new DataSeeder(null, null, null, inMemorySkillRepository(store), null, null, null);

        seeder.seedSkills();
        assertEquals(22, store.size());

        // Re-running inserts zero duplicates
        seeder.seedSkills();
        assertEquals(22, store.size());
    }

    @Test
    void insertsOnlyMissingSkillsAndPreservesExistingRecords() {
        List<Skill> store = new ArrayList<>();

        Skill java = new Skill("  java ", "Backend", 95, "☕");
        java.setId(1L);
        store.add(java);

        Skill gitLegacy = new Skill("Git", "Tools", 88, "🔀");
        gitLegacy.setId(2L);
        store.add(gitLegacy);

        Skill eclipse = new Skill("Eclipse", "Tools", 82, "🌑");
        eclipse.setId(3L);
        store.add(eclipse);

        DataSeeder seeder = new DataSeeder(null, null, null, inMemorySkillRepository(store), null, null, null);
        seeder.seedSkills();

        // 3 existing + 20 missing = 23 total (Java and Git not duplicated, Eclipse preserved)
        assertEquals(23, store.size());
        assertEquals(95, java.getProficiency());
        assertEquals("Tools", gitLegacy.getCategory());
        assertEquals("Eclipse", eclipse.getName());

        // Re-running inserts zero duplicates
        seeder.seedSkills();
        assertEquals(23, store.size());
    }
}
