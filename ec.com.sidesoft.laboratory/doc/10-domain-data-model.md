---
topic: data_model
keywords: [ec.com.sidesoft.laboratory, tables, triggers, unique, foreign key]
tables:
  - slab_agreement
  - slab_agreementline
  - slab_cie
  - slab_cieline
  - slab_comm_setup_percentage
  - slab_commissions_setup
  - slab_hmlg_agreemt
  - slab_patient
---

# Domain — data model

## Functional

**Maestros:** `SLAB_AGREEMENT` / `SLAB_AGREEMENTLINE` (convenio y tarifas), `SLAB_PATIENT`, `SLAB_CIE` / `SLAB_CIELINE` (catálogo diagnóstico), `SLAB_COMMISSIONS_SETUP`, `SLAB_COMM_SETUP_PERCENTAGE`, `SLAB_HMLG_AGREEMT`.

**Transaccional:** datos en `C_ORDER`, `C_ORDERLINE`, `C_INVOICE` (columnas `EM_Slab_*`), reservas `OBRE_RESERVATION`, posible enlace `OPFTDDT_*`.

**Vista:** `SLAB_AGREEMENTS_V` para consultas de convenios activos.

**Triggers (13):** validan líneas, identificación paciente, totales convenio, inserción comisiones, flags de acuerdo/copago en pedido.
<!-- knowledge-manual-functional -->


## Technical

### Physical tables (`src-db/database/model/tables/`)

<!-- knowledge-extract:physical_tables -->
| Tabla física |
| --- |
| `slab_agreement` |
| `slab_agreementline` |
| `slab_cie` |
| `slab_cieline` |
| `slab_comm_setup_percentage` |
| `slab_commissions_setup` |
| `slab_hmlg_agreemt` |
| `slab_patient` |
<!-- /knowledge-extract:physical_tables -->

### Catálogo de tablas (funcional y técnico)

<!-- knowledge-extract:tables_catalog -->
| Tabla | AD_TABLE (diccionario) | Triggers | UNIQUE | FK principales | Propósito (funcional) | Notas técnicas |
| --- | --- | --- | --- | --- | --- | --- |
| `slab_agreement` | slab_agreement | — | `SLAB_AGREEMENT_PARTNER` (c_bpartner_id, name); `SLAB_AGREEMENT_VALUE` (value) | c_bpartner_id→c_bpartner; ad_client_id→ad_client; ad_org_id→ad_org | Detalle enlazado a ad_client, ad_org, c_bpartner. | PK `slab_agreement_key`; Cols: value, name, c_bpartner_id, description, commission; `SLAB_AGREEMENT_CHK`: ISACTIVE IN ('Y', 'N') |
| `slab_agreementline` | slab_agreementline | — | — | slab_agreement_id→slab_agreement; ad_client_id→ad_client; ad_org_id→ad_org | Detalle enlazado a ad_client, ad_org, slab_agreement. | PK `slab_agreementline_key`; Cols: name, description, slab_agreement_id, parameter; `SLAB_AGREEMENTLINE_CHK`: ISACTIVE IN ('Y', 'N'); `SLAB_AGREEMENTLINE_PARAM`: PARAMETER IN ('Y', 'N') |
| `slab_cie` | slab_cie | — | — | ad_client_id→ad_client; ad_org_id→ad_org | Detalle enlazado a ad_client, ad_org. | PK `slab_cie_key`; Cols: code3, name, description; `SLAB_CIE_ISACTIV_CHK`: ISACTIVE IN ('Y', 'N') |
| `slab_cieline` | slab_cieline | — | — | slab_cie_id→slab_cie; ad_client_id→ad_client; ad_org_id→ad_org | Detalle enlazado a ad_client, ad_org, slab_cie. | PK `slab_cieline_key`; Cols: slab_cie_id, code4, name, description; `SLAB_CIELINE_ISACTIV_CHK`: ISACTIVE IN ('Y', 'N') |
| `slab_comm_setup_percentage` | slab_comm_setup_percentage | — | — | ad_client_id→ad_client; ad_org_id→ad_org; slab_commissions_setup_id→slab_commissions_setup; m_product_category_id→m_product_category | Detalle enlazado a ad_client, ad_org, slab_commissions_setup. | PK `slab_comm_setup_percent_key`; Cols: slab_commissions_setup_id, m_product_category_id, percentage; `SLAB_COM_STP_ISACTIVE_CHK`: ISACTIVE IN ('Y', 'N') |
| `slab_commissions_setup` | slab_commissions_setup | — | `SLAB_BPARTNER_UNQ` (c_bpartner_id) | ad_client_id→ad_client; ad_org_id→ad_org; c_bpartner_id→c_bpartner | Detalle enlazado a ad_client, ad_org, c_bpartner. | PK `slab_commissions_setup_key`; Cols: isdoctor, istreatingdoctor, isvisitor, c_bpartner_id, name; `SLAB_COM_SET_ISVISITOR_CHK`: ISVISITOR IN ('Y', 'N'); `SLAB_COM_SETUP_ISACTIVE_CHK`: ISACTIVE IN ('Y', 'N') (+1) |
| `slab_hmlg_agreemt` | slab_hmlg_agreemt | — | — | slab_agreement_id→slab_agreement; ad_client_id→ad_client; ad_org_id→ad_org; m_product_id→m_product | Detalle enlazado a ad_client, ad_org, slab_agreement. | PK `slab_hmlg_agreemt_key`; Cols: slab_agreement_id, alternatecod, description, m_product_id; `SLAB_HMLG_AGREEMT_CHK`: ISACTIVE IN ('Y', 'N') |
| `slab_patient` | slab_patient | `SLAB_IDENTIFICATION_TRG`; `SLAB_PATIENT_NAMES_TRG`; `SLAB_PATIENT_YEAR_TRG`; `SLAB_UPDATEIDENTIFICATION_TRG` | — | ad_client_id→ad_client; ad_org_id→ad_org; c_bpartner_id→c_bpartner | Detalle enlazado a ad_client, ad_org, c_bpartner. Validado por trigger(s): SLAB_IDENTIFICATION_TRG, SLAB_PATIENT_NAMES_TRG, SLAB_PATIENT_YEAR_TRG, SLAB_UPDATEIDENTIFICATION_TRG. | PK `slab_patient_key`; Cols: c_bpartner_id, name, lastname, birthdate, age; `SLAB_CIE_ISACTIV_CHK`: ISACTIVE IN ('Y', 'N') |
<!-- /knowledge-extract:tables_catalog -->

### AD_TABLE names (dictionary)

<!-- knowledge-extract:ad_tables -->
| AD_TABLE.NAME |
| --- |
| `slab_agreement` |
| `slab_agreementline` |
| `Slab_Agreements_V` |
| `slab_cie` |
| `slab_cieline` |
| `slab_comm_setup_percentage` |
| `slab_commissions_setup` |
| `slab_hmlg_agreemt` |
| `slab_patient` |
<!-- /knowledge-extract:ad_tables -->

### Modified core tables

`AD_ORG`, `C_BPARTNER`, `C_DOCTYPE`, `C_INVOICE`, `C_INVOICELINE`, `C_ORDER`, `C_ORDERLINE`, `M_PRODUCT`, `OBRE_RESERVATION`, `OPFTDDT_CONF`, `OPFTDDT_MAIN`

### Views

`SLAB_AGREEMENTS_V`
