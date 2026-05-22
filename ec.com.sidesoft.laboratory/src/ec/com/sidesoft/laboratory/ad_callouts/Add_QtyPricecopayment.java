/*
 *************************************************************************
 * The contents of this file are subject to the Openbravo  Public  License
 * Version  1.1  (the  "License"),  being   the  Mozilla   Public  License
 * Version 1.1  with a permitted attribution clause; you may not  use this
 * file except in compliance with the License. You  may  obtain  a copy of
 * the License at http://www.openbravo.com/legal/license.html 
 * Software distributed under the License  is  distributed  on  an "AS IS"
 * basis, WITHOUT WARRANTY OF ANY KIND, either express or implied. See the
 * License for the specific  language  governing  rights  and  limitations
 * under the License. 
 * The Original Code is Openbravo ERP. 
 * The Initial Developer of the Original Code is Openbravo SLU 
 * All portions are Copyright (C) 2008-2012 Openbravo SLU 
 * All Rights Reserved. 
 * Contributor(s):  ______________________________________.
 ************************************************************************
 */
package ec.com.sidesoft.laboratory.ad_callouts;

import java.math.BigDecimal;
import java.util.List;

import javax.servlet.ServletException;

import org.hibernate.criterion.Restrictions;
import org.openbravo.dal.service.OBCriteria;
import org.openbravo.dal.service.OBDal;
import org.openbravo.erpCommon.ad_callouts.SimpleCallout;

import ec.com.sidesoft.laboratory.slabagreement;


public class Add_QtyPricecopayment extends SimpleCallout {
  private static final long serialVersionUID = 3653617759010780960L;
  private static final BigDecimal ZERO = BigDecimal.ZERO;

  @Override
  protected void execute(CalloutInfo info) throws ServletException {

      String strQtyOrdered = info.getStringParameter("inpqtyordered",null);
      String strpricecopayment = info.getStringParameter("inpemSlabPricecopayment",null);

      BigDecimal qtyOrdered = (strQtyOrdered.equals("") ? ZERO : new BigDecimal(strQtyOrdered));
      BigDecimal pricecopayment = (strpricecopayment.equals("") ? ZERO : new BigDecimal(strpricecopayment));

      
      BigDecimal lineNetAmt = qtyOrdered.multiply(pricecopayment);

      info.addResult("inpemSlabTotalcopayment", lineNetAmt);
		
  }
}
