---
topic: processes
keywords: [AD_PROCESS, process, botón, reporte]
---

# Functional — processes and buttons

## Functional

**3 informes:** *Print Sales Order Laboratory*, *Print Delivery Result*, *Print Ticket Line* (Jasper).

**8 botones de acción:** *Preliminary*, *Diagnosed*, *Delivery*, *Reactivate*, *Reactivate Diagnostic*, *Insert Commissions*, *slab_agreement_invoice*, *Report of Commissions*.

| Botón | Función PL (típica) | Efecto |
|-------|----------------------|--------|
| Preliminary | `SLAB_PRELIMINARY_DIAG` | Marca estudio en preliminar |
| Diagnosed | `SLAB_DIAGNOSED` | Cierra fase diagnóstica |
| Delivery | `SLAB_DELIVERY` | Registra entrega de resultados al paciente |
| slab_agreement_invoice | `SLAB_AGREEMENT_INVOICE` | Genera facturación según convenio/copago |
| Insert Commissions | `SLAB_INSERT_COMMISSIONS` | Calcula comisiones según setup |

Matriz detallada en tablas `knowledge-extract` inferiores.
<!-- knowledge-manual-functional -->


## Technical

Origen: `AD_PROCESS.xml`, `AD_MODEL_OBJECT.xml`, `model/functions/`, `src/**/ad_process/*.java`, traducciones en `ec.com.sidesoft.laboratory.es_ES/referencedata/translation/`.

### Botones (toolbar, PL y Java)

<!-- knowledge-extract:process_buttons -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Diagnosticar | Diagnosed | slab_diagnosed | `slab_diagnosed` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | — |
| Botón (PL/pgSQL) | Entregar | Delivery | slab_delivery | `slab_delivery` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | — |
| Botón (PL/pgSQL) | Insertar Comisiones | Insert Commissions | slab_insert_commissions | `slab_insert_commissions` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Preliminar | Preliminary | slab_preliminary_diag | `slab_preliminary_diag` | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO | — |
| Botón (PL/pgSQL) | Reactivar Diagnóstico | Reactivate Diagnostic | Slab_Reactivate_diagnostic | `slab_reactivediagnostic` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Reactivate | Reactivate | Slab_Reactivate_Delivery | `slab_reactivedelivery` | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); | — |
| Botón (PL/pgSQL) | slab_agreement_invoice | slab_agreement_invoice | slab_agreement_invoice | `slab_agreement_invoice` | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de ti… | — |
| Proceso / otro | Reporte de Comisiones | Report of Commissions | Report of Commissions | *(OBUIAPP / manual)* | — | — |
<!-- /knowledge-extract:process_buttons -->

### Informes / reportes (Java servlet + JRXML)

<!-- knowledge-extract:process_reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | Print Delivery Result | Print Delivery Result | slab_print_delivery | Java `Rpt_ExamDelivery` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.java` |
| Reporte | Print Sales Order Laboratory | Print Sales Order Laboratory | Print Sales Order Laboratory | Java `Rpt_SalesOrderLaboratory` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.java` |
| Reporte | Print Ticket Line | Print Ticket Line | slab_print_ticketline | Java `Rpt_TicketLine` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLineGayata.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLine.java` |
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
| Reporte | Print Delivery Result | `Rpt_ExamDelivery` | Informe (servlet PDF) | `—` | ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.jrxml | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.java` |
| Reporte | Print Sales Order Laboratory | `Rpt_SalesOrderLaboratory` | Informe (servlet PDF) | `—` | ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.jrxml | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.java` |
| Reporte | Print Ticket Line | `Rpt_TicketLine` | Informe (servlet PDF) | `—` | ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLineGayata.jrxml | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLine.java` |
<!-- /knowledge-extract:java_processes -->

### Resumen botones (legacy)

<!-- knowledge-extract:processes -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Diagnosticar | Diagnosed | slab_diagnosed | `slab_diagnosed` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | — |
| Botón (PL/pgSQL) | Entregar | Delivery | slab_delivery | `slab_delivery` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | — |
| Botón (PL/pgSQL) | Insertar Comisiones | Insert Commissions | slab_insert_commissions | `slab_insert_commissions` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Preliminar | Preliminary | slab_preliminary_diag | `slab_preliminary_diag` | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO | — |
| Botón (PL/pgSQL) | Reactivar Diagnóstico | Reactivate Diagnostic | Slab_Reactivate_diagnostic | `slab_reactivediagnostic` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Reactivate | Reactivate | Slab_Reactivate_Delivery | `slab_reactivedelivery` | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); | — |
| Botón (PL/pgSQL) | slab_agreement_invoice | slab_agreement_invoice | slab_agreement_invoice | `slab_agreement_invoice` | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de ti… | — |
| Proceso / otro | Reporte de Comisiones | Report of Commissions | Report of Commissions | *(OBUIAPP / manual)* | — | — |
<!-- /knowledge-extract:processes -->

### Detalle validaciones

<!-- knowledge-extract:processes_detail -->
| Tipo | Botón (es_ES) | NAME | Implementación | Qué hace | Validaciones / Java |
| --- | --- | --- | --- | --- | --- |
| Botón (PL/pgSQL) | Diagnosticar | Diagnosed | PL `slab_diagnosed` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO |
| Botón (PL/pgSQL) | Entregar | Delivery | PL `slab_delivery` | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO |
| Botón (PL/pgSQL) | Insertar Comisiones | Insert Commissions | PL `slab_insert_commissions` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Preliminar | Preliminary | PL `slab_preliminary_diag` | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO |
| Botón (PL/pgSQL) | Reactivar Diagnóstico | Reactivate Diagnostic | PL `slab_reactivediagnostic` | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — |
| Botón (PL/pgSQL) | Reactivate | Reactivate | PL `slab_reactivedelivery` | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); |
| Botón (PL/pgSQL) | slab_agreement_invoice | slab_agreement_invoice | PL `slab_agreement_invoice` | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de ti… | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de tipo de documento; Actualiza el total de las lineas de pedido de venta; VALIDA QUE EXISTA LINEAS EN EL PEDIDO DE VENTA |
| Proceso / otro | Reporte de Comisiones | Report of Commissions | — | — | — |
<!-- /knowledge-extract:processes_detail -->

### Informes (tabla compacta)

<!-- knowledge-extract:reports -->
| Tipo | Texto (es_ES) | NAME | VALUE | Implementación | Detalle Java / PL | Clase y ruta |
| --- | --- | --- | --- | --- | --- | --- |
| Reporte | Print Delivery Result | Print Delivery Result | slab_print_delivery | Java `Rpt_ExamDelivery` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_ExamDelivery.java` |
| Reporte | Print Sales Order Laboratory | Print Sales Order Laboratory | Print Sales Order Laboratory | Java `Rpt_SalesOrderLaboratory` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_SalesOrderLaboratory.java` |
| Reporte | Print Ticket Line | Print Ticket Line | slab_print_ticketline | Java `Rpt_TicketLine` (AD_MODEL_OBJECT `S`) | Genera PDF desde JRXML `ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLineGayata.jrxml`; contexto sesión `—`. | `src/ec/com/sidesoft/laboratory/ad_reports/Rpt_TicketLine.java` |
<!-- /knowledge-extract:reports -->
