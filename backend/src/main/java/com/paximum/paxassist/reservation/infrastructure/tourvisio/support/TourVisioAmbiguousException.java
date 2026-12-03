package com.paximum.paxassist.reservation.infrastructure.tourvisio.support;

import java.io.Serial;

/**
 * Raised for an <em>ambiguous</em> transport failure — a timeout, dropped connection, or
 * 5xx — where the request may or may not have been processed by TourVisio.
 *
 * <p>For idempotent/read-only calls this is safely retried. For non-idempotent
 * point-of-no-return calls (commitTransaction / cancelReservation) it must surface as
 * {@code UnknownOutcome} and NOT be auto-retried.
 */
public class TourVisioAmbiguousException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    public TourVisioAmbiguousException(String message, Throwable cause) {
        super(message, cause);
    }
}
