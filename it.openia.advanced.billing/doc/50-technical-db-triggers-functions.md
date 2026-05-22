---
topic: db_triggers_functions
keywords: [postgresql, triggers, functions]
---

# Technical — database triggers and functions

## Functional

**8 funciones** `OPFTDDT_*` enlazadas a procesos. **5 triggers** en cabecera/líneas GS y enlace factura.

Soporte: si Book falla, revisar estado del borrador y trigger en `C_INVOICE`.
<!-- knowledge-manual-functional -->


## Technical

### Triggers (detalle por tabla y evento)

<!-- knowledge-extract:triggers -->
| Trigger | Tabla | Momento | Eventos | Qué hace (resumen) | Archivo XML |
| --- | --- | --- | --- | --- | --- |
| `OPFTDDT_C_INVOICE_TRG` | `c_invoice` | before | INSERT/UPDATE/DELETE | If the invoice belongs to an Adavanced Billing group; If the invoice belongs to an Adavanced Billing group, can't be Booked separately; IF v_isbooking = 'N' AND NEW.docstatus = 'CO' and OLD.docstatus <> 'CO' THEN; RAISE… | `model/triggers/OPFTDDT_C_INVOICE_TRG.xml` |
| `OPFTDDT_MAIN_GS_TOT_TRG` | `opftddt_main_gs` | after | INSERT/UPDATE/DELETE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/OPFTDDT_MAIN_GS_TOT_TRG.xml` |
| `OPFTDDT_MAIN_GS_TRG` | `opftddt_main_gs` | before | INSERT/DELETE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/OPFTDDT_MAIN_GS_TRG.xml` |
| `OPFTDDT_MAIN_GS_LINETOT_TRG` | `opftddt_main_gs_line` | after | INSERT/UPDATE/DELETE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/OPFTDDT_MAIN_GS_LINETOT_TRG.xml` |
| `OPFTDDT_MAIN_GS_LINE_TRG` | `opftddt_main_gs_line` | before | INSERT/DELETE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/OPFTDDT_MAIN_GS_LINE_TRG.xml` |
<!-- /knowledge-extract:triggers -->

### Funciones PL/pgSQL (enlazadas a botones)

<!-- knowledge-extract:functions -->
| Función PL/pgSQL | Proceso / botón (es_ES) | Qué hace (resumen) | Validaciones / errores | Archivo |
| --- | --- | --- | --- | --- |
| `opftddt_book_invoices` | Book Invoices | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/OPFTDDT_BOOK_INVOICES.xml` |
| `opftddt_delete_invoices` | Delete draft invoices | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | `model/functions/OPFTDDT_DELETE_INVOICES.xml` |
| `opftddt_filter` | Filter | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/OPFTDDT_FILTER.xml` |
| `opftddt_filter_gs` | — | No tax defined for c_bpartner.em_opftddt_transport_costs_id =; Tax is not defined for opftddt_conf_doctype =; Check if all selected goods shipments have docbasetype filled; RAISE_APPLICATION_ERROR(-20000, '@OPFTDDT_filt… | No tax defined for c_bpartner.em_opftddt_transport_costs_id =; Tax is not defined for opftddt_conf_doctype =; Check if all selected goods shipments have docbasetype filled; RAISE_APPLICATION_ERROR(-20000, '@OPFTDDT_filter_o_CheckInvConf@ ' || v_badshipments.name || '.') ;; GET TRANSPORT PRODUCT AND COSTS FROM CUSTOMER | `model/functions/OPFTDDT_FILTER_GS.xml` |
| `opftddt_filter_o` | — | raise exception '%', p_id || ' ' || p_from_date || ' ' || p_TO_DATE || ' ' || p_c_bpartner_id || ' ' || p_billing_schedules || ' ' || p_opftddt_conf_id || ' ' || p_issotrx || ' ' || p_doctype || ' ' || p_em_slab_agreeme… | raise exception '%', p_id || ' ' || p_from_date || ' ' || p_TO_DATE || ' ' || p_c_bpartner_id || ' ' || p_billing_schedules || ' ' || p_opftddt_conf_id || ' ' || p_issotrx || ' ' || p_doctype || ' ' || p_em_slab_agreement_id;; Check if all selected orders have docbasetype filled; COMENTA LA CREACION DE UNA LINEA EN BLANCO INDICANDO EL NÚMERO DE LA ORDEN | `model/functions/OPFTDDT_FILTER_O.xml` |
| `opftddt_invoice` | Generate draft invoices | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client… | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client_id || ' ' || v_inv.ad_org_id || ' ' || v_inv.c_bpartner_id || ' ' || v_inv.fin_paymentmethod_id || ' ' || v_inv.m_pricelist_id || ' ' || v_inv.c_paymentterm_id || ' ' || v_inv.c_currency_id || ' ' || coalesce(v_inv.paymentrule, '') || ' ' || v_inv.c_bpartner_location_id || ' ' || v_inv.issotrx;; AND	cb.c_paymentterm_id = v_inv.c_paymentterm_id; Set the billing status to Preview and Update totals | `model/functions/OPFTDDT_INVOICE.xml` |
| `opftddt_update_main_totals` | — | Write totals preview in header, using documents; Write totals preview in header, using invoices | Write totals preview in header, using documents; Write totals preview in header, using invoices | `model/functions/OPFTDDT_UPDATE_MAIN_TOTALS.xml` |
| `opftddt_updatetotals` | Update totals | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/OPFTDDT_UPDATETOTALS.xml` |
<!-- /knowledge-extract:functions -->

Revise cada XML en `src-db/database/model/` para el cuerpo exacto.
