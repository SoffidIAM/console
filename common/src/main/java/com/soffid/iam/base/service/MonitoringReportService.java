//
// (C) 2013 Soffid
//
//

package com.soffid.iam.base.service;
/**
 * Service MonitoringReportService
 */
public interface MonitoringReportService {
	public final static String SERVICE_NAME = "com.soffid.iam.base.service.MonitoringReportService";

	/**
	 * Operation buildGeminiJsonPayload

	 * @return 
	 */
	java.lang.String buildGeminiJsonPayload()
			throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception;

	/**
	 * Operation getDailyMonitoringReport

	 * @return 
	 */
	java.lang.String getDailyMonitoringReport()
			throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception;

}
