package com.example.opd.exception;

import java.time.Instant;

public record ApiError(Instant timestamp, int status, String message) { }
