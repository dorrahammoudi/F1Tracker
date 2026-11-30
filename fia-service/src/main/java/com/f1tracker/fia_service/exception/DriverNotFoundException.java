package com.f1tracker.fia_service.exception;

import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;
import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;

@SoapFault(faultCode = FaultCode.CLIENT)
public class DriverNotFoundException extends RuntimeException {

    public DriverNotFoundException(int driverNumber) {
        super("Driver " + driverNumber + " not found in the FIA registry");
    }
}