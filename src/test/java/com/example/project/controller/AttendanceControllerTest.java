package com.example.project.controller;

import com.example.project.model.AttendanceRecord;
import com.example.project.model.AttendanceSoapData;
import com.example.project.model.AttendanceReportLog;
import com.example.project.service.AttendanceService;
import com.example.project.service.EmailService;
import com.example.project.service.WeeklyAttendanceReportService;
import com.example.project.service.AttendanceReportLogService;
import com.example.project.soap.SoapClient;
import com.example.project.soap.SoapParser;
import jakarta.xml.soap.SOAPMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceControllerTest {

    @Mock
    private AttendanceService attendanceService;

    @Mock
    private SoapClient soapClient;

    @Mock
    private EmailService emailService;

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceReportLogService reportLogService;

    @InjectMocks
    private AttendanceController attendanceController;

    @BeforeEach
    void setup() {
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
    }

    @Test
    void testFetchAttendance() throws Exception {
        // Arrange
        List<AttendanceSoapData> rawData = new ArrayList<>();
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(rawData);
        when(attendanceService.processSoapData(rawData)).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> result = attendanceController.fetchAttendance(null);

        // Assert
        assertEquals(new ArrayList<>(), result);
        verify(soapClient, times(1)).callSoap(any(), any());
        verify(attendanceService, times(1)).processSoapData(rawData);
    }

    @Test
    void testFetchAttendanceNullDate() throws Exception {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(new ArrayList<>())).thenReturn(new ArrayList<>());

        // Act
        List<AttendanceRecord> result = attendanceController.fetchAttendance(null);

        // Assert
        assertEquals(new ArrayList<>(), result);
        verify(soapClient, times(1)).callSoap(any(), any());
        verify(attendanceService, times(1)).processSoapData(new ArrayList<>());
    }

    @Test
    void testFetchAttendanceInvalidDate() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenThrow(new Exception());

        // Act and Assert
        assertThrows(Exception.class, () -> attendanceController.fetchAttendance("invalid-date"));
        verify(soapClient, times(1)).callSoap(any(), any());
    }

    @Test
    void testGetAttendanceDaily() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(new ArrayList<>())).thenReturn(new ArrayList<>());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(null, "daily");

        // Assert
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(new HashMap<>(), result.getBody());
        verify(soapClient, times(1)).callSoap(any(), any());
        verify(attendanceService, times(1)).processSoapData(new ArrayList<>());
    }

    @Test
    void testGetAttendanceWeekly() {
        // Arrange
        when(soapClient.callSoap(any(), any())).thenReturn(mock(SOAPMessage.class));
        when(SoapParser.parse(any())).thenReturn(new ArrayList<>());
        when(attendanceService.processSoapData(new ArrayList<>())).thenReturn(new ArrayList<>());
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(LocalDate.now());

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.getAttendance(null, "weekly");

        // Assert
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(new HashMap<>(), result.getBody());
        verify(soapClient, times(7)).callSoap(any(), any());
        verify(attendanceService, times(7)).processSoapData(new ArrayList<>());
    }

    @Test
    void testSendEmail() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("recipient@example.com");

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(req);

        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, result.getStatusCode());
        assertEquals(new HashMap<>(), result.getBody());
    }

    @Test
    void testSendEmailValid() {
        // Arrange
        EmailRequest req = new EmailRequest();
        req.to = new ArrayList<>();
        req.to.add("recipient@example.com");
        when(emailService.sendHtmlEmail(any(), any(), any(), any(), any())).thenReturn(true);

        // Act
        ResponseEntity<Map<String, Object>> result = attendanceController.sendEmail(req);

        // Assert
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(new HashMap<>(), result.getBody());
        verify(emailService, times(1)).sendHtmlEmail(any(), any(), any(), any(), any());
    }

    @Test
    void testGetHistory() {
        // Arrange
        List<AttendanceReportLog> logs = new ArrayList<>();
        when(reportLogService.findAll()).thenReturn(logs);

        // Act
        ResponseEntity<List<HistoryEntry>> result = attendanceController.getHistory();

        // Assert
        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(new ArrayList<>(), result.getBody());
        verify(reportLogService, times(1)).findAll();
    }
}