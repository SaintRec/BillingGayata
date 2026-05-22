---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.laboratory]
---

# Module overview — Laboratory

## Functional

**Laboratory** soporta el ciclo completo de análisis clínicos vinculado a **pedidos de venta** y **convenios**.

**Actores:** admisión/lab (pedido y paciente), patólogo/técnico (diagnóstico), facturación (convenio/copago), comisiones médicas.

**Ventanas clave:** *Convenios*, *Diagnóstico*, *Entrega de Resultados*, *CIE-10*, *Comisiones*, informes de convenios/comisiones.

**Flujo:** pedido con convenio (`EM_Slab_Isagreement`) → **Preliminary** / **Diagnosed** → **Delivery** → factura convenio (`slab_agreement_invoice`) → **Insert Commissions** / informes.

**Prefijo `SLAB`.** Requiere plantilla `laboratory.template` para reglas UI en pedido. Sin dependencias declaradas en XML (operativamente Core + template).
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/laboratory` |
| Web | `web/ec.com.sidesoft.laboratory/` |

### Declared dependencies

- *(ninguna en AD_MODULE_DEPENDENCY.xml)*

### Version

**0.0.1** (from `AD_MODULE.xml`).

### DB prefix

`SLAB`
