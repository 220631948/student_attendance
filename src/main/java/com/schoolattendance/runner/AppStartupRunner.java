package com.schoolattendance.runner;

import com.schoolattendance.domain.AttendanceStatus;
import com.schoolattendance.domain.Role;
import com.schoolattendance.domain.Scholar;
import com.schoolattendance.domain.Module;
import com.schoolattendance.facade.DetentionFacade;
import com.schoolattendance.factory.AttendanceFactory;
import com.schoolattendance.factory.ModuleFactory;
import com.schoolattendance.factory.ScholarFactory;
import com.schoolattendance.factory.UserFactory;
import com.schoolattendance.repository.DetentionRepository;
import com.schoolattendance.repository.UserRepository;
import com.schoolattendance.service.AttendanceService;
import com.schoolattendance.service.ModuleService;
import com.schoolattendance.service.ScholarService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;

/**
 * CommandLineRunner for seeding the database with realistic primary school data.
 * SOLID Principle: Single Responsibility (SRP) - handles startup data seeding only.
 * Design Pattern: Command Pattern (via Spring's CommandLineRunner) - executes logic on app startup.
 */
@Component
public class AppStartupRunner implements CommandLineRunner {
    private static final Logger logger = LoggerFactory.getLogger(AppStartupRunner.class);

    private final AttendanceService attendanceService;
    private final ScholarService scholarService;
    private final ModuleService moduleService;
    private final UserRepository userRepository;
    private final DetentionRepository detentionRepository;
    private final DetentionFacade detentionFacade;
    private final PasswordEncoder passwordEncoder;
    private final Random random = new Random();

    public AppStartupRunner(AttendanceService attendanceService,
                            ScholarService scholarService,
                            ModuleService moduleService,
                            UserRepository userRepository,
                            DetentionRepository detentionRepository,
                            DetentionFacade detentionFacade,
                            PasswordEncoder passwordEncoder) {
        this.attendanceService = attendanceService;
        this.scholarService = scholarService;
        this.moduleService = moduleService;
        this.userRepository = userRepository;
        this.detentionRepository = detentionRepository;
        this.detentionFacade = detentionFacade;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Use system authentication to bypass @PreAuthorize for startup tasks
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("system", null,
                        AuthorityUtils.createAuthorityList("ROLE_ADMIN"))
        );

        try {
            seedUsers();
            seedModules();
            seedScholars();
            seedAttendance();
            seedDetentions();

            logger.info("Database seeding completed successfully.");
        } catch (Exception e) {
            logger.error("Error during database seeding: {}", e.getMessage(), e);
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    private void seedUsers() {
        if (userRepository.count() == 0) {
            logger.info("Seeding users (Admin + 3 Teachers)...");
            userRepository.save(UserFactory.createUser("admin", "admin123", Role.ADMIN, passwordEncoder));
            userRepository.save(UserFactory.createUser("teacher1", "teacher123", Role.TEACHER, passwordEncoder));
            userRepository.save(UserFactory.createUser("teacher2", "teacher123", Role.TEACHER, passwordEncoder));
            userRepository.save(UserFactory.createUser("teacher3", "teacher123", Role.TEACHER, passwordEncoder));
        }
    }

    private void seedModules() {
        if (moduleService.findAll().isEmpty()) {
            logger.info("Seeding academic modules...");
            String[][] modules = {
                    {"ENG101", "English Language Arts", "Foundational literacy skills for Grade 1-3"},
                    {"MATH101", "Mathematics", "Basic arithmetic and number sense"},
                    {"SCI101", "Natural Sciences", "Exploring the natural world and basic life sciences"},
                    {"SS101", "Social Sciences", "Introduction to history and geography"},
                    {"EMS101", "Economic & Management Sciences", "Introduction to financial literacy (Grade 7)"},
                    {"LO101", "Life Orientation", "Personal, social and physical development"},
                    {"ARTS101", "Creative Arts", "Visual arts, music, dance and drama"}
            };

            for (String[] m : modules) {
                moduleService.save(ModuleFactory.createModule(m[0], m[1], m[2]));
            }
        }
    }

    private void seedScholars() {
        if (scholarService.count() == 0) {
            logger.info("Seeding 25+ scholars for Grades 1-7...");
            String[] firstNames = {"John", "Jane", "Sibu", "Tariq", "Fatima", "Liam", "Emma", "Noah", "Olivia", "James", "Sophia", "Zubair", "Amira", "Thandi", "Kabelo", "Sarah", "David", "Grace", "Samuel", "Chloe", "Zoe", "Musa", "Naledi", "Lerato", "Pieter", "Anika", "Johannes", "Zinhle"};
            String[] lastNames = {"Smith", "Doe", "Zuma", "Khan", "Williams", "Muller", "Johnson", "Brown", "Jones", "Garcia", "Miller", "Davis", "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez", "Wilson", "Anderson", "Thomas", "Taylor", "Moore", "Jackson", "Martin", "Lee", "Perez", "Thompson", "White"};

            for (int i = 1; i <= 28; i++) {
                String cemis = String.format("CEMIS%03d", i);
                String firstName = firstNames[i - 1];
                String lastName = lastNames[i - 1];
                String grade = "Grade " + (1 + (i % 7)); // Distribute across Grades 1-7
                String email = firstName.toLowerCase() + "." + lastName.toLowerCase() + "@primary.edu.za";

                scholarService.save(ScholarFactory.createScholar(cemis, firstName, lastName, grade, email, null));
            }
        }
    }

    private void seedAttendance() {
        if (attendanceService.getAllAttendance().isEmpty()) {
            logger.info("Seeding sample attendance records for the last 5 days...");
            List<Scholar> scholars = scholarService.findAll();
            LocalDate today = LocalDate.now();

            for (int d = 0; d < 5; d++) {
                LocalDate date = today.minusDays(d);
                // Skip weekends
                if (date.getDayOfWeek().getValue() > 5) continue;

                for (Scholar scholar : scholars) {
                    // Random status distribution: 85% Present, 10% Late, 5% Absent
                    int r = random.nextInt(100);
                    AttendanceStatus status;
                    String reason = null;

                    if (r < 85) {
                        status = AttendanceStatus.PRESENT;
                    } else if (r < 95) {
                        status = AttendanceStatus.LATE;
                        reason = "Late for school due to transport";
                    } else {
                        status = AttendanceStatus.ABSENT;
                        reason = "Family emergency or sickness";
                    }

                    attendanceService.save(AttendanceFactory.createAttendance(
                            UUID.randomUUID().toString(),
                            scholar,
                            date,
                            LocalTime.of(8, random.nextInt(30)), // Arrival time around 8:00
                            reason,
                            status
                    ));
                }
            }
        }
    }

    private void seedDetentions() {
        if (detentionRepository.count() == 0) {
            logger.info("Processing detention eligibility for scholars...");
            List<Scholar> scholars = scholarService.findAll();
            for (Scholar scholar : scholars) {
                detentionFacade.processDetentionEligibility(scholar);
            }
        }
    }
}
