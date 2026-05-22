---
topic: processes
keywords: [AD_PROCESS, process, botón, reporte]
---

# Functional — processes and buttons

## Functional

**Total: 5 informes** (`ISREPORT=Y`) + **1 proceso consulta**.

| Informe (es_ES) | Clase Java | Uso |
|-----------------|------------|-----|
| PRINT GENERIC - REPORT JOURNAL | `Sescr_ReportPrintManualJournalEntries` | Asientos / diario manual |
| GENERIC PRINT CHECK PAYMENT | `Sescr_ReportPrintCheckPayments` | Impresión de cheques/pagos |
| GENERIC - PRINT WITHHOLDING | `Sescr_ReportPrintWithholding` | Comprobante retención |
| GENERIC - PRINT GOODS MOVEMENTS | `Sescr_ReportPrintGoodsMovements` | Movimientos de almacén |
| GENERIC - PARTIAL PAYMENT DETAIL | `Sescr_ReportPrintPayrollPartialPayment` | Detalle pagos parciales |

**Consulta:** *Reporte de ventas por línea con representante de ventas* (`Sescr_ReportSalesRepresentative`) — análisis ventas, no PDF estándar de documento.

Parámetros: ver `AD_PROCESS_PARA` y tablas inferiores. Sin botones PL de workflow.
<!-- knowledge-manual-functional -->


## Technical

Origen: `AD_PROCESS.xml`, `AD_MODEL_OBJECT.xml`, `model/functions/`, `src/**/ad_process/*.java`, traducciones en `ec.com.sidesoft.custom.reports.es_ES/referencedata/translation/`.

### Botones (toolbar, PL y Java)

<!-- knowledge-extract:process_buttons -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Proceso / otro | Reporte de ventas por línea con representante de ventas | Sales report by line with sales representative | Sescr_ReportSalesRepresentative | *(OBUIAPP / manual)* | — | — |
<!-- /knowledge-extract:process_buttons -->

### Informes / reportes (Java servlet + JRXML)

<!-- knowledge-extract:process_reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | GENERIC - PARTIAL PAYMENT DETAIL | GENERIC - PARTIAL PAYMENT DETAIL | GENERIC - PARTIAL PAYMENT DETAIL | Java `Sescr_ReportPrintPayrollPartialPayment` (AD_MODEL_OBJECT `S`) | Servlet de informe `Sescr_ReportPrintPayrollPartialPayment` (fuente no en `src/` del módulo). | — |
| Reporte | GENERIC - PRINT GOODS MOVEMENTS | GENERIC - PRINT GOODS MOVEMENTS | GENERIC - PRINT GOODS MOVEMENTS | Java `Sescr_ReportPrintGoodsMovements` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/warehouse/Sescr_ReportPrintGoodsMovements.java` |
| Reporte | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | Java `Sescr_ReportPrintWithholding` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/withholdings/Sescr_ReportPrintWithholding.java` |
| Reporte | GENERIC PRINT CHECK PAYMENT | GENERIC PRINT CHECK PAYMENT | GENERIC PRINT CHECK PAYMENT | Java `Sescr_ReportPrintCheckPayments` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/finances/Sescr_ReportPrintCheckPayments.java` |
| Reporte | PRINT GENERIC - REPORT JOURNAL | PRINT GENERIC - REPORT JOURNAL | PRINT GENERIC - REPORT JOURNAL | Java `Sescr_ReportPrintManualJournalEntries` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/manualjournalentries/Sescr_ReportPrintManualJournalEntries.java` |
<!-- /knowledge-extract:process_reports -->

### Procesos background

<!-- knowledge-extract:process_background -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | Java `Sescr_ReportPrintWithholding` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/withholdings/Sescr_ReportPrintWithholding.java` |
<!-- /knowledge-extract:process_background -->

### Catálogo clases Java de procesos

<!-- knowledge-extract:java_processes -->
| Tipo | Texto (es_ES) | Clase Java | Base / rol | Parámetro / sesión | JRXML o mensajes | Ruta fuente |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | GENERIC - PARTIAL PAYMENT DETAIL | `Sescr_ReportPrintPayrollPartialPayment` | Informe (servlet) | `—` | — | `—` |
| Reporte | GENERIC - PRINT GOODS MOVEMENTS | `Sescr_ReportPrintGoodsMovements` | Informe (servlet PDF) | `—` | — | `src/ec/com/sidesoft/custom/reports/ad_process/warehouse/Sescr_ReportPrintGoodsMovements.java` |
| Reporte | GENERIC - PRINT WITHHOLDING | `Sescr_ReportPrintWithholding` | Informe (servlet PDF) | `—` | — | `src/ec/com/sidesoft/custom/reports/ad_process/withholdings/Sescr_ReportPrintWithholding.java` |
| Reporte | GENERIC PRINT CHECK PAYMENT | `Sescr_ReportPrintCheckPayments` | Informe (servlet PDF) | `—` | — | `src/ec/com/sidesoft/custom/reports/ad_process/finances/Sescr_ReportPrintCheckPayments.java` |
| Reporte | PRINT GENERIC - REPORT JOURNAL | `Sescr_ReportPrintManualJournalEntries` | Informe (servlet PDF) | `—` | — | `src/ec/com/sidesoft/custom/reports/ad_process/manualjournalentries/Sescr_ReportPrintManualJournalEntries.java` |
<!-- /knowledge-extract:java_processes -->

### Resumen botones (legacy)

<!-- knowledge-extract:processes -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Proceso / otro | Reporte de ventas por línea con representante de ventas | Sales report by line with sales representative | Sescr_ReportSalesRepresentative | *(OBUIAPP / manual)* | — | — |
<!-- /knowledge-extract:processes -->

### Detalle validaciones

<!-- knowledge-extract:processes_detail -->
| Tipo | Botón (es_ES) | NAME | Implementación | Qué hace | Validaciones / Java |
| --- | --- | --- | --- | --- | --- |
| Proceso / otro | Reporte de ventas por línea con representante de ventas | Sales report by line with sales representative | — | — | — |
<!-- /knowledge-extract:processes_detail -->

### Informes (tabla compacta)

<!-- knowledge-extract:reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | GENERIC - PARTIAL PAYMENT DETAIL | GENERIC - PARTIAL PAYMENT DETAIL | GENERIC - PARTIAL PAYMENT DETAIL | Java `Sescr_ReportPrintPayrollPartialPayment` (AD_MODEL_OBJECT `S`) | Servlet de informe `Sescr_ReportPrintPayrollPartialPayment` (fuente no en `src/` del módulo). | — |
| Reporte | GENERIC - PRINT GOODS MOVEMENTS | GENERIC - PRINT GOODS MOVEMENTS | GENERIC - PRINT GOODS MOVEMENTS | Java `Sescr_ReportPrintGoodsMovements` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/warehouse/Sescr_ReportPrintGoodsMovements.java` |
| Reporte | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | GENERIC - PRINT WITHHOLDING | Java `Sescr_ReportPrintWithholding` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/withholdings/Sescr_ReportPrintWithholding.java` |
| Reporte | GENERIC PRINT CHECK PAYMENT | GENERIC PRINT CHECK PAYMENT | GENERIC PRINT CHECK PAYMENT | Java `Sescr_ReportPrintCheckPayments` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/finances/Sescr_ReportPrintCheckPayments.java` |
| Reporte | PRINT GENERIC - REPORT JOURNAL | PRINT GENERIC - REPORT JOURNAL | PRINT GENERIC - REPORT JOURNAL | Java `Sescr_ReportPrintManualJournalEntries` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `—`; contexto sesión `—`. | `src/ec/com/sidesoft/custom/reports/ad_process/manualjournalentries/Sescr_ReportPrintManualJournalEntries.java` |
<!-- /knowledge-extract:reports -->
