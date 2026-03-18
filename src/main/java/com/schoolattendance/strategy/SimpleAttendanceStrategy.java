package com.schoolattendance.strategy;

import com.schoolattendance.domain.Attendance;
import com.schoolattendance.domain.AttendanceStatus;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class SimpleAttendanceStrategy implements AttendanceStrategy {
    @Override
    public double calculate(List<Attendance> attendanceList) {
        if (attendanceList == null || attendanceList.isEmpty()) {
            return 0.0;
        }

        double score = 0.0;
        for (Attendance attendance : attendanceList) {
            if (attendance.getStatus() == AttendanceStatus.PRESENT) {
                score += 1.0;
            } else if (attendance.getStatus() == AttendanceStatus.LATE) {
                score += 0.5;
            } else if (attendance.getStatus() == AttendanceStatus.EXCUSED) {
                score += 1.0;
            }
        }
        return (score / attendanceList.size()) * 100.0;
    }
}
