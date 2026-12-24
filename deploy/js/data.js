/* ==========================================
   Vikram Portfolio - Embedded Data
   All portfolio data is stored here instead of a backend API.
   To update your portfolio, just edit this file!
   ========================================== */

const PORTFOLIO_DATA = {

    // ==========================================
    // Profile Information
    // ==========================================
    profile: {
        name: 'Vikram S',
        title: 'Cloud Computing Enthusiast',
        bio: "Hi, I'm Vikram! 👋 I'm passionate about cloud computing and building reliable, scalable infrastructure solutions. I have hands-on experience with AWS services, including EC2, S3, IAM, and VPC, along with Linux fundamentals. I enjoy exploring cloud technologies, deploying applications, understanding infrastructure, and solving real-world technical challenges. I'm continuously developing my skills in cloud computing and infrastructure management.",
        imageUrl: '',
        email: 'vikramsaravanan12345@gmail.com',
        phone: '+91 8754062289',
        github: 'https://github.com/vikram5425',
        linkedin: 'https://linkedin.com/in/vikram-s-saravanan',
        resumeUrl: '#'
    },

    // ==========================================
    // Projects
    // ==========================================
    projects: [
        {
            id: 1,
            title: 'Student Management System',
            description: 'A comprehensive system for managing student records with full CRUD functionality and MySQL database integration.',
            techStack: 'Java, Spring Boot, MySQL, HTML, CSS, JavaScript',
            features: 'Add Students|Update Students|Delete Students|Search Students|MySQL Database Integration',
            imageUrl: '',
            liveUrl: '#',
            githubUrl: 'https://github.com/vikram5425/student-management-system'
        },
        {
            id: 2,
            title: 'Student Grade Management System',
            description: 'An application for managing student grades with automated GPA calculation and performance analysis.',
            techStack: 'Java, JDBC, MySQL',
            features: 'Grade Calculation|GPA Calculation|Performance Analysis|Result Generation',
            imageUrl: '',
            liveUrl: '#',
            githubUrl: 'https://github.com/vikram5425/student-grade-management-system'
        }
    ],

    // ==========================================
    // Skills
    // ==========================================
    skills: [
        // Cloud & Infrastructure
        { id: 1, name: 'AWS EC2', category: 'Cloud & Infrastructure', proficiency: 75, icon: '🖥️' },
        { id: 2, name: 'AWS S3', category: 'Cloud & Infrastructure', proficiency: 78, icon: '🪣' },
        { id: 3, name: 'AWS IAM', category: 'Cloud & Infrastructure', proficiency: 72, icon: '🔐' },
        { id: 4, name: 'AWS VPC', category: 'Cloud & Infrastructure', proficiency: 70, icon: '🌐' },
        // Backend
        { id: 5, name: 'Java', category: 'Backend', proficiency: 92, icon: '☕' },
        { id: 6, name: 'Spring Boot', category: 'Backend', proficiency: 85, icon: '🍃' },
        { id: 7, name: 'Hibernate', category: 'Backend', proficiency: 80, icon: '🔄' },
        { id: 8, name: 'JPA', category: 'Backend', proficiency: 80, icon: '📦' },
        // Database
        { id: 9, name: 'MySQL', category: 'Database', proficiency: 88, icon: '🗄️' },
        { id: 10, name: 'SQL', category: 'Database', proficiency: 90, icon: '📊' },
        { id: 11, name: 'PostgreSQL', category: 'Database', proficiency: 75, icon: '🐘' },
        // Operating Systems & Networking
        { id: 12, name: 'Linux', category: 'Operating Systems & Networking', proficiency: 75, icon: '🐧' },
        { id: 13, name: 'Computer Networking', category: 'Operating Systems & Networking', proficiency: 72, icon: '🔌' },
        { id: 14, name: 'Apache', category: 'Operating Systems & Networking', proficiency: 65, icon: '🪶' },
        // Frontend
        { id: 15, name: 'HTML', category: 'Frontend', proficiency: 90, icon: '🌐' },
        { id: 16, name: 'CSS', category: 'Frontend', proficiency: 85, icon: '🎨' },
        { id: 17, name: 'JavaScript', category: 'Frontend', proficiency: 80, icon: '⚡' },
        { id: 18, name: 'Bootstrap', category: 'Frontend', proficiency: 75, icon: '📱' },
        // Tools & Technologies
        { id: 19, name: 'Git', category: 'Tools & Technologies', proficiency: 85, icon: '🔀' },
        { id: 20, name: 'GitHub', category: 'Tools & Technologies', proficiency: 88, icon: '🐙' },
        { id: 21, name: 'Maven', category: 'Tools & Technologies', proficiency: 75, icon: '📦' },
        { id: 22, name: 'VS Code', category: 'Tools & Technologies', proficiency: 90, icon: '💻' },
        { id: 23, name: 'Eclipse', category: 'Tools & Technologies', proficiency: 82, icon: '🌑' },
        { id: 24, name: 'cursor', category: 'Tools & Technologies', proficiency: 80, icon: '🧠' }
    ],

    // ==========================================
    // Experience
    // ==========================================
    experience: [
        {
            id: 1,
            title: 'Java Full Stack Intern',
            company: 'Edu Tantr (VDT Edu Tantr Ventures Pvt. Ltd.), Bengaluru',
            duration: 'Jan – Mar 2026 (3 Months)',
            responsibilities: 'Completed an intensive offline Java Full Stack program covering Spring Boot, REST API development, and frontend basics in a professional environment; organisation is AICTE-recognised and ISO 21001:2018 certified.|Gained hands-on exposure to full-stack project workflows, Git-based version control, and collaborative development.',
            type: 'Internship',
            certificateUrl: 'https://drive.google.com/file/d/1ZjV3xuulbBecSRZKY5PAoqWQWV1qcUMR/view?usp=drivesdk'
        },
        {
            id: 2,
            title: 'Java Development Intern',
            company: 'Cognifyz Technologies',
            duration: 'Jan – Feb 2026',
            responsibilities: 'Completed Java Development Internship tasks focused on core Java programming and problem-solving.',
            type: 'Internship',
            certificateUrl: 'https://drive.google.com/file/d/1BRFWxfuLTAVOrpG4BSiDb_Mky9PVdLuc/view?usp=drivesdk'
        },
        {
            id: 3,
            title: 'Java Intern',
            company: 'V Net Technologies',
            duration: 'May – Jun 2026',
            responsibilities: 'Completed Java Internship training covering Java application development fundamentals.',
            type: 'Internship',
            certificateUrl: 'https://drive.google.com/file/d/1shpW95nSQiskmktOHQZyMVmazVF-QnK1/view?usp=drivesdk'
        },
        {
            id: 4,
            title: 'Java Full Stack Field Project',
            company: 'Sun Software Solutions',
            duration: '2025 · Grade A',
            responsibilities: 'Completed Java Full Stack Field Project training and earned Grade A.',
            type: 'Field Project',
            certificateUrl: 'https://drive.google.com/file/d/12r0AfMPuvUyi_p71ToeEqPdoF_xFXcv-/view?usp=drivesdk'
        }
    ],

    // ==========================================
    // Certificates
    // ==========================================
    certificates: [
        // Cloud & AI
        { id: 1, title: 'AWS Cloud Practitioner Essentials', issuer: 'AWS Training & Certification', date: 'Feb 2026', credentialId: '', category: 'Cloud & AI', credentialUrl: 'https://drive.google.com/file/d/1p8soLCT-T5ER2rL8BMoQEueKw_j_0iQB/view?usp=drivesdk', imageUrl: '' },
        { id: 2, title: 'Oracle Cloud Infrastructure 2025 Certified Foundations Associate', issuer: 'Oracle', date: 'Oct 2025', credentialId: '102415081OCI25FNDCFA', category: 'Cloud & AI', credentialUrl: 'https://drive.google.com/file/d/14sijLWekmWKRvivcUudwVu46MXbfcx5-/view?usp=drivesdk', imageUrl: '' },
        { id: 3, title: 'Oracle Cloud Infrastructure 2025 Certified Data Science Professional', issuer: 'Oracle', date: 'Oct 2025', credentialId: '102415081OCI25DSOCP', category: 'Cloud & AI', credentialUrl: 'https://drive.google.com/file/d/1bZG8XCdRuQjekCQuNA-xmcGnpF3Z5Ow_/view?usp=drivesdk', imageUrl: '' },
        { id: 4, title: 'Oracle Cloud Infrastructure 2025 Certified AI Foundations Associate', issuer: 'Oracle', date: 'Oct 2025', credentialId: '102415081OCI25AICFA', category: 'Cloud & AI', credentialUrl: 'https://drive.google.com/file/d/1xe0UDIKcaXnWwuma4saB_srRqEH7JNsl/view?usp=drivesdk', imageUrl: '' },
        { id: 5, title: 'Databricks Accredited AI Agent Fundamentals', issuer: 'Databricks Academy', date: 'Dec 2025', credentialId: '', category: 'Cloud & AI', credentialUrl: 'https://drive.google.com/file/d/1DesEIIGg5cKSCnN01tnaRtsx3zfGvk0s/view?usp=drivesdk', imageUrl: '' },

        // Backend, Databases & Core Tech
        { id: 6, title: 'Monitoring MongoDB with Built-in Tools', issuer: 'MongoDB', date: 'Apr 2026', credentialId: '', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://www.credly.com/badges/96a8460d-5cf1-499e-90fe-89fb6e4e28d5', imageUrl: '' },
        { id: 7, title: 'Java (Basic) Skill Certification', issuer: 'HackerRank', date: 'Mar 2026', credentialId: '4F9FEB7437DD', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://drive.google.com/file/d/12lFDJ1nYYNYr4W4cgcpNtO74n_dOIaVJ/view?usp=drivesdk', imageUrl: '' },
        { id: 8, title: 'Java Certification Course', issuer: 'Intellipaat Academy', date: 'Jun 2026', credentialId: '31679-927-298450', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://drive.google.com/file/d/13kyxvQQvngXtEeEHWTbiqe32C7LtROJj/view?usp=drivesdk', imageUrl: '' },
        { id: 9, title: 'Introduction to Transact-SQL', issuer: 'Microsoft Learn', date: 'Dec 2025', credentialId: '', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://drive.google.com/file/d/1cORJ_keHJFhdVWWMPm0qS-YjvM01Nug-/view?usp=drivesdk', imageUrl: '' },
        { id: 10, title: 'Introduction to Data Science', issuer: 'Cisco Networking Academy', date: 'Feb 2026', credentialId: '', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://drive.google.com/file/d/198WSypXlW9Eyaqvs41-ijwLH6fyLx0Tf/view?usp=drivesdk', imageUrl: '' },
        { id: 11, title: 'Software Engineering Job Simulation', issuer: 'Accenture / Forage', date: 'May 2025', credentialId: '', category: 'Backend, Databases & Core Tech', credentialUrl: 'https://drive.google.com/file/d/1mztG1QzwrJRu4SCApHJqrL_OOTdKIxGL/view?usp=drivesdk', imageUrl: '' }
    ],

    // ==========================================
    // Education
    // ==========================================
    education: [
        {
            id: 1,
            degree: 'B.Sc Computer Science',
            institution: 'Dr. SNS Rajalakshmi Arts and Science College',
            cgpa: '8.9/10',
            graduationYear: '2027 (Expected)',
            description: 'Pursuing Bachelor of Science in Computer Science with focus on Java Full Stack Development and Database Management.'
        }
    ]
};
