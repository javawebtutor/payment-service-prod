package com.payment.app.error;

import java.util.List;

public record ErrorResponse(
        List<ErrorItem> errors
) {}
