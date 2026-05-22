package ec.com.sidesoft.laboratory.event;

import javax.enterprise.event.Observes;

import org.openbravo.base.exception.OBException;
import org.openbravo.base.model.Entity;
import org.openbravo.base.model.ModelProvider;
import org.openbravo.client.kernel.event.EntityNewEvent;
import org.openbravo.client.kernel.event.EntityPersistenceEventObserver;
import org.openbravo.client.kernel.event.EntityUpdateEvent;
import org.openbravo.dal.core.OBContext;
import org.openbravo.database.ConnectionProvider;
import org.openbravo.erpCommon.utility.Utility;
import org.openbravo.service.db.DalConnectionProvider;

import ec.com.sidesoft.laboratory.SlabCommissionsSetup;

public class Slab_ValidateRecordCheckCommissionsEvent extends EntityPersistenceEventObserver {

  private static Entity[] entities = { ModelProvider.getInstance().getEntity(
      SlabCommissionsSetup.ENTITY_NAME) };

  @Override
  protected Entity[] getObservedEntities() {
    return entities;
  }

  public void onSave(@Observes EntityNewEvent event) {
    if (!isValidEvent(event)) {
      return;
    }

    ConnectionProvider conn = new DalConnectionProvider(false);
    String language = OBContext.getOBContext().getLanguage().getLanguage();

    final SlabCommissionsSetup SlabCommissionEvent = (SlabCommissionsSetup) event
        .getTargetInstance();

    int intCount = 0;
    boolean blTreatingDoctor = SlabCommissionEvent.isTreatingdoctor();
    boolean blDoctor = SlabCommissionEvent.isDoctor();
    boolean blVisitor = SlabCommissionEvent.isVisitor();

    if (blTreatingDoctor) {
      intCount = intCount + 1;
    }
    if (blDoctor) {
      intCount = intCount + 1;
    }
    if (blVisitor) {
      intCount = intCount + 1;
    }

    if (intCount > 1) {
      throw new OBException(Utility.messageBD(conn, "@Slab_ValidateChecksCommission@", language));
    }
  }

  public void onUpdate(@Observes EntityUpdateEvent event) {
    if (!isValidEvent(event)) {
      return;
    }

    ConnectionProvider conn = new DalConnectionProvider(false);
    String language = OBContext.getOBContext().getLanguage().getLanguage();

    final SlabCommissionsSetup SlabCommissionEvent = (SlabCommissionsSetup) event
        .getTargetInstance();

    int intCount = 0;
    boolean blTreatingDoctor = SlabCommissionEvent.isTreatingdoctor();
    boolean blDoctor = SlabCommissionEvent.isDoctor();
    boolean blVisitor = SlabCommissionEvent.isVisitor();

    if (blTreatingDoctor) {
      intCount = intCount + 1;
    }
    if (blDoctor) {
      intCount = intCount + 1;
    }
    if (blVisitor) {
      intCount = intCount + 1;
    }

    if (intCount > 1) {
      throw new OBException(
          Utility
              .messageBD(
                  conn,
                  "@No se puede seleccionar 2 o 3 opciones a la vez, eliga una de las opciones: \n* Doctor\n* Médico Tratante\n* Visitador@",
                  language));
    }

  }
}
