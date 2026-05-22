package ec.com.sidesoft.laboratory.ad_callouts;

import javax.servlet.ServletException;

import org.openbravo.dal.core.OBContext;
import org.openbravo.erpCommon.ad_callouts.SimpleCallout;
import org.openbravo.erpCommon.utility.Utility;

public class Slab_ValidateChecksCommissions extends SimpleCallout {
  private static final long serialVersionUID = 1L;

  @Override
  protected void execute(CalloutInfo info) throws ServletException {

    int intCount = 0;
    String strTreatingDoctor = info.getStringParameter("inpistreatingdoctor", null);
    String strDoctor = info.getStringParameter("inpisdoctor", null);
    String strVisitor = info.getStringParameter("inpisvisitor", null);

    if (strTreatingDoctor.equals("Y")) {
      intCount = intCount + 1;
    }
    if (strDoctor.equals("Y")) {
      intCount = intCount + 1;
    }
    if (strVisitor.equals("Y")) {
      intCount = intCount + 1;
    }

    if (intCount > 1) {
      String language = OBContext.getOBContext().getLanguage().getLanguage();
      String parsedMessage = Utility.messageBD(this, "Slab_ValidateChecksCommission", language);
      info.addResult("ERROR", parsedMessage);

    }

  }
}