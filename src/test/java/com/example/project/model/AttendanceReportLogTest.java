package com.example.project.model;

import com.example.project.model.AttendanceReportLog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceReportLogTest {

    @Mock
    private AttendanceReportLog attendanceReportLog;

    @InjectMocks
    private AttendanceReportLog attendanceReportLogInstance;

    @BeforeEach
    void setup() {
        attendanceReportLogInstance = new AttendanceReportLog();
    }

    @Test
    void testGetId() {
        // Arrange
        Long id = 1L;

        // Act
        attendanceReportLogInstance.setId(id);

        // Assert
        assertThat(attendanceReportLogInstance.getId()).isEqualTo(id);
    }

    @Test
    void testGetIdNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getId());
    }

    @Test
    void testSetReportDate() {
        // Arrange
        LocalDate reportDate = LocalDate.of(2022, 1, 1);

        // Act
        attendanceReportLogInstance.setReportDate(reportDate);

        // Assert
        assertThat(attendanceReportLogInstance.getReportDate()).isEqualTo(reportDate);
    }

    @Test
    void testSetReportDateNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.setReportDate(null));
    }

    @Test
    void testGetType() {
        // Arrange
        String type = "Daily";

        // Act
        attendanceReportLogInstance.setType(type);

        // Assert
        assertThat(attendanceReportLogInstance.getType()).isEqualTo(type);
    }

    @Test
    void testGetTypeNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getType());
    }

    @Test
    void testGetSummary() {
        // Arrange
        String summary = "18 employees, 2 weekend workers";

        // Act
        attendanceReportLogInstance.setSummary(summary);

        // Assert
        assertThat(attendanceReportLogInstance.getSummary()).isEqualTo(summary);
    }

    @Test
    void testGetSummaryNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getSummary());
    }

    @Test
    void testGetStatus() {
        // Arrange
        String status = "Success";

        // Act
        attendanceReportLogInstance.setStatus(status);

        // Assert
        assertThat(attendanceReportLogInstance.getStatus()).isEqualTo(status);
    }

    @Test
    void testGetStatusNull() {
        // Act and Assert
        assertThrows(NullPointerException.class, () -> attendanceReportLogInstance.getStatus());
    }
}