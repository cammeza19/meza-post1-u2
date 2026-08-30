package com.patrones.u2;

import java.util.HashMap;
import java.util.Map;

public class ReportFactoryRegistry {
    private static final Map<String, ReportFormatFactory> factories = new HashMap<>();

    static {
        registerFactory("pdf", new PdfReportFactory());
        registerFactory("excel", new ExcelReportFactory());
        registerFactory("html", new HtmlReportFactory());
    }

    public static void registerFactory(String format, ReportFormatFactory factory) {
        factories.put(format.toLowerCase(), factory);
    }

    public static ReportFormatFactory getFactory(String format) {
        ReportFormatFactory factory = factories.get(format.toLowerCase());
        if (factory == null) {
            throw new IllegalArgumentException("Formato no soportado: " + format);
        }
        return factory;
    }
}
