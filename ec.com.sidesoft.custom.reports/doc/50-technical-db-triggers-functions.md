---
topic: db_triggers_functions
keywords: [postgresql, triggers, functions]
---

# Technical — database triggers and functions

## Functional

**0 triggers** en este módulo. **22 funciones `SESCR_*`:** formateo numérico/fecha, concatenación de impuestos, lectura de documentos vinculados, etc.

Si un informe falla, revisar función PL referenciada en JRXML y permisos del rol sobre el proceso.
<!-- knowledge-manual-functional -->


## Technical

### Triggers (detalle por tabla y evento)

<!-- knowledge-extract:triggers -->
| Trigger | Tabla | Momento | Eventos | Qué hace (resumen) | Archivo XML |
| --- | --- | --- | --- | --- | --- |
| *(sin triggers)* | — | — | — | — | — |
<!-- /knowledge-extract:triggers -->

### Funciones PL/pgSQL (enlazadas a botones)

<!-- knowledge-extract:functions -->
| Función PL/pgSQL | Proceso / botón (es_ES) | Qué hace (resumen) | Validaciones / errores | Archivo |
| --- | --- | --- | --- | --- |
| `sescr_cnvrt_numtoletters_usa` | — | RAISE NOTICE '%','RESULT v_tnumero = ' || to_char(i) || '=' ||to_char(v_tnumero);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas v_tnumero = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayo… | RAISE NOTICE '%','RESULT v_tnumero = ' || to_char(i) || '=' ||to_char(v_tnumero);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas v_tnumero = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas = ' || v_armar_texto_d;; RAISE NOTICE '%','RESULT mayor a 200 v_number_test = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayor a 200 vTexto2 = ' || vTexto;; RAISE NOTICE '%','v_tnumero= ' || to_char(v_tnumero); | `model/functions/SESCR_CNVRT_NUMTOLETTERS_USA.xml` |
| `sescr_convert_numbertoletters` | — | RAISE NOTICE '%','RESULT v_tnumero = ' || to_char(i) || '=' ||to_char(v_tnumero);; RAISE NOTICE '%','RESULT v_number_test = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas… | RAISE NOTICE '%','RESULT v_tnumero = ' || to_char(i) || '=' ||to_char(v_tnumero);; RAISE NOTICE '%','RESULT v_number_test = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas v_tnumero = ' || to_char(v_number_test);; RAISE NOTICE '%','RESULT mayor a 100 y menor a 900 solo centenas = ' || v_armar_texto_d;; RAISE NOTICE '%','RESULT v_tnumero >= 101 and v_tnumero <200 v_number_test = ' || to_char(v_tnumero);; RAISE NOTICE '%','RESULT v_tnumero >= 101 and v_tnumero <200 v_number_test = ' || vTexto ; | `model/functions/SESCR_CONVERT_NUMBERTOLETTERS.xml` |
| `sescr_cost_at_date` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_COST_AT_DATE.xml` |
| `sescr_date_multilanguage` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_DATE_MULTILANGUAGE.xml` |
| `sescr_datebirthday` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_DATEBIRTHDAY.xml` |
| `sescr_get_costcentertrans` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GET_COSTCENTERTRANS.xml` |
| `sescr_get_label_trl` | — | Se crean ElseIf para que si ya evaluó un típo no tenga que evaluar los otros. | Se crean ElseIf para que si ya evaluó un típo no tenga que evaluar los otros. | `model/functions/SESCR_GET_LABEL_TRL.xml` |
| `sescr_get_payment_concat` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GET_PAYMENT_CONCAT.xml` |
| `sescr_get_tax_concat` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GET_TAX_CONCAT.xml` |
| `sescr_getall_costcenter` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETALL_COSTCENTER.xml` |
| `sescr_getdocument_invoice` | — | left join c_order co on co.c_order_id = col.c_order_id | left join c_order co on co.c_order_id = col.c_order_id | `model/functions/SESCR_GETDOCUMENT_INVOICE.xml` |
| `sescr_getlastcost` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETLASTCOST.xml` |
| `sescr_getlastpurchaserate` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETLASTPURCHASERATE.xml` |
| `sescr_getmaxdateofpricelist` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETMAXDATEOFPRICELIST.xml` |
| `sescr_getprodpricelistsales` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETPRODPRICELISTSALES.xml` |
| `sescr_getuser` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_GETUSER.xml` |
| `sescr_monthtoletters` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_MONTHTOLETTERS.xml` |
| `sescr_returndocumentno` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_RETURNDOCUMENTNO.xml` |
| `sescr_returntax` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_RETURNTAX.xml` |
| `sescr_transprocessdeposit` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_TRANSPROCESSDEPOSIT.xml` |
| `sescr_transprocesspayment` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_TRANSPROCESSPAYMENT.xml` |
| `sescr_years_month` | — | Rutina PL/pgSQL del módulo (ver cuerpo en XML). | — | `model/functions/SESCR_YEARS_MONTH.xml` |
<!-- /knowledge-extract:functions -->

Revise cada XML en `src-db/database/model/` para el cuerpo exacto.
