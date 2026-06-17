package com.example.project.soap;

import jakarta.xml.soap.SOAPConnectionFactory;
import jakarta.xml.soap.SOAPConnection;
import jakarta.xml.soap.SOAPMessage;
import jakarta.xml.soap.SOAPPart;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPBody;
import jakarta.xml.soap.SOAPElement;
import jakarta.xml.soap.MessageFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class SoapClientTest {

    @Mock
    private SOAPConnectionFactory soapConnectionFactory;

    @Mock
    private SOAPConnection soapConnection;

    @Mock
    private MessageFactory messageFactory;

    @InjectMocks
    private SoapClient soapClient;

    @BeforeEach
    public void setup() {
        when(soapConnectionFactory.newInstance()).thenReturn(soapConnectionFactory);
        when(soapConnectionFactory.createConnection()).thenReturn(soapConnection);
        when(messageFactory.newInstance()).thenReturn(messageFactory);
    }

    @Test
    public void testCallSoapValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";
        SOAPMessage expectedResponse = createMockSoapMessage();

        // Act
        SOAPMessage response = soapClient.callSoap(fromDate, toDate);

        // Assert
        assertEquals(expectedResponse, response);
    }

    @Test
    public void testCallSoapNullFromDate() {
        // Arrange
        String fromDate = null;
        String toDate = "2022-01-31";

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testCallSoapNullToDate() {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = null;

        // Act and Assert
        assertThrows(Exception.class, () -> soapClient.callSoap(fromDate, toDate));
    }

    @Test
    public void testBuildRequestValidDates() throws Exception {
        // Arrange
        String fromDate = "2022-01-01";
        String toDate = "2022-01-31";

        // Act
        SOAPMessage request = soapClient.buildRequest(fromDate, toDate);

        // Assert
        assertEquals("GetTransactionsLog", request.getSOAPBody().getChildElements().next().getLocalName());
    }

    private SOAPMessage createMockSoapMessage() throws Exception {
        SOAPMessage message = createMockMessage();
        SOAPPart part = message.getSOAPPart();
        SOAPEnvelope envelope = part.getEnvelope();
        SOAPBody body = envelope.getBody();
        SOAPElement method = body.addChildElement("GetTransactionsLog", "tem");

        // Required SOAP parameters
        method.addChildElement("FromDateTime", "tem").addTextNode("2022-01-01 00:00:00");
        method.addChildElement("ToDateTime", "tem").addTextNode("2022-01-31 23:59:59");
        method.addChildElement("SerialNumber", "tem").addTextNode("JJA1251900136");
        method.addChildElement("UserName", "tem").addTextNode("dummy");
        method.addChildElement("UserPassword", "tem").addTextNode("Dummy@123");
        method.addChildElement("strDataList", "tem").addTextNode("");

        message.getMimeHeaders().addHeader("SOAPAction", "http://tempuri.org/GetTransactionsLog");
        message.saveChanges();

        return message;
    }

    private SOAPMessage createMockMessage() throws Exception {
        MessageFactory msgFactory = MessageFactory.newInstance();
        return msgFactory.createMessage();
    }
}