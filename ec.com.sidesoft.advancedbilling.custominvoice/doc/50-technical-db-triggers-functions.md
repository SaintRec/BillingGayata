---
topic: db_triggers_functions
keywords: [postgresql, triggers, functions]
---

# Technical — database triggers and functions

## Functional

**Trigger `SABCI_RELATE_INVOICE_TRG` (tabla `opftddt_main`):** valida condiciones de negocio al intentar relacionar borradores (estado, duplicidad, vínculos con factura).

**`SABCI_RELATE_INVOICE`:** proceso principal de consolidación — crea/actualiza la FV única, enlaza borradores, propaga totales y marca `EM_Sabci_Relate_Invoice`.

**`SABCI_DELETE_INVOICES`:** borra borradores seleccionados y limpia referencias para permitir regenerar desde Openia.

Errores habituales: mensajes `RAISE` en funciones si el borrador ya está relacionado o no está en estado válido.
<!-- knowledge-manual-functional -->


## Technical

### Triggers (detalle por tabla y evento)

<!-- knowledge-extract:triggers -->
| Trigger | Tabla | Momento | Eventos | Qué hace (resumen) | Archivo XML |
| --- | --- | --- | --- | --- | --- |
| `SABCI_RELATE_INVOICE_TRG` | `opftddt_main` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SABCI_RELATE_INVOICE_TRG.xml` |
<!-- /knowledge-extract:triggers -->

### Funciones PL/pgSQL (enlazadas a botones)

<!-- knowledge-extract:functions -->
| Función PL/pgSQL | Proceso / botón (es_ES) | Qué hace (resumen) | Validaciones / errores | Archivo |
| --- | --- | --- | --- | --- |
| `sabci_delete_invoices` | Delete draft invoices | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices | Factura en estado Completado. No se puede eliminar la Factura N°:; Quitar relación de la factura con advance; Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | `model/functions/SABCI_DELETE_INVOICES.xml` |
| `sabci_relate_invoice` | Relacionar FV | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice wher… | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_invoice_id := '33673946489B46AB85895AF108D865BC'; --get_uuid();; select * from c_invoice where c_invoice_id = 'D96454DC360D40F5AA6E1EA7633D716A'; AND	cb.c_paymentterm_id = v_inv.c_paymentterm_id; Set the billing status to Preview and Update totals | `model/functions/SABCI_RELATE_INVOICE.xml` |
<!-- /knowledge-extract:functions -->

Revise cada XML en `src-db/database/model/` para el cuerpo exacto.
