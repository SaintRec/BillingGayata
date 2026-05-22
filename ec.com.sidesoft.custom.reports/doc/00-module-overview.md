---
topic: module_overview
keywords: [openbravo, ec.com.sidesoft.custom.reports]
---

# Module overview — Customization -Print Reports Generics

## Functional

**Customization - Print Reports Generics** centraliza reportes reutilizables que leen parámetros de sesión/registro actual y plantillas almacenadas en BD.

**Actores:** contabilidad, tesorería, almacén, ventas (según informe).

**Flujo:** (1) Parametrizar plantilla en **Configuración - Plantillas de Reportes**; (2) abrir documento en ventana estándar (factura, pago, etc.); (3) ejecutar informe **GENERIC - …** desde toolbar (cableado por módulo `.template`).

**Dependencias:** Skin 2.50→3.00.

**22 funciones PL `SESCR_*`:** utilidades (número a letras, fechas, impuestos concatenados, costos, etc.) usadas por Jasper o procesos.
<!-- knowledge-manual-functional -->


## Technical

| Item | Location |
|------|----------|
| Module descriptor | `src-db/database/sourcedata/AD_MODULE.xml` |
| Dependencies | `src-db/database/sourcedata/AD_MODULE_DEPENDENCY.xml` |
| Application dictionary | `src-db/database/sourcedata/` |
| Physical model | `src-db/database/model/tables/`, `triggers/`, `functions/`, `views/` |
| Core extensions | `src-db/database/model/modifiedTables/` |
| Java | `src/ec/com/sidesoft/custom/reports` |
| Web | `web/ec.com.sidesoft.custom.reports/` |

### Declared dependencies

- 2.50 to 3.00 Compatibility Skin

### Version

**1.0.1** (from `AD_MODULE.xml`).

### DB prefix

`SESCR`
