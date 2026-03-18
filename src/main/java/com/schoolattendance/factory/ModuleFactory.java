package com.schoolattendance.factory;

import com.schoolattendance.domain.Module;
import com.schoolattendance.util.Helper;

public class ModuleFactory {
    public static Module createModule(String moduleCode, String moduleName, String description) {
        if (Helper.isNullOrEmpty(moduleCode)) {
            throw new IllegalArgumentException("Module Code is mandatory");
        }
        if (Helper.isNullOrEmpty(moduleName)) {
            throw new IllegalArgumentException("Module Name is mandatory");
        }

        return new Module.Builder()
                .setModuleCode(moduleCode)
                .setModuleName(moduleName)
                .setDescription(description)
                .build();
    }
}
