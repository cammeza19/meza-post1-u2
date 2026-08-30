package com.patrones.u2;

import java.util.List;

public class PdfReportBody implements ReportBody {
    @Override
    public String render(List<GradeRecord> records) {
        StringBuilder sb = new StringBuilder("[PDF: cuerpo]\n");
        for (GradeRecord r : records) {
            sb.append(String.format("   - %s | %s | %s | Nota: %.1f\n", 
                r.studentId(), r.studentName(), r.courseCode(), r.grade()));
        }
        return sb.toString();
    }
}