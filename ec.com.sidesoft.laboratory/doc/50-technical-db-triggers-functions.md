---
topic: db_triggers_functions
keywords: [postgresql, triggers, functions]
---

# Technical — database triggers and functions

## Functional

**Triggers notables:** `SLAB_ORDER_ISAGREEMENT_TRG` (pedido y convenio), `SLAB_VALIDATENUMBERLINES_TRG`, `SLAB_IDENTIFICATION_TRG` (paciente), `SLAB_INSERT_COMMISSIONS_TRG`, `SLAB_SUMTOTALAGREEMNT_TRG`.

**Funciones de botón:** `SLAB_PRELIMINARY_DIAG`, `SLAB_DIAGNOSED`, `SLAB_DELIVERY`, `SLAB_AGREEMENT_INVOICE`, `SLAB_INSERT_COMMISSIONS`, `SLAB_CORDER_ISAGREEMENT`, `SLAB_TOTALORDER`.

Errores al guardar pedido/línea: revisar mensaje `RAISE` en trigger o función invocada.
<!-- knowledge-manual-functional -->


## Technical

### Triggers (detalle por tabla y evento)

<!-- knowledge-extract:triggers -->
| Trigger | Tabla | Momento | Eventos | Qué hace (resumen) | Archivo XML |
| --- | --- | --- | --- | --- | --- |
| `SLAB_COPY_VALUETAXID_TRG` | `c_bpartner` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_COPY_VALUETAXID_TRG.xml` |
| `SLAB_INSERT_COMMISSIONS_TRG` | `c_bpartner` | after | INSERT | Generar un nuevo ID para slab_commissions_setup; Realizar la inserción en slab_commissions_setup | `model/triggers/SLAB_INSERT_COMMISSIONS_TRG.xml` |
| `SLAB_OLDPARTNER_NAME_TRG` | `c_bpartner` | before | INSERT/UPDATE | raise exception '%','em_slab_old_name ' || COALESCE(v_BPartnerNameOld,''); --OBTG:-20000--; raise exception '%',' NAME OLD= ' || old.name || ' NAME NEW= ' || new.name || ' em_slab_old_name = ' || v_BPartnerNameOld || CO… | `model/triggers/SLAB_OLDPARTNER_NAME_TRG.xml` |
| `SLAB_ORDER_ISAGREEMENT_TRG` | `c_order` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_ORDER_ISAGREEMENT_TRG.xml` |
| `SLAB_VALIDAFIELDAGREEMENT_TRG` | `c_order` | before | INSERT/UPDATE | Vaalida que el campo paciente sea obligatorio; Validacion campos obligatorios; Validacion de tercero que no pertenece al convenio | `model/triggers/SLAB_VALIDAFIELDAGREEMENT_TRG.xml` |
| `SLAB_VALIDATENUMBERLINES_TRG` | `c_order` | after | INSERT/UPDATE | No se ha configurado el número de líneas para esta Organización; El pedido sobrepasa el número de líneas permitido; Valida el número de líneas de la configuración; Valida si esta vacio el campo número de líneas en la or… | `model/triggers/SLAB_VALIDATENUMBERLINES_TRG.xml` |
| `SLAB_SUMTOTALAGREEMNT_TRG` | `c_orderline` | before | INSERT/UPDATE/DELETE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_SUMTOTALAGREEMNT_TRG.xml` |
| `SLAB_UPDATE_DESC` | `m_product` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_UPDATE_DESC.xml` |
| `SLAB_RESERVATIONVALIDATE_TRG` | `obre_reservation` | before | INSERT/UPDATE | Validación reutilizable de campos. | `model/triggers/SLAB_RESERVATIONVALIDATE_TRG.xml` |
| `SLAB_IDENTIFICATION_TRG` | `slab_patient` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_IDENTIFICATION_TRG.xml` |
| `SLAB_PATIENT_NAMES_TRG` | `slab_patient` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_PATIENT_NAMES_TRG.xml` |
| `SLAB_PATIENT_YEAR_TRG` | `slab_patient` | before | INSERT/UPDATE | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_PATIENT_YEAR_TRG.xml` |
| `SLAB_UPDATEIDENTIFICATION_TRG` | `slab_patient` | before | INSERT | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | `model/triggers/SLAB_UPDATEIDENTIFICATION_TRG.xml` |
<!-- /knowledge-extract:triggers -->

### Funciones PL/pgSQL (enlazadas a botones)

<!-- knowledge-extract:functions -->
| Función PL/pgSQL | Proceso / botón (es_ES) | Qué hace (resumen) | Validaciones / errores | Archivo |
| --- | --- | --- | --- | --- |
| `slab_agreement_invoice` | slab_agreement_invoice | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de ti… | El valor del campo Im. línea no puede ser menor igual al campo Total copago; ACTUALIZA EL ESTADO DE LA ENAJEACION A DESPROCESADO; where to_date(to_char(c.created,'dd-mm-yyyy')) = '20-12-2016'; Actualiza secuencual de tipo de documento; Actualiza el total de las lineas de pedido de venta; VALIDA QUE EXISTA LINEAS EN EL PEDIDO DE VENTA | `model/functions/SLAB_AGREEMENT_INVOICE.xml` |
| `slab_corder_isagreement` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_CORDER_ISAGREEMENT.xml` |
| `slab_delivery` | Entregar | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | `model/functions/SLAB_DELIVERY.xml` |
| `slab_diagnosed` | Diagnosticar | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | ACTUALIZA EL ESTADO DE LA FACTURA A PROCESADO | `model/functions/SLAB_DIAGNOSED.xml` |
| `slab_get_suma_digito` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_GET_SUMA_DIGITO.xml` |
| `slab_insert_commissions` | Insertar Comisiones | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_INSERT_COMMISSIONS.xml` |
| `slab_preliminary_diag` | Preliminar | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO | Campo Diagnóstico no puede estar vacio linea@; Campo Médico no puede estar vacio linea@; ACTUALIZA EL ESTADO DE LA ORDEN A PROCESADO | `model/functions/SLAB_PRELIMINARY_DIAG.xml` |
| `slab_reactivedelivery` | Reactivate | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); | RAISE_APPLICATION_ERROR(-20000, v_ReactivateDelivery); | `model/functions/SLAB_REACTIVEDELIVERY.xml` |
| `slab_reactivediagnostic` | Reactivar Diagnóstico | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_REACTIVEDIAGNOSTIC.xml` |
| `slab_sumtime` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_SUMTIME.xml` |
| `slab_totalorder` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SLAB_TOTALORDER.xml` |
<!-- /knowledge-extract:functions -->

Revise cada XML en `src-db/database/model/` para el cuerpo exacto.
