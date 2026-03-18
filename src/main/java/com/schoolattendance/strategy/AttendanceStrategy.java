package com.schoolattendance.strategy;

import com.schoolattendance.domain.Attendance;
import java.util.List;

public interface AttendanceStrategy {
    double calculate(List<Attendance> attendanceList);
}
