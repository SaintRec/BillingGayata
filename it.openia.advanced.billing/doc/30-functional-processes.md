---
topic: processes
keywords: [AD_PROCESS, process, botón, reporte]
---

# Functional — processes and buttons

## Functional

**5 procesos** (todos acción, sin informes Jasper en diccionario):

| Proceso | Función | Efecto usuario |
|---------|---------|----------------|
| Filter | `OPFTDDT_FILTER` | Aplica criterios y carga candidatos a facturar |
| Generate draft invoices | `OPFTDDT_INVOICE` | Crea borradores en `OPFTDDT_MAIN` / líneas GS |
| Update totals | `OPFTDDT_UPDATETOTALS` | Recalcula importes del borrador |
| Delete draft invoices | `OPFTDDT_DELETE_INVOICES` | Elimina borradores (Openia; Sidesoft puede reemplazar proceso vía template) |
| Book Invoices | `OPFTDDT_BOOK_INVOICES` | Contabiliza / completa facturas |

Flujo: Filter → Generate → (opcional Update) → Book o Delete.
<!-- knowledge-manual-functional -->


## Technical

Origen: `AD_PROCESS.xml`, `AD_MODEL_OBJECT.xml`, `model/functions/`, `src/**/ad_process/*.java`, traducciones en *(no se detectó módulo `.es_ES`; tablas usan solo en_US)*.

### Botones (toolbar, PL y Java)

<!-- knowledge-extract:process_buttons -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Book Invoices | Book Invoices | opftddt_book | `opftddt_book_invoices` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | opftddt_delete_invoices | `opftddt_delete_invoices` | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | — |
| Botón (PL/pgSQL) | Filter | Filter | opftddt_filter | `opftddt_filter` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Generate draft invoices | Generate draft invoices | opftddt_generate_invoices | `opftddt_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client… | — |
| Botón (PL/pgSQL) | Update totals | Update totals | opftddt_main_updatetotals | `opftddt_updatetotals` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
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
| Botón (PL/pgSQL) | Book Invoices | Book Invoices | opftddt_book | `opftddt_book_invoices` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | opftddt_delete_invoices | `opftddt_delete_invoices` | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | — |
| Botón (PL/pgSQL) | Filter | Filter | opftddt_filter | `opftddt_filter` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Generate draft invoices | Generate draft invoices | opftddt_generate_invoices | `opftddt_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client… | — |
| Botón (PL/pgSQL) | Update totals | Update totals | opftddt_main_updatetotals | `opftddt_updatetotals` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
<!-- /knowledge-extract:processes -->

### Detalle validaciones

<!-- knowledge-extract:processes_detail -->
| Tipo | Botón (es_ES) | NAME | Implementación | Qué hace | Validaciones / Java |
| --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Book Invoices | Book Invoices | PL `opftddt_book_invoices` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Delete draft invoices | Delete draft invoices | PL `opftddt_delete_invoices` | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) | Delete all created Invoice Lines for Draft invoices; Delete all created Invoice Discounts for Draft invoices; Count the remaining (already completed invoices) |
| Botón (PL/pgSQL) | Filter | Filter | PL `opftddt_filter` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Generate draft invoices | Generate draft invoices | PL `opftddt_invoice` | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client… | v_ResultStrCount VARCHAR(20000) := ''; --OBTG:VARCHAR2--; v_ResultStrCountDocument VARCHAR(20000) := ''; --OBTG:VARCHAR2--; raise exception '%', v_inv.c_bpartner_id ;; raise exception '%', v_id || ' ' || v_inv.ad_client_id || ' ' || v_inv.ad_org_id || ' ' || v_inv.c_bpartner_id || ' ' || v_inv.fin_paymentmethod_id || ' ' || v_inv.m_pricelist_id || ' ' || v_inv.c_paymentterm_id || ' ' || v_inv.c_currency_id || ' ' || coalesce(v_inv.paymentrule, '') || ' ' || v_inv.c_bpartner_location_id || ' ' || v_inv.issotrx;; AND	cb.c_paymentterm_id = v_inv.c_paymentterm_id; Set the billing status to Preview and Update totals |
| Botón (PL/pgSQL) | Update totals | Update totals | PL `opftddt_updatetotals` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
<!-- /knowledge-extract:processes_detail -->

### Informes (tabla compacta)

<!-- knowledge-extract:reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| *(ninguno en este módulo)* | — | — | — | — | — | — |
<!-- /knowledge-extract:reports -->
