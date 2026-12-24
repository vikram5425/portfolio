package com.vikram.portfolio.service;

import com.vikram.portfolio.model.About;
import com.vikram.portfolio.repository.AboutRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class AboutService {

    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final int MAX_SHORT_LENGTH = 255;
    private static final int MAX_PARAGRAPH_LENGTH = 2000;

    private final AboutRepository aboutRepository;

    public AboutService(AboutRepository aboutRepository) {
        this.aboutRepository = aboutRepository;
    }

    public Optional<About> getAbout() {
        return aboutRepository.findFirstByOrderByIdAsc();
    }

    @Transactional
    public About saveOrUpdateAbout(About details) {
        About sanitized = validateAndSanitize(details);

        // Always update the existing singleton record to prevent duplicate rows
        About target = aboutRepository.findFirstByOrderByIdAsc().orElseGet(About::new);
        applyFields(target, sanitized);
        return aboutRepository.save(target);
    }

    @Transactional
    public Optional<About> updateAboutById(Long id, About details) {
        About sanitized = validateAndSanitize(details);

        return aboutRepository.findById(id).map(existing -> {
            applyFields(existing, sanitized);
            return aboutRepository.save(existing);
        });
    }

    private void applyFields(About target, About source) {
        target.setSubtitle(source.getSubtitle());
        target.setHeading(source.getHeading());
        target.setFirstParagraph(source.getFirstParagraph());
        target.setSecondParagraph(source.getSecondParagraph());
        target.setName(source.getName());
        target.setEmail(source.getEmail());
        target.setLocation(source.getLocation());
        target.setAvailabilityStatus(source.getAvailabilityStatus());
    }

    private About validateAndSanitize(About details) {
        if (details == null) {
            throw new IllegalArgumentException("About details cannot be empty.");
        }

        String subtitle = requireText(details.getSubtitle(), "Section Subtitle", MAX_SHORT_LENGTH);
        String heading = requireText(details.getHeading(), "Section Heading", MAX_SHORT_LENGTH);
        String firstParagraph = requireText(details.getFirstParagraph(), "First Paragraph", MAX_PARAGRAPH_LENGTH);
        String secondParagraph = requireText(details.getSecondParagraph(), "Second Paragraph", MAX_PARAGRAPH_LENGTH);
        String name = requireText(details.getName(), "Name", MAX_SHORT_LENGTH);
        String email = requireText(details.getEmail(), "Email", MAX_SHORT_LENGTH);
        String location = requireText(details.getLocation(), "Location", MAX_SHORT_LENGTH);
        String availabilityStatus = requireText(details.getAvailabilityStatus(), "Availability Status", MAX_SHORT_LENGTH);

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }

        return new About(subtitle, heading, firstParagraph, secondParagraph, name, email, location, availabilityStatus);
    }

    private String requireText(String value, String fieldName, int maxLength) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " is required.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new IllegalArgumentException(fieldName + " must be " + maxLength + " characters or fewer.");
        }
        return trimmed;
    }
}
