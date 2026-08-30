package com.patrones.u2;

import java.util.List;

public class PdfReportBody implements ReportBody {
    @Override
    public void renderBody(List<GradeRecord> records) {
        System.out.println("[PDF BODY] Renderizando tabla con " + records.size() + " registros.");
        for (GradeRecord r : records) {
            System.out.println("   - " + r.studentId() + " | " + r.studentName() + " | Nota: " + r.grade());
        }
    }
}