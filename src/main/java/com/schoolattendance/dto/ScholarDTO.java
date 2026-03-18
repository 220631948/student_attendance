package com.schoolattendance.dto;

/**
 * DTO for Scholar entity.
 */
public class ScholarDTO {
    private String cemisNumber;
    private String firstName;
    private String lastName;
    private String grade;
    private String email;
    private byte[] photo;

    private ScholarDTO(Builder builder) {
        this.cemisNumber = builder.cemisNumber;
        this.firstName = builder.firstName;
        this.lastName = builder.lastName;
        this.grade = builder.grade;
        this.email = builder.email;
        this.photo = builder.photo;
    }

    public ScholarDTO() {} // For Jackson

    public String getCemisNumber() { return cemisNumber; }
    public void setCemisNumber(String cemisNumber) { this.cemisNumber = cemisNumber; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public byte[] getPhoto() { return photo; }
    public void setPhoto(byte[] photo) { this.photo = photo; }

    public static class Builder {
        private String cemisNumber;
        private String firstName;
        private String lastName;
        private String grade;
        private String email;
        private byte[] photo;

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

        public ScholarDTO build() {
            return new ScholarDTO(this);
        }
    }
}
