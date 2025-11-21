# Skill Forge - Learning Management System

## Project Overview

Skill Forge is a comprehensive Java Swing application implementing a complete learning management system with three user roles (Admin, Instructor, Student). The system features course creation, quiz assessments, progress tracking, and certificate generation, built using MVC architecture with JSON file-based persistence.

## Features

### For Students
- Browse and enroll in approved courses
- Access course lessons and materials
- Take quizzes and track progress
- Earn certificates upon course completion

### For Instructors
- Create and manage courses
- Add lessons and quizzes
- View student performance analytics
- Track student progress

### For Administrators
- Approve or reject instructor courses
- Manage users and system settings
- View system-wide statistics
- Monitor platform activity

## Technical Stack

- **Language:** Java 11+
- **Build Tool:** Maven
- **UI Framework:** Java Swing
- **Data Storage:** JSON files (Gson)
- **Charts:** JFreeChart 1.5.3
- **Testing:** JUnit 5

## Prerequisites

- Java Development Kit (JDK) 11 or higher
- Maven 3.6 or higher
- Git (for version control)

## Project Structure

```
skill-forge/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── skillforge/
│   │   │           ├── controller/    # Controllers for MVC
│   │   │           ├── dao/           # Data Access Objects
│   │   │           ├── model/         # Domain models
│   │   │           ├── service/       # Business logic
│   │   │           ├── util/          # Utility classes
│   │   │           ├── view/          # Swing UI components
│   │   │           └── Main.java      # Application entry point
│   │   └── resources/                 # Configuration files
│   └── test/
│       └── java/                      # Unit tests
├── data/                              # JSON database files
├── pom.xml                            # Maven configuration
├── .gitignore                         # Git ignore rules
└── README.md                          # This file
```

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd skill-forge
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn exec:java -Dexec.mainClass="com.skillforge.Main"
```

Or run the compiled JAR:

```bash
java -jar target/skill-forge-1.0.0-jar-with-dependencies.jar
```

### 4. Run Tests

```bash
mvn test
```

## Default Credentials

### Administrator
- **Email:** admin@skillforge.com
- **Password:** Admin@123

## Data Storage

The application uses JSON files for data persistence, located in the `data/` directory:

- `users.json` - User accounts (students, instructors, admins)
- `courses.json` - Course information and lessons
- `certificates.json` - Generated certificates

**Note:** These files are created automatically on first run.

## Development

### Package Structure

- **com.skillforge.model** - Domain models (User, Course, Lesson, Quiz, etc.)
- **com.skillforge.view** - Swing UI components (Frames, Panels, Dialogs)
- **com.skillforge.controller** - Controllers handling UI logic
- **com.skillforge.service** - Business logic services
- **com.skillforge.dao** - Data access layer for JSON persistence
- **com.skillforge.util** - Utility classes (Security, Validation, etc.)

### Adding Dependencies

Add dependencies to `pom.xml` under the `<dependencies>` section:

```xml
<dependency>
    <groupId>group-id</groupId>
    <artifactId>artifact-id</artifactId>
    <version>version</version>
</dependency>
```

Then run `mvn clean install` to download the new dependencies.

## Troubleshooting

### Issue: "Java version not found"
**Solution:** Ensure JDK 11+ is installed and `JAVA_HOME` is set correctly.

### Issue: "Maven command not found"
**Solution:** Install Maven and add it to your system PATH.

### Issue: "JSON file not found"
**Solution:** The `data/` directory and files are created automatically. Ensure the application has write permissions.

### Issue: "Dependencies not downloading"
**Solution:** Run `mvn clean install -U` to force update dependencies.

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is developed for educational purposes.

## Contact

For questions or support, please contact the development team.

---

**Version:** 1.0.0  
**Last Updated:** 2025  
**Status:** In Development
