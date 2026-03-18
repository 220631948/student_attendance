package com.schoolattendance.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Lob;
import java.util.regex.Pattern;
import com.schoolattendance.util.Helper;

/**
 * Scholar domain entity representing a student in the system.
 * SOLID Principle: Single Responsibility (SRP) - this class represents only scholar state and basic validation.
 * Design Pattern: Builder Pattern - used for entity creation with mandatory attribute validation.
 */
@Entity
public class Scholar {
    @Id
    @Column(length = 20)
    private final String cemisNumber;
    private final String firstName;
    private final String lastName;
    private final String grade;
    private final String email;

    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private final byte[] photo;

    // JPA requires a no-arg constructor
    protected Scholar() {
        this.cemisNumber = null;
        this.firstName = null;
        this.lastName = null;
        this.grade = null;
        this.email = null;
        this.photo = null;
    }

    private Scholar(Builder builder) {
        this.cemisNumber = builder.cemisNumber;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.grade = builder.grade;
        this.email = builder.email;
        this.photo = builder.photo;
    }

    public String getCemisNumber() { return cemisNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getGrade() { return grade; }
    public String getEmail() { return email; }
    public byte[] getPhoto() { return photo; }

    @Override
    public String toString() {
        return "Scholar{" +
                "cemisNumber='" + cemisNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", grade='" + grade + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public static class Builder {
        private String cemisNumber;
        private String firstName;
        private String lastName;
        private String grade;
        private String email;
        private byte[] photo;

        private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$");

        public Builder setCemisNumber(String cemisNumber) {
            this.cemisNumber = cemisNumber;
            return this;
        }

        public Builder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder setGrade(String grade) {
            this.grade = grade;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Builder setPhoto(byte[] photo) {
            this.photo = photo;
            return this;
        }

        public Scholar build() {
            validate();
            return new Scholar(this);
        }

        private void validate() {
            if (Helper.isNullOrEmpty(cemisNumber)) {
                throw new IllegalArgumentException("cemisNumber is mandatory");
            }
            if (Helper.isNullOrEmpty(firstName)) {
                throw new IllegalArgumentException("firstName is mandatory");
            }
            if (Helper.isNullOrEmpty(lastName)) {
                throw new IllegalArgumentException("lastName is mandatory");
            }
            if (Helper.isNullOrEmpty(grade)) {
                throw new IllegalArgumentException("grade is mandatory");
            }
            if (Helper.isNullOrEmpty(email)) {
                throw new IllegalArgumentException("email is mandatory");
            }
            if (!EMAIL_PATTERN.matcher(email).matches()) {
                throw new IllegalArgumentException("invalid email format");
            }
        }

        public Builder copy(Scholar scholar) {
            this.cemisNumber = scholar.cemisNumber;
            this.firstName = scholar.firstName;
            this.lastName = scholar.lastName;
            this.grade = scholar.grade;
            this.email = scholar.email;
            this.photo = scholar.photo;
            return this;
        }
    }
}
