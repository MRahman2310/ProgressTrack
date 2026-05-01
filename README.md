Project Overview
TrackProgress ek full-stack web application hai jo teams ko unke projects aur tasks efficiently manage karne mein madad karti hai. Isme role-based access control (Admin/Member) aur interactive dashboard diya gaya hai.

Tech Stack
Backend: Spring Boot 4.0.6 (Java 21)

Security: Spring Security (Role-based Authentication)
Database: H2 In-Memory Database
ORM: Spring Data JPA (Hibernate)

Frontend: Thymeleaf, Bootstrap, HTML5/CSS3

Key Features
Authentication: Secure Login system.

Role-Based Access: Admin can manage projects; Members can track assigned tasks
Dashboard: Visual representation of Total Projects, Pending Tasks, and Completed Tasks.

Database Integration: Automatic table creation and data persistence during runtime.

How to Run the Project
Extract the Zip: Download aur extract karein TrackProgress.zip file ko.

Open in STS/IntelliJ: Project ko Maven project ki tarah import karein.

Run Application: TrackProgressApplication.java file par right-click karke Run As > Spring Boot App karein.

Access in Browser: Browser mein jayein aur type karein: http://localhost:4591/login.

Test Credentials (Pre-loaded)
Username: motiur

Password: motiur123
(Note: Ye user DataInitializer class ke through automatically database mein create ho jata hai project start hote hi.)
