---
topic: java_extensions
keywords: [java, openbravo]
java_classes:
  - GenerateRandomCode
  - Sescr_ReportPrintCheckPayments
  - Sescr_ReportPrintManualJournalEntries
  - Sescr_ReportPrintGoodsMovements
  - Sescr_ReportPrintWithholding
---

# Technical — Java extensions

## Functional

**5–6 clases** en `ad_process/` (withholdings, finances, warehouse, manualjournalentries): heredan servlet de informe Openbravo, cargan JRXML y llaman funciones `SESCR_*` para datos.

**`GenerateRandomCode`:** utilidad auxiliar (códigos/plantillas).

Patrón: proceso `S` en `AD_MODEL_OBJECT` → PDF en navegador o descarga.
<!-- knowledge-manual-functional -->


## Technical

Paquete: `ec.com.sidesoft.custom.reports`.

<!-- knowledge-extract:java_classes -->
| Clase | Carpeta | Extiende / implementa | Rol inferido | Ruta |
| --- | --- | --- | --- | --- |
| `GenerateRandomCode` | ad_process | — | Proceso / informe Java | `src/ec/com/sidesoft/custom/reports/ad_process/GenerateRandomCode.java` |
| `Sescr_ReportPrintCheckPayments` | ad_process | HttpSecureAppServlet | Proceso / informe Java | `src/ec/com/sidesoft/custom/reports/ad_process/finances/Sescr_ReportPrintCheckPayments.java` |
| `Sescr_ReportPrintManualJournalEntries` | ad_process | HttpSecureAppServlet | Proceso / informe Java | `src/ec/com/sidesoft/custom/reports/ad_process/manualjournalentries/Sescr_ReportPrintManualJournalEntries.java` |
| `Sescr_ReportPrintGoodsMovements` | ad_process | HttpSecureAppServlet | Proceso / informe Java | `src/ec/com/sidesoft/custom/reports/ad_process/warehouse/Sescr_ReportPrintGoodsMovements.java` |
| `Sescr_ReportPrintWithholding` | ad_process | HttpSecureAppServlet | Proceso / informe Java | `src/ec/com/sidesoft/custom/reports/ad_process/withholdings/Sescr_ReportPrintWithholding.java` |
<!-- /knowledge-extract:java_classes -->
