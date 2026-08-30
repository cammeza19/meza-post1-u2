package com.patrones.u2;

import java.util.List;

public class ExcelReportBody implements ReportBody {
    @Override
    public String render(List<GradeRecord> records) {
        StringBuilder sb = new StringBuilder("[XLSX: cuerpo] Estudiante; Curso; Nota\n");
        for (GradeRecord r : records) {
            sb.append(String.format("   - Cell[%s, %s, %s, %.1f]\n", 
                r.studentId(), r.studentName(), r.courseCode(), r.grade()));
        }
        return sb.toString();
    }
}