package com.patrones.u2;

import java.util.List;

public class ExcelReportBody implements ReportBody {
    @Override
    public void renderBody(List<GradeRecord> records) {
        System.out.println("[EXCEL BODY] Generando celdas para " + records.size() + " registros.");
        for (GradeRecord r : records) {
            System.out.println("   - Cell[" + r.studentId() + ", " + r.studentName() + ", " + r.grade() + "]");
        }
    }
}
