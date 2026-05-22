---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.custom.reports.template]
---

# Module overview — Template - Customization - Print Reports Generics

## Functional

**Template - Customization - Print Reports Generics** cablea informes ya definidos en `ec.com.sidesoft.custom.reports` a **pestañas core** (`AD_TAB.AD_PROCESS_ID`) y ajusta visibilidad de campos en factura.

**Actores:** consultor de despliegue / funcional ERP.

**Alcance:** asignar procesos como *GENERIC - PRINT WITHHOLDING*, *GENERIC PRINT CHECK PAYMENT*, *GENERIC - PRINT GOODS MOVEMENTS*, etc., a tabs concretos (IDs en `configScript.xml`).

**Dependencias:** Skin 2.50→3.00, módulo **custom.reports** ≥1.0.1.

**No cubre:** definición de plantillas JRXML ni funciones SQL (módulo base).
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/custom/reports/template` |
| Web | `web/ec.com.sidesoft.custom.reports.template/` |

### Declared dependencies

- 2.50 to 3.00 Compatibility Skin
- Customization -Print Reports Generics

### Version

**1.0.1** (from `AD_MODULE.xml`).

### DB prefix

*(sin prefijo en AD_MODULE_DBPREFIX)*
