package com.patrones.u2;

public class ExcelHeaderFooter implements ReportHeaderFooter {
    @Override
    public void renderHeader(String institutionName) {
        System.out.println("[EXCEL HEADER] " + institutionName);
    }

    @Override
    public void renderFooter(String pageInfo) {
        System.out.println("[EXCEL FOOTER] " + pageInfo);
    }
}