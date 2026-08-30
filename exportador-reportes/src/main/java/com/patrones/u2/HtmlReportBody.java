package com.patrones.u2;

import java.util.List;

public class HtmlReportBody implements ReportBody {
    @Override
    public void renderBody(List<GradeRecord> records) {
        System.out.println("[HTML BODY] <table> " + records.size() + " filas </table>");
        for (GradeRecord r : records) {
            System.out.println("   - <tr><td>" + r.studentName() + "</td><td>" + r.grade() + "</td></tr>");
        }
    }
}