package _26473.q5;
import java.time.LocalDate;

public final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;

    public AttendanceSummary(int id, LocalDate createdDate, LocalDate updatedDate,
                             String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             LocalDate sessionDate, String topic,
                             String recordStudentID, String sessionID, String status,
                             LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) {
        super(id, createdDate, updatedDate, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone, studentName, studentID, age,
                sessionDate, topic, recordStudentID, sessionID, status, requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
    }

    public String generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        double attendancePercentage = totalSessions > 0 ? (totalPresent * 100.0) / totalSessions : 0;

        System.out.println("\n26473 - ATTENDANCE SUMMARY");
        System.out.println("=".repeat(50));
        System.out.println("Institution: 26473-" + getInstitutionName());
        System.out.println("Department: 26473-" + getDepartmentName());
        System.out.println("Course: 26473-" + getCourseName() + " (" + getCourseCode() + ")");
        System.out.println("Instructor: 26473-" + getInstructorName());
        System.out.println("Student: 26473-" + getStudentName());
        System.out.println("Student ID: 26473-" + getStudentID());
        System.out.println("Total Sessions: 26473-" + totalSessions);
        System.out.println("Present: 26473-" + totalPresent);
        System.out.println("Absent: 26473-" + totalAbsent);
        System.out.println("Attendance %: 26473-" + String.format("%.2f", attendancePercentage) + "%");
        System.out.println("Report Date: 26473-" + reportDate);
        System.out.println("=".repeat(50));
        return null;
    }
}