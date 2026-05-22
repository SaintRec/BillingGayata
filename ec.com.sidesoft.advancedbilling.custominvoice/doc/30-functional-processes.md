---
topic: processes
keywords: [AD_PROCESS, process, botón, reporte]
---

# Functional — processes and buttons

## Functional

**2 procesos de acción** (toolbar en Advanced Billing):

| Botón (es_ES) | VALUE / función | Efecto |
|---------------|-----------------|--------|
| **Relacionar FV** | `sabci_relate_invoice` → `SABCI_RELATE_INVOICE` | Agrupa borradores seleccionados en **una** factura de venta; actualiza totales/estado y marca relación en `OPFTDDT_MAIN`. |
| **Eliminar borradores** | `Sabci_delete_invoices` → `SABCI_DELETE_INVOICES` | Elimina borradores y desvincula líneas sin contabilizar la consolidación. |

**0 informes** en este módulo. Antes de relacionar, el registro suele estar en estado borrador (`Status='D'`) y sin `EM_Sabci_Relate_Invoice` activo (ver lógica de plantilla).
<!-- knowledge-manual-functional -->


## Technical

Origen: `AD_PROCESS.xml`, `AD_MODEL_OBJECT.xml`, `model/functions/`, `src/**/ad_process/*.java`, traducciones en `ec.com.sidesoft.advancedbilling.custominvoice.es_ES/referencedata/translation/`.

### Botones (toolbar, PL y Java)

<!-- knowledge-extract:process_buttons -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | Sabci_delete_invoices | `Sabci_delete_invoices` | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices | — |
| Botón (PL/pgSQL) | Relacionar FV | Relate draft invoices | Sabci_Action_Relateinvoice | `sabci_relate_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice wher… | — |
<!-- /knowledge-extract:process_buttons -->

### Informes / reportes (Java servlet + JRXML)

<!-- knowledge-extract:process_reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| *(ninguno en este módulo)* | — | — | — | — | — | — |
<!-- /knowledge-extract:process_reports -->

### Procesos background

<!-- knowledge-extract:process_background -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| *(ninguno en este módulo)* | — | — | — | — | — | — |
<!-- /knowledge-extract:process_background -->

### Catálogo clases Java de procesos

<!-- knowledge-extract:java_processes -->
| Tipo | Texto (es_ES) | Clase Java | Base / rol | Parámetro / sesión | JRXML o mensajes | Ruta fuente |
| --- | --- | --- | --- | --- | --- | --- |
| — | *(sin procesos con clase Java en AD_MODEL_OBJECT)* | — | — | — | — | — |
<!-- /knowledge-extract:java_processes -->

### Resumen botones (legacy)

<!-- knowledge-extract:processes -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | Sabci_delete_invoices | `Sabci_delete_invoices` | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices | — |
| Botón (PL/pgSQL) | Relacionar FV | Relate draft invoices | Sabci_Action_Relateinvoice | `sabci_relate_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice wher… | — |
<!-- /knowledge-extract:processes -->

### Detalle validaciones

<!-- knowledge-extract:processes_detail -->
| Tipo | Botón (es_ES) | NAME | Implementación | Qué hace | Validaciones / Java |
| --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | PL `Sabci_delete_invoices` | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) |
| Botón (PL/pgSQL) | Relacionar FV | Relate draft invoices | PL `sabci_relate_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice wher… | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice where c_invoice_id = 'D96454DC360D40F5AA6E1EA7633D716A'; AND	cb.c_paymentterm_id = v_inv.c_paymentterm_id; Set the billing status to Preview and Update totals |
<!-- /knowledge-extract:processes_detail -->

### Informes (tabla compacta)

<!-- knowledge-extract:reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| *(ninguno en este módulo)* | — | — | — | — | — | — |
<!-- /knowledge-extract:reports -->
