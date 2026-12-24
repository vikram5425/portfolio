package com.vikram.portfolio;

import com.vikram.portfolio.controller.AboutController;
import com.vikram.portfolio.model.About;
import com.vikram.portfolio.repository.AboutRepository;
import com.vikram.portfolio.service.AboutService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AboutServiceAndControllerTest {

    private AboutRepository aboutRepository;
    private AboutService aboutService;
    private AboutController aboutController;
    private AtomicReference<About> stored;

    @BeforeEach
    void setUp() {
        aboutRepository = mock(AboutRepository.class);
        aboutService = new AboutService(aboutRepository);
        aboutController = new AboutController(aboutService);
        stored = new AtomicReference<>(null);

        when(aboutRepository.findFirstByOrderByIdAsc()).thenAnswer(inv -> Optional.ofNullable(stored.get()));
        when(aboutRepository.findById(any())).thenAnswer(inv -> {
            Long id = inv.getArgument(0);
            About current = stored.get();
            return (current != null && id.equals(current.getId())) ? Optional.of(current) : Optional.empty();
        });
        when(aboutRepository.save(any(About.class))).thenAnswer(inv -> {
            About a = inv.getArgument(0);
            if (a.getId() == null) {
                a.setId(1L);
            }
            stored.set(a);
            return a;
        });
    }

    private About sampleAbout(String subtitle, String heading, String email) {
        return new About(
                subtitle,
                heading,
                "First paragraph about cloud computing and AWS.",
                "Second paragraph with Cloud Engineer career goal.",
                "Vikram S",
                email,
                "Tamil Nadu, India",
                "Open to Work"
        );
    }

    @Test
    void getReturns404WhenEmpty() {
        ResponseEntity<About> response = aboutController.getAbout();
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }

    @Test
    void putAndPostUpdateSingleRecordWithoutDuplicates() {
        ResponseEntity<?> first = aboutController.updateAbout(
                sampleAbout("Cloud Computing & Engineering", "About Me", "vikramsaravanan12345@gmail.com"));
        assertEquals(HttpStatus.OK, first.getStatusCode());
        About created = (About) first.getBody();
        assertNotNull(created);
        assertEquals(1L, created.getId());

        ResponseEntity<?> second = aboutController.saveAbout(
                sampleAbout("AWS & Cloud Engineering", "About Vikram", "updated@example.com"));
        assertEquals(HttpStatus.OK, second.getStatusCode());
        About updated = (About) second.getBody();
        assertNotNull(updated);
        assertEquals(1L, updated.getId());
        assertEquals("AWS & Cloud Engineering", updated.getSubtitle());
        assertEquals("About Vikram", updated.getHeading());
        assertEquals("updated@example.com", updated.getEmail());

        ResponseEntity<About> fetched = aboutController.getAbout();
        assertEquals(HttpStatus.OK, fetched.getStatusCode());
        assertNotNull(fetched.getBody());
        assertEquals(1L, fetched.getBody().getId());
        assertEquals("About Vikram", fetched.getBody().getHeading());
    }

    @Test
    void updateByIdReturns404WhenMissingAnd200WhenFound() {
        ResponseEntity<?> missing = aboutController.updateAboutById(
                99L, sampleAbout("Sub", "Head", "a@b.com"));
        assertEquals(HttpStatus.NOT_FOUND, missing.getStatusCode());

        aboutController.updateAbout(sampleAbout("Initial", "About Me", "a@b.com"));
        ResponseEntity<?> ok = aboutController.updateAboutById(
                1L, sampleAbout("Updated Sub", "Updated Head", "b@c.com"));
        assertEquals(HttpStatus.OK, ok.getStatusCode());
        assertEquals("Updated Sub", ((About) ok.getBody()).getSubtitle());
    }

    @Test
    void validationRejectsBlankAndInvalidEmail() {
        ResponseEntity<?> blank = aboutController.updateAbout(sampleAbout("   ", "About Me", "a@b.com"));
        assertEquals(HttpStatus.BAD_REQUEST, blank.getStatusCode());

        ResponseEntity<?> badEmail = aboutController.updateAbout(sampleAbout("Sub", "About Me", "not-an-email"));
        assertEquals(HttpStatus.BAD_REQUEST, badEmail.getStatusCode());

        verify(aboutRepository, never()).save(any());
    }
}
