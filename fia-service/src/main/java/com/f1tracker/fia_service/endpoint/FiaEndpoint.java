package com.f1tracker.fia_service.endpoint;

import com.f1tracker.fia_service.config.WebServiceConfig;
import com.f1tracker.fia_service.generated.CheckLicenseRequest;
import com.f1tracker.fia_service.generated.CheckLicenseResponse;
import com.f1tracker.fia_service.generated.GetPenaltiesRequest;
import com.f1tracker.fia_service.generated.GetPenaltiesResponse;
import com.f1tracker.fia_service.generated.PenaltyInfo;
import com.f1tracker.fia_service.model.License;
import com.f1tracker.fia_service.model.Penalty;
import com.f1tracker.fia_service.service.FiaService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;

@Endpoint
public class FiaEndpoint {

    private static final String NS = WebServiceConfig.NAMESPACE;

    private final FiaService service;

    public FiaEndpoint(FiaService service) {
        this.service = service;
    }

    @PayloadRoot(namespace = NS, localPart = "checkLicenseRequest")
    @ResponsePayload
    public CheckLicenseResponse checkLicense(@RequestPayload CheckLicenseRequest request) {
        License license = service.getLicense(request.getDriverNumber());

        CheckLicenseResponse response = new CheckLicenseResponse();
        response.setDriverNumber(license.getDriverNumber());
        response.setHolderName(license.getHolderName());
        response.setLicenseNumber(license.getLicenseNumber());
        response.setValidUntil(toXmlDate(license.getValidUntil()));
        response.setValid(service.isValid(license));
        return response;
    }

    @PayloadRoot(namespace = NS, localPart = "getPenaltiesRequest")
    @ResponsePayload
    public GetPenaltiesResponse getPenalties(@RequestPayload GetPenaltiesRequest request) {
        GetPenaltiesResponse response = new GetPenaltiesResponse();
        response.setDriverNumber(request.getDriverNumber());

        for (Penalty p : service.getPenalties(request.getDriverNumber())) {
            PenaltyInfo info = new PenaltyInfo();
            info.setId(p.getId());
            info.setRaceName(p.getRaceName());
            info.setType(p.getType());
            info.setSeconds(p.getSeconds());
            info.setReason(p.getReason());
            response.getPenalty().add(info);
        }
        return response;
    }

    private XMLGregorianCalendar toXmlDate(LocalDate date) {
        try {
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(date.toString());
        } catch (DatatypeConfigurationException e) {
            throw new IllegalStateException(e);
        }
    }
}