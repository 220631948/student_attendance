package com.schoolattendance.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Module {
    @Id
    private final String moduleCode;
    private final String moduleName;
    private final String description;

    // JPA requires a no-arg constructor
    protected Module() {
        this.moduleCode = null;
        this.moduleName = null;
        this.description = null;
    }

    private Module(Builder builder) {
        this.moduleCode = builder.moduleCode;
        this.moduleName = builder.moduleName;
        this.description = builder.description;
    }

    public String getModuleCode() { return moduleCode; }
    public String getModuleName() { return moduleName; }
    public String getDescription() { return description; }

    @Override
    public String toString() {
        return "Module{" +
                "moduleCode='" + moduleCode + '\'' +
                ", moduleName='" + moduleName + '\'' +
                ", description='" + description + '\'' +
                '}';
    }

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

        public Builder copy(Module module) {
            this.moduleCode = module.moduleCode;
            this.moduleName = module.moduleName;
            this.description = module.description;
            return this;
        }

        public Module build() {
            return new Module(this);
        }
    }
}
