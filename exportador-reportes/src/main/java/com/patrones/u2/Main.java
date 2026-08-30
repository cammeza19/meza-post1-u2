package com.patrones.u2;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<GradeRecord> records = List.of(
            new GradeRecord("101", "Camila Meza", "Patrones de Diseño", 4.8),
            new GradeRecord("102", "Yesid Garcia", "Patrones de Diseño", 4.5),
            new GradeRecord("103", "Karen Lopez", "Patrones de Diseño", 4.7)
        );

        String[] formats = {"pdf", "excel", "html"};

        for (String format : formats) {
            System.out.println("==========================================");
            System.out.println("GENERANDO REPORTE EN FORMATO: " + format.toUpperCase());
            System.out.println("==========================================");

            ReportFormatFactory factory = ReportFactoryRegistry.getFactory(format);
            
            ReportHeaderFooter headerFooter = factory.createHeaderFooter();
            ReportBody body = factory.createBody();

            headerFooter.renderHeader("Reporte de Calificaciones Académicas");
            body.renderBody(records);
            headerFooter.renderFooter("Página 1 de 1");
            
            System.out.println();
        }
    }
}