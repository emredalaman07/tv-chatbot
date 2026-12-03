package com.paximum.paxassist.flight.infrastructure.client;

import java.io.Serial;

public class TourVisioSearchException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public TourVisioSearchException(String message) {
        super(message);
    }
}
