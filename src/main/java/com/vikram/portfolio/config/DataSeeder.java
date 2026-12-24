package com.vikram.portfolio.config;

import com.vikram.portfolio.model.About;
import com.vikram.portfolio.model.Certificate;
import com.vikram.portfolio.model.Education;
import com.vikram.portfolio.model.Experience;
import com.vikram.portfolio.model.Profile;
import com.vikram.portfolio.model.Project;
import com.vikram.portfolio.model.Skill;
import com.vikram.portfolio.repository.AboutRepository;
import com.vikram.portfolio.repository.CertificateRepository;
import com.vikram.portfolio.repository.EducationRepository;
import com.vikram.portfolio.repository.ExperienceRepository;
import com.vikram.portfolio.repository.ProfileRepository;
import com.vikram.portfolio.repository.ProjectRepository;
import com.vikram.portfolio.repository.SkillRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Seeds initial portfolio data asynchronously after ApplicationReadyEvent.
 * Idempotent: skips populated tables and, for skills and certificates, inserts
 * only missing entries (without overwriting populated fields or deleting existing
 * rows) to prevent duplicates and preserve admin-managed records.
 * Non-blocking: executes on a background daemon executor so container startup
 * and health checks complete immediately without timeouts.
 */
@Component
public class DataSeeder {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final ProfileRepository profileRepository;
    private final AboutRepository aboutRepository;
    private final ProjectRepository projectRepository;
    private final SkillRepository skillRepository;
    private final ExperienceRepository experienceRepository;
    private final CertificateRepository certificateRepository;
    private final EducationRepository educationRepository;

    public DataSeeder(ProfileRepository profileRepository,
                      AboutRepository aboutRepository,
                      ProjectRepository projectRepository,
                      SkillRepository skillRepository,
                      ExperienceRepository experienceRepository,
                      CertificateRepository certificateRepository,
                      EducationRepository educationRepository) {
        this.profileRepository = profileRepository;
        this.aboutRepository = aboutRepository;
        this.projectRepository = projectRepository;
        this.skillRepository = skillRepository;
        this.experienceRepository = experienceRepository;
        this.certificateRepository = certificateRepository;
        this.educationRepository = educationRepository;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        ExecutorService executor = Executors.newSingleThreadExecutor(r -> {
            Thread thread = new Thread(r, "portfolio-data-seeder");
            thread.setDaemon(true);
            return thread;
        });

        executor.submit(() -> {
            try {
                seedAll();
            } catch (Throwable t) {
                log.error("Unexpected error during portfolio data seeding: {}", t.getMessage(), t);
            } finally {
                executor.shutdown();
            }
        });
    }

    private void seedAll() {
        log.info("Starting background portfolio data seeding...");
        try {
            seedProfile();
        } catch (Exception e) {
            log.error("Failed to seed profile: {}", e.getMessage(), e);
        }
        try {
            seedAbout();
        } catch (Exception e) {
            log.error("Failed to seed about: {}", e.getMessage(), e);
        }
        try {
            seedProjects();
        } catch (Exception e) {
            log.error("Failed to seed projects: {}", e.getMessage(), e);
        }
        try {
            seedSkills();
        } catch (Exception e) {
            log.error("Failed to seed skills: {}", e.getMessage(), e);
        }
        try {
            seedExperience();
        } catch (Exception e) {
            log.error("Failed to seed experience: {}", e.getMessage(), e);
        }
        try {
            seedCertificates();
        } catch (Exception e) {
            log.error("Failed to seed certificates: {}", e.getMessage(), e);
        }
        try {
            seedEducation();
        } catch (Exception e) {
            log.error("Failed to seed education: {}", e.getMessage(), e);
        }
        log.info("Background portfolio data seeding process finished.");
    }

    private void seedProfile() {
        if (profileRepository.count() == 0) {
            Profile profile = new Profile(
                "Vikram S",
                "Cloud Computing Enthusiast",
                "Hi, I'm Vikram! 👋 I'm passionate about cloud computing and building reliable, scalable infrastructure solutions. I have hands-on experience with AWS services, including EC2, S3, IAM, and VPC, along with Linux fundamentals. I enjoy exploring cloud technologies, deploying applications, understanding infrastructure, and solving real-world technical challenges. I'm continuously developing my skills in cloud computing and infrastructure management.",
                "",
                "vikramsaravanan12345@gmail.com",
                "+91 8754062289",
                "https://github.com/vikram5425",
                "https://www.linkedin.com/in/vikram-s-saravanan",
                "https://drive.google.com/file/d/1S00uyu5FM_OJJs9fdMMw68AGpxlVz6yQ/view?usp=drive_link"
            );
            profileRepository.save(profile);
            log.info("Seeded initial profile data.");
        } else {
            log.info("Profile table already contains data; skipping seeding.");
        }
    }

    private void seedAbout() {
        if (aboutRepository.count() == 0) {
            About about = new About(
                "Cloud Computing & Engineering",
                "About Me",
                "I'm a B.Sc Computer Science student at Dr. SNS Rajalakshmi Arts and Science College focused on Cloud Computing and Cloud Engineering. I am building hands-on experience with AWS, Linux fundamentals, networking concepts, cloud infrastructure, cloud deployment, and automation to support reliable and scalable systems. Alongside my primary focus on cloud engineering, I also have foundational experience in Java Full Stack Development gained through my internship and academic projects.",
                "My goal is to launch my career as a Cloud Engineer where I can contribute to cloud infrastructure, deployment workflows, and practical problem-solving while continuing to strengthen my engineering skills. I enjoy learning modern cloud technologies, understanding how systems operate end to end, and growing through real-world challenges.",
                "Vikram S",
                "vikramsaravanan12345@gmail.com",
                "Tamil Nadu, India",
                "Open to Work"
            );
            aboutRepository.save(about);
            log.info("Seeded initial about data.");
        } else {
            log.info("About table already contains data; skipping seeding.");
        }
    }

    private void seedProjects() {
        if (projectRepository.count() == 0) {
            List<Project> projects = List.of(
                new Project(
                    "Student Management System",
                    "A comprehensive system for managing student records with full CRUD functionality and MySQL database integration.",
                    "Java, Spring Boot, MySQL, HTML, CSS, JavaScript",
                    "Add Students|Update Students|Delete Students|Search Students|MySQL Database Integration",
                    "",
                    "#",
                    "https://github.com/vikram/student-management-system"
                ),
                new Project(
                    "Student Grade Management System",
                    "An application for managing student grades with automated GPA calculation and performance analysis.",
                    "Java, JDBC, MySQL",
                    "Grade Calculation|GPA Calculation|Performance Analysis|Result Generation",
                    "",
                    "#",
                    "https://github.com/vikram/grade-management-system"
                )
            );
            projectRepository.saveAll(projects);
            log.info("Seeded initial projects data ({} records).", projects.size());
        } else {
            log.info("Projects table already contains data; skipping seeding.");
        }
    }

    void seedSkills() {
        List<Skill> seedSkills = List.of(
            // Cloud & Infrastructure
            new Skill("AWS EC2", "Cloud & Infrastructure", 75, "🖥️"),
            new Skill("AWS S3", "Cloud & Infrastructure", 78, "🪣"),
            new Skill("AWS IAM", "Cloud & Infrastructure", 72, "🔐"),
            new Skill("AWS VPC", "Cloud & Infrastructure", 70, "🌐"),

            // Backend
            new Skill("Java", "Backend", 92, "☕"),
            new Skill("Spring Boot", "Backend", 85, "🍃"),
            new Skill("Hibernate", "Backend", 80, "🔄"),
            new Skill("JPA", "Backend", 80, "📦"),

            // Database
            new Skill("MySQL", "Database", 88, "🗄️"),
            new Skill("SQL", "Database", 90, "📊"),
            new Skill("PostgreSQL", "Database", 75, "🐘"),

            // Operating Systems & Networking
            new Skill("Linux", "Operating Systems & Networking", 75, "🐧"),
            new Skill("Computer Networking", "Operating Systems & Networking", 72, "🔌"),
            new Skill("Apache", "Operating Systems & Networking", 65, "🪶"),

            // Frontend
            new Skill("HTML", "Frontend", 90, "🌐"),
            new Skill("CSS", "Frontend", 70, "🎨"),
            new Skill("JavaScript", "Frontend", 50, "⚡"),
            new Skill("Bootstrap", "Frontend", 45, "📱"),

            // Tools & Technologies
            new Skill("Git", "Tools & Technologies", 85, "🔀"),
            new Skill("GitHub", "Tools & Technologies", 88, "🐙"),
            new Skill("Maven", "Tools & Technologies", 75, "📦"),
            new Skill("VS Code", "Tools & Technologies", 90, "💻")
        );

        List<Skill> existingSkills = skillRepository.findAll();
        Set<String> existingNames = new HashSet<>();
        for (Skill existing : existingSkills) {
            String normName = normalizeTitle(existing.getName());
            if (!normName.isEmpty()) {
                existingNames.add(normName);
            }
        }

        List<Skill> toInsert = new ArrayList<>();
        for (Skill seed : seedSkills) {
            String normName = normalizeTitle(seed.getName());
            if (normName.isEmpty() || existingNames.contains(normName)) {
                continue;
            }
            toInsert.add(seed);
            existingNames.add(normName);
        }

        if (!toInsert.isEmpty()) {
            skillRepository.saveAll(toInsert);
            log.info("Seeded {} missing skill(s) (existing before seed: {}).",
                    toInsert.size(), existingSkills.size());
        } else {
            log.info("All {} seeded skills already exist; no new skills inserted.",
                    seedSkills.size());
        }
    }

    private void seedExperience() {
        if (experienceRepository.count() == 0) {
            List<Experience> experiences = List.of(
                new Experience(
                    "Java Full Stack Intern",
                    "Edu Tantr (VDT Edu Tantr Ventures Pvt. Ltd.), Bengaluru",
                    "Jan – Mar 2026 (3 Months)",
                    "Completed an intensive offline Java Full Stack program covering Spring Boot, REST API development, and frontend basics in a professional environment; organisation is AICTE-recognised and ISO 21001:2018 certified.|Gained hands-on exposure to full-stack project workflows, Git-based version control, and collaborative development.",
                    "Internship",
                    "https://drive.google.com/file/d/1ZjV3xuulbBecSRZKY5PAoqWQWV1qcUMR/view?usp=drivesdk"
                ),
                new Experience(
                    "Java Development Intern",
                    "Cognifyz Technologies",
                    "Jan – Feb 2026",
                    "Completed Java Development Internship tasks focused on core Java programming and problem-solving.",
                    "Internship",
                    "https://drive.google.com/file/d/1BRFWxfuLTAVOrpG4BSiDb_Mky9PVdLuc/view?usp=drivesdk"
                ),
                new Experience(
                    "Java Intern",
                    "V Net Technologies",
                    "May – Jun 2026",
                    "Completed Java Internship training covering Java application development fundamentals.",
                    "Internship",
                    "https://drive.google.com/file/d/1shpW95nSQiskmktOHQZyMVmazVF-QnK1/view?usp=drivesdk"
                ),
                new Experience(
                    "Java Full Stack Field Project",
                    "Sun Software Solutions",
                    "2025 · Grade A",
                    "Completed Java Full Stack Field Project training and earned Grade A.",
                    "Field Project",
                    "https://drive.google.com/file/d/12r0AfMPuvUyi_p71ToeEqPdoF_xFXcv-/view?usp=drivesdk"
                )
            );
            experienceRepository.saveAll(experiences);
            log.info("Seeded initial experience data ({} records).", experiences.size());
        } else {
            log.info("Experience table already contains data; skipping seeding.");
        }
    }

    void seedCertificates() {
        List<Certificate> seedCertificates = List.of(
            // Cloud & AI
            new Certificate(
                "AWS Cloud Practitioner Essentials",
                "AWS Training & Certification",
                "Feb 2026",
                "https://drive.google.com/file/d/1p8soLCT-T5ER2rL8BMoQEueKw_j_0iQB/view?usp=drivesdk",
                "",
                "Cloud & AI",
                ""
            ),
            new Certificate(
                "Oracle Cloud Infrastructure 2025 Certified Foundations Associate",
                "Oracle",
                "Oct 2025",
                "https://drive.google.com/file/d/14sijLWekmWKRvivcUudwVu46MXbfcx5-/view?usp=drivesdk",
                "",
                "Cloud & AI",
                "102415081OCI25FNDCFA"
            ),
            new Certificate(
                "Oracle Cloud Infrastructure 2025 Certified Data Science Professional",
                "Oracle",
                "Oct 2025",
                "https://drive.google.com/file/d/1bZG8XCdRuQjekCQuNA-xmcGnpF3Z5Ow_/view?usp=drivesdk",
                "",
                "Cloud & AI",
                "102415081OCI25DSOCP"
            ),
            new Certificate(
                "Oracle Cloud Infrastructure 2025 Certified AI Foundations Associate",
                "Oracle",
                "Oct 2025",
                "https://drive.google.com/file/d/1xe0UDIKcaXnWwuma4saB_srRqEH7JNsl/view?usp=drivesdk",
                "",
                "Cloud & AI",
                "102415081OCI25AICFA"
            ),
            new Certificate(
                "Databricks Accredited AI Agent Fundamentals",
                "Databricks Academy",
                "Dec 2025",
                "https://drive.google.com/file/d/1DesEIIGg5cKSCnN01tnaRtsx3zfGvk0s/view?usp=drivesdk",
                "",
                "Cloud & AI",
                ""
            ),

            // Backend, Databases & Core Tech
            new Certificate(
                "Monitoring MongoDB with Built-in Tools",
                "MongoDB",
                "Apr 2026",
                "https://www.credly.com/badges/96a8460d-5cf1-499e-90fe-89fb6e4e28d5",
                "",
                "Backend, Databases & Core Tech",
                ""
            ),
            new Certificate(
                "Java (Basic) Skill Certification",
                "HackerRank",
                "Mar 2026",
                "https://drive.google.com/file/d/12lFDJ1nYYNYr4W4cgcpNtO74n_dOIaVJ/view?usp=drivesdk",
                "",
                "Backend, Databases & Core Tech",
                "4F9FEB7437DD"
            ),
            new Certificate(
                "Java Certification Course",
                "Intellipaat Academy",
                "Jun 2026",
                "https://drive.google.com/file/d/13kyxvQQvngXtEeEHWTbiqe32C7LtROJj/view?usp=drivesdk",
                "",
                "Backend, Databases & Core Tech",
                "31679-927-298450"
            ),
            new Certificate(
                "Introduction to Transact-SQL",
                "Microsoft Learn",
                "Dec 2025",
                "https://drive.google.com/file/d/1cORJ_keHJFhdVWWMPm0qS-YjvM01Nug-/view?usp=drivesdk",
                "",
                "Backend, Databases & Core Tech",
                ""
            ),
            new Certificate(
                "Introduction to Data Science",
                "Cisco Networking Academy",
                "Feb 2026",
                "https://drive.google.com/file/d/198WSypXlW9Eyaqvs41-ijwLH6fyLx0Tf/view?usp=drivesdk",
                "",
                "Backend, Databases & Core Tech",
                ""
            ),
            new Certificate(
                "Software Engineering Job Simulation",
                "Accenture / Forage",
                "May 2025",
                "https://drive.google.com/file/d/1mztG1QzwrJRu4SCApHJqrL_OOTdKIxGL/view?usp=drivesdk",
                "",
                "Backend, Databases & Core Tech",
                ""
            )
        );

        List<Certificate> existingCertificates = certificateRepository.findAll();
        Map<String, Certificate> existingByTitle = new HashMap<>();
        Map<String, Certificate> existingByUrl = new HashMap<>();

        for (Certificate existing : existingCertificates) {
            String normTitle = normalizeTitle(existing.getTitle());
            if (!normTitle.isEmpty()) {
                existingByTitle.putIfAbsent(normTitle, existing);
            }
            String normUrl = normalizeCertificateUrl(existing.getCredentialUrl());
            if (!normUrl.isEmpty()) {
                existingByUrl.putIfAbsent(normUrl, existing);
            }
        }

        List<Certificate> toInsert = new ArrayList<>();
        List<Certificate> toBackfill = new ArrayList<>();
        Set<Certificate> queuedBackfill = new HashSet<>();

        for (Certificate seed : seedCertificates) {
            String normTitle = normalizeTitle(seed.getTitle());
            String normUrl = normalizeCertificateUrl(seed.getCredentialUrl());

            Certificate match = !normTitle.isEmpty() ? existingByTitle.get(normTitle) : null;
            if (match == null && !normUrl.isEmpty()) {
                match = existingByUrl.get(normUrl);
            }

            if (match != null) {
                boolean changed = false;
                if (isBlank(match.getCategory()) && !isBlank(seed.getCategory())) {
                    match.setCategory(seed.getCategory());
                    changed = true;
                }
                if (isBlank(match.getCredentialId()) && !isBlank(seed.getCredentialId())) {
                    match.setCredentialId(seed.getCredentialId());
                    changed = true;
                }
                if (changed && queuedBackfill.add(match)) {
                    toBackfill.add(match);
                }
                continue;
            }

            toInsert.add(seed);
            if (!normTitle.isEmpty()) {
                existingByTitle.put(normTitle, seed);
            }
            if (!normUrl.isEmpty()) {
                existingByUrl.put(normUrl, seed);
            }
        }

        if (!toBackfill.isEmpty()) {
            certificateRepository.saveAll(toBackfill);
            log.info("Backfilled missing metadata for {} existing certificate(s).", toBackfill.size());
        }

        if (!toInsert.isEmpty()) {
            certificateRepository.saveAll(toInsert);
            log.info("Seeded {} missing certificate(s) (existing before seed: {}).",
                    toInsert.size(), existingCertificates.size());
        } else {
            log.info("All {} seeded certificates already exist; no new certificates inserted.",
                    seedCertificates.size());
        }
    }

    private static String normalizeTitle(String title) {
        return title == null ? "" : title.trim().toLowerCase(Locale.ROOT);
    }

    private static String normalizeCertificateUrl(String url) {
        if (url == null) {
            return "";
        }
        String normalized = url.trim();
        if (normalized.isEmpty() || "#".equals(normalized)) {
            return "";
        }
        String lower = normalized.toLowerCase(Locale.ROOT);
        if (lower.startsWith("https://drive.google.com/file/d/")) {
            int queryIndex = lower.indexOf('?');
            if (queryIndex > 0) {
                lower = lower.substring(0, queryIndex);
            }
        }
        while (lower.endsWith("/")) {
            lower = lower.substring(0, lower.length() - 1);
        }
        return lower;
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private void seedEducation() {
        if (educationRepository.count() == 0) {
            Education edu = new Education(
                "B.Sc Computer Science",
                "Dr. SNS Rajalakshmi Arts and Science College",
                "8.4/10",
                "2027 (Expected)",
                "Pursuing Bachelor of Science in Computer Science with focus on Java Full Stack Development and Database Management."
            );
            educationRepository.save(edu);
            log.info("Seeded initial education data.");
        } else {
            log.info("Education table already contains data; skipping seeding.");
        }
    }
}
