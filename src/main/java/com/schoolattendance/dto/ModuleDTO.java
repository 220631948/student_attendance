package com.schoolattendance.dto;

/**
 * DTO for Module entity.
 * Design Pattern: Builder Pattern.
 */
public class ModuleDTO {
    private String moduleCode;
    private String moduleName;
    private String description;

    private ModuleDTO(Builder builder) {
        this.moduleCode = builder.moduleCode;
        this.moduleName = builder.moduleName;
        this.description = builder.description;
    }

    public ModuleDTO() {} // For Jackson

    public String getModuleCode() { return moduleCode; }
    public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }
    public String getModuleName() { return moduleName; }
    public void setModuleName(String moduleName) { this.moduleName = moduleName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public static class Builder {
        private String moduleCode;
        private String moduleName;
        private String description;

        public Builder setModuleCode(String moduleCode) {
            this.moduleCode = moduleCode;
            return this;
        }

        public Builder setModuleName(String moduleName) {
            this.moduleName = moduleName;
            return this;
        }

        public Builder setDescription(String description) {
            this.description = description;
            return this;
        }

        public ModuleDTO build() {
            return new ModuleDTO(this);
        }
    }
}
