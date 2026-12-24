package com.vikram.portfolio.model;

import jakarta.persistence.*;

@Entity
@Table(name = "about")
public class About {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subtitle;

    private String heading;

    @Column(length = 2000)
    private String firstParagraph;

    @Column(length = 2000)
    private String secondParagraph;

    private String name;

    private String email;

    private String location;

    private String availabilityStatus;

    // Constructors
    public About() {}

    public About(String subtitle, String heading, String firstParagraph, String secondParagraph,
                 String name, String email, String location, String availabilityStatus) {
        this.subtitle = subtitle;
        this.heading = heading;
        this.firstParagraph = firstParagraph;
        this.secondParagraph = secondParagraph;
        this.name = name;
        this.email = email;
        this.location = location;
        this.availabilityStatus = availabilityStatus;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getHeading() { return heading; }
    public void setHeading(String heading) { this.heading = heading; }

    public String getFirstParagraph() { return firstParagraph; }
    public void setFirstParagraph(String firstParagraph) { this.firstParagraph = firstParagraph; }

    public String getSecondParagraph() { return secondParagraph; }
    public void setSecondParagraph(String secondParagraph) { this.secondParagraph = secondParagraph; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(String availabilityStatus) { this.availabilityStatus = availabilityStatus; }
}
