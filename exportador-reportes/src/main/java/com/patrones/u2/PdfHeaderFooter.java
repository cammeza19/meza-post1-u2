package com.patrones.u2;

public class PdfHeaderFooter implements ReportHeaderFooter {
    @Override
    public void renderHeader(String institutionName) {
        System.out.println("[PDF HEADER] " + institutionName);
    }

    @Override
    public void renderFooter(String pageInfo) {
        System.out.println("[PDF FOOTER] " + pageInfo);
    }
}