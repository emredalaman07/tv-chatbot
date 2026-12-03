package com.paximum.paxassist.guard;

import java.io.Serial;

import lombok.Getter;

@Getter
public class GuardBlockedException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String detailedReason;

    public GuardBlockedException(String message, String detailedReason) {
        super(message);
        this.detailedReason = detailedReason;
    }
}
