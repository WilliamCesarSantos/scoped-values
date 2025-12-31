package br.com.will.classes.scopedvalues.context;

import java.lang.ScopedValue;

public final class CorrelationContext {

    public static final String CORRELATION_ID_HEADER = "x-correlation-id";

    private CorrelationContext() {}

    public static final ScopedValue<String> CORRELATION_ID =
            ScopedValue.newInstance();
}
