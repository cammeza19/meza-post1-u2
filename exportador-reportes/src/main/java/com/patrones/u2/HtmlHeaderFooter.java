package com.patrones.u2;

public class HtmlHeaderFooter implements ReportHeaderFooter {
    @Override
    public void renderHeader(String institutionName) {
        System.out.println("[HTML HEADER] <header>" + institutionName + "</header>");
    }

    @Override
    public void renderFooter(String pageInfo) {
        System.out.println("[HTML FOOTER] <footer>" + pageInfo + "</footer>");
    }
}