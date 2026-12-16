//
// (C) 2013 Soffid
//
//

package com.soffid.iam.base.service.ejb;
/**
 * EJB MonitoringReportService
 */
public interface MonitoringReportService

 {

	java.lang.String buildGeminiJsonPayload()
	throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception;

	java.lang.String getDailyMonitoringReport()
	throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception;

}
