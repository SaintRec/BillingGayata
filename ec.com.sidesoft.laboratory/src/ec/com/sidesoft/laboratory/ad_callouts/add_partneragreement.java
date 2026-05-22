package ec.com.sidesoft.laboratory.ad_callouts;

import java.util.List;

import javax.servlet.ServletException;
import org.openbravo.dal.service.OBDal;
import org.openbravo.erpCommon.ad_callouts.SimpleCallout;
import ec.com.sidesoft.laboratory.slabagreement;

public class add_partneragreement extends SimpleCallout {

  private static final long serialVersionUID = 1L;

@Override
  protected void execute(CalloutInfo info) throws ServletException {
    // TODO Auto-generated method stub
	  String StrslabAgreementId = info.getStringParameter("inpemSlabAgreementID", null);
      
	slabagreement objagreement = OBDal.getInstance().get(slabagreement.class, StrslabAgreementId);
			  
	  if (!objagreement.getBpartner().equals("") || !objagreement.getBpartner().equals(null))
	  {
		  info.addResult("inpcBpartnerId", objagreement.getBpartner());
	  }
  }

}
