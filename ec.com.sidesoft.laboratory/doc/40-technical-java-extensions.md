---
topic: java_extensions
keywords: [java, openbravo]
java_classes:
  - Add_AgreementPartner
  - Add_QtyPricecopayment
  - SL_Order_Amt_Agreement
  - SL_Order_Product_Agreement
  - Slab_ValidateChecksCommissions
  - add_partneragreement
  - Rpt_ExamDelivery
  - Rpt_SalesOrderLaboratory
  - Rpt_TicketLine
  - Slab_ValidateRecordCheckCommissionsEvent
---

# Technical — Java extensions

## Functional

**Callouts:** `add_partneragreement`, `SL_Order_Amt_Agreement` — recalculan importes/convenio en pedido.

**Informes:** `Rpt_SalesOrderLaboratory`, `Rpt_ExamDelivery`, `Rpt_TicketLine`.

**Evento:** `Slab_ValidateRecordCheckCommissionsEvent` — valida comisiones antes de guardar.

Ver catálogo Java inferior por clase y ruta.
<!-- knowledge-manual-functional -->


## Technical

Paquete: `ec.com.sidesoft.laboratory`.

<!-- knowledge-extract:java_classes -->
| Clase | Carpeta | Extiende / implementa | Rol inferido | Ruta |
| --- | --- | --- | --- | --- |
| `Add_AgreementPartner` | ad_callouts | SimpleCallout | — | `src/ec/com/sidesoft/laboratory/ad_callouts/Add_AgreementPartner.java` |
| `Add_QtyPricecopayment` | ad_callouts | SimpleCallout | — | `src/ec/com/sidesoft/laboratory/ad_callouts/Add_QtyPricecopayment.java` |
| `SL_Order_Amt_Agreement` | ad_callouts | HttpSecureAppServlet | — | `src/ec/com/sidesoft/laboratory/ad_callouts/SL_Order_Amt_Agreement.java` |
| `SL_Order_Product_Agreement` | ad_callouts | HttpSecureAppServlet | — | `src/ec/com/sidesoft/laboratory/ad_callouts/SL_Order_Product_Agreement.java` |
| `Slab_ValidateChecksCommissions` | ad_callouts | SimpleCallout | — | `src/ec/com/sidesoft/laboratory/ad_callouts/Slab_ValidateChecksCommissions.java` |
| `add_partneragreement` | ad_callouts | SimpleCallout | — | `src/ec/com/sidesoft/laboratory/ad_callouts/add_partneragreement.java` |
| `Rpt_ExamDelivery` | ad_reports | HttpSecureAppServlet | — | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.java` |
| `Rpt_SalesOrderLaboratory` | ad_reports | HttpSecureAppServlet | — | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.java` |
| `Rpt_TicketLine` | ad_reports | HttpSecureAppServlet | — | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLine.java` |
| `Slab_ValidateRecordCheckCommissionsEvent` | event | EntityPersistenceEventObserver | Event handler | `src/ec/com/sidesoft/laboratory/event/Slab_ValidateRecordCheckCommissionsEvent.java` |
<!-- /knowledge-extract:java_classes -->
