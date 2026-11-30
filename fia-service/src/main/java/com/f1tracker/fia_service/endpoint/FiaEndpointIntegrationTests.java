package com.f1tracker.fia_service.endpoint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.ws.test.server.MockWebServiceClient;
import org.springframework.xml.transform.StringSource;

import javax.xml.transform.Source;
import java.util.Map;

import static org.springframework.ws.test.server.RequestCreators.withPayload;
import static org.springframework.ws.test.server.ResponseMatchers.clientOrSenderFault;
import static org.springframework.ws.test.server.ResponseMatchers.xpath;

@SpringBootTest
class FiaEndpointIntegrationTest {

    private static final Map<String, String> NS = Map.of("fia", "http://f1tracker.com/fia");

    @Autowired
    private ApplicationContext context;

    private MockWebServiceClient client;

    @BeforeEach
    void setUp() {
        client = MockWebServiceClient.createClient(context);
    }

    private Source checkLicense(int number) {
        return new StringSource(
                "<fia:checkLicenseRequest xmlns:fia=\"http://f1tracker.com/fia\">"
                        + "<fia:driverNumber>" + number + "</fia:driverNumber>"
                        + "</fia:checkLicenseRequest>");
    }

    private Source getPenalties(int number) {
        return new StringSource(
                "<fia:getPenaltiesRequest xmlns:fia=\"http://f1tracker.com/fia\">"
                        + "<fia:driverNumber>" + number + "</fia:driverNumber>"
                        + "</fia:getPenaltiesRequest>");
    }

    @Test
    void checkLicense_validDriver() throws Exception {
        client.sendRequest(withPayload(checkLicense(16)))
                .andExpect(xpath("/fia:checkLicenseResponse[fia:valid='true']", NS).exists());
    }

    @Test
    void checkLicense_expiredLicenseIsNotValid() throws Exception {
        client.sendRequest(withPayload(checkLicense(63)))
                .andExpect(xpath("/fia:checkLicenseResponse[fia:valid='false']", NS).exists());
    }

    @Test
    void getPenalties_returnsPenaltiesOfDriver() throws Exception {
        client.sendRequest(withPayload(getPenalties(16)))
                .andExpect(xpath("/fia:getPenaltiesResponse/fia:penalty[fia:raceName='British Grand Prix']", NS).exists());
    }

    @Test
    void checkLicense_unknownDriverReturnsSoapFault() throws Exception {
        client.sendRequest(withPayload(checkLicense(98)))
                .andExpect(clientOrSenderFault());
    }

    @Test
    void checkLicense_invalidRequestIsRejectedByXsdValidation() throws Exception {
        client.sendRequest(withPayload(checkLicense(0)))
                .andExpect(clientOrSenderFault());
    }
}