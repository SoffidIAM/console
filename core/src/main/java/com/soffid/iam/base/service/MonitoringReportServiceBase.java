//
// (C) 2013 Soffid
//
//

package com.soffid.iam.base.service;
import org.springframework.transaction.annotation.Transactional;
/**
 * <p> 
 * Spring Service base class for <code>com.soffid.iam.base.service.MonitoringReportService</code>,
 * provides access to all services and entities referenced by this service. 
 * </p>
 * 
 * see com.soffid.iam.base.service.MonitoringReportService
 */
public abstract class MonitoringReportServiceBase
	implements com.soffid.iam.base.service.MonitoringReportService
 {
	private com.soffid.iam.base.model.AccountEntityDao accountEntityDao;

	/**
	 * Sets reference to <code>accountEntityDao</code>.
	 */
	public void setAccountEntityDao (com.soffid.iam.base.model.AccountEntityDao accountEntityDao) {
		this.accountEntityDao = accountEntityDao;
	}

	/**
	 * Gets reference to <code>accountEntityDao</code>.
	 */
	public com.soffid.iam.base.model.AccountEntityDao getAccountEntityDao () {
		return accountEntityDao;
	}

	private com.soffid.iam.rc.model.AuditEntityDao auditEntityDao;

	/**
	 * Sets reference to <code>auditEntityDao</code>.
	 */
	public void setAuditEntityDao (com.soffid.iam.rc.model.AuditEntityDao auditEntityDao) {
		this.auditEntityDao = auditEntityDao;
	}

	/**
	 * Gets reference to <code>auditEntityDao</code>.
	 */
	public com.soffid.iam.rc.model.AuditEntityDao getAuditEntityDao () {
		return auditEntityDao;
	}

	private com.soffid.iam.bpm.service.BpmEngine bpmEngine;

	/**
	 * Sets reference to <code>bpmEngine</code>.
	 */
	public void setBpmEngine (com.soffid.iam.bpm.service.BpmEngine bpmEngine) {
		this.bpmEngine = bpmEngine;
	}

	/**
	 * Gets reference to <code>bpmEngine</code>.
	 */
	public com.soffid.iam.bpm.service.BpmEngine getBpmEngine () {
		return bpmEngine;
	}

	private com.soffid.iam.base.model.DailyReportEntityDao dailyReportEntityDao;

	/**
	 * Sets reference to <code>dailyReportEntityDao</code>.
	 */
	public void setDailyReportEntityDao (com.soffid.iam.base.model.DailyReportEntityDao dailyReportEntityDao) {
		this.dailyReportEntityDao = dailyReportEntityDao;
	}

	/**
	 * Gets reference to <code>dailyReportEntityDao</code>.
	 */
	public com.soffid.iam.base.model.DailyReportEntityDao getDailyReportEntityDao () {
		return dailyReportEntityDao;
	}

	private com.soffid.iam.sync.model.ScheduledTaskEntityDao scheduledTaskEntityDao;

	/**
	 * Sets reference to <code>scheduledTaskEntityDao</code>.
	 */
	public void setScheduledTaskEntityDao (com.soffid.iam.sync.model.ScheduledTaskEntityDao scheduledTaskEntityDao) {
		this.scheduledTaskEntityDao = scheduledTaskEntityDao;
	}

	/**
	 * Gets reference to <code>scheduledTaskEntityDao</code>.
	 */
	public com.soffid.iam.sync.model.ScheduledTaskEntityDao getScheduledTaskEntityDao () {
		return scheduledTaskEntityDao;
	}

	private com.soffid.iam.sync.model.ScheduledTaskLogEntityDao scheduledTaskLogEntityDao;

	/**
	 * Sets reference to <code>scheduledTaskLogEntityDao</code>.
	 */
	public void setScheduledTaskLogEntityDao (com.soffid.iam.sync.model.ScheduledTaskLogEntityDao scheduledTaskLogEntityDao) {
		this.scheduledTaskLogEntityDao = scheduledTaskLogEntityDao;
	}

	/**
	 * Gets reference to <code>scheduledTaskLogEntityDao</code>.
	 */
	public com.soffid.iam.sync.model.ScheduledTaskLogEntityDao getScheduledTaskLogEntityDao () {
		return scheduledTaskLogEntityDao;
	}

	private com.soffid.iam.base.service.StatsService statsService;

	/**
	 * Sets reference to <code>statsService</code>.
	 */
	public void setStatsService (com.soffid.iam.base.service.StatsService statsService) {
		this.statsService = statsService;
	}

	/**
	 * Gets reference to <code>statsService</code>.
	 */
	public com.soffid.iam.base.service.StatsService getStatsService () {
		return statsService;
	}

	private com.soffid.iam.sync.service.SyncServerService syncServerService;

	/**
	 * Sets reference to <code>syncServerService</code>.
	 */
	public void setSyncServerService (com.soffid.iam.sync.service.SyncServerService syncServerService) {
		this.syncServerService = syncServerService;
	}

	/**
	 * Gets reference to <code>syncServerService</code>.
	 */
	public com.soffid.iam.sync.service.SyncServerService getSyncServerService () {
		return syncServerService;
	}

	private com.soffid.iam.iga.model.SystemEntityDao systemEntityDao;

	/**
	 * Sets reference to <code>systemEntityDao</code>.
	 */
	public void setSystemEntityDao (com.soffid.iam.iga.model.SystemEntityDao systemEntityDao) {
		this.systemEntityDao = systemEntityDao;
	}

	/**
	 * Gets reference to <code>systemEntityDao</code>.
	 */
	public com.soffid.iam.iga.model.SystemEntityDao getSystemEntityDao () {
		return systemEntityDao;
	}

	private com.soffid.iam.base.model.UserEntityDao userEntityDao;

	/**
	 * Sets reference to <code>userEntityDao</code>.
	 */
	public void setUserEntityDao (com.soffid.iam.base.model.UserEntityDao userEntityDao) {
		this.userEntityDao = userEntityDao;
	}

	/**
	 * Gets reference to <code>userEntityDao</code>.
	 */
	public com.soffid.iam.base.model.UserEntityDao getUserEntityDao () {
		return userEntityDao;
	}


	/**
	 * @see com.soffid.iam.base.service.MonitoringReportService#	 * @see com.soffid.iam.base.service.MonitoringReportService#java.lang.String buildGeminiJsonPayload()
	 */
	@Transactional(rollbackFor={java.lang.Exception.class})
	public java.lang.String buildGeminiJsonPayload()
		throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception
	{
		Object[] __r = (Object[]) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction<Object>() {
			public Object run() {
				try {
					return new Object[] {handleBuildGeminiJsonPayload()};
				} catch (Throwable th) {
					return new Object[] {null,th};
				}
			}
		});
		if (__r.length == 1 ) 
			return (java.lang.String) __r[0];
		if (__r[1] instanceof java.lang.Exception) 
			throw (java.lang.Exception) __r[1];
		if (__r[1] instanceof com.soffid.iam.exception.InternalErrorException) 
			throw (com.soffid.iam.exception.InternalErrorException) __r[1];
		org.apache.commons.logging.LogFactory.getLog(com.soffid.iam.base.service.MonitoringReportService.class).
			warn ("Error on MonitoringReportService.buildGeminiJsonPayload", (Throwable) __r[1]);
		throw new com.soffid.iam.exception.InternalErrorException(
			"Unexpected error on MonitoringReportService.buildGeminiJsonPayload", (Throwable) __r[1]);
	}

	protected abstract java.lang.String handleBuildGeminiJsonPayload() throws Exception;

	/**
	 * @see com.soffid.iam.base.service.MonitoringReportService#	 * @see com.soffid.iam.base.service.MonitoringReportService#java.lang.String getDailyMonitoringReport()
	 */
	@Transactional(rollbackFor={java.lang.Exception.class})
	public java.lang.String getDailyMonitoringReport()
		throws com.soffid.iam.exception.InternalErrorException, java.lang.Exception
	{
		Object[] __r = (Object[]) java.security.AccessController.doPrivileged(new java.security.PrivilegedAction<Object>() {
			public Object run() {
				try {
					return new Object[] {handleGetDailyMonitoringReport()};
				} catch (Throwable th) {
					return new Object[] {null,th};
				}
			}
		});
		if (__r.length == 1 ) 
			return (java.lang.String) __r[0];
		if (__r[1] instanceof java.lang.Exception) 
			throw (java.lang.Exception) __r[1];
		if (__r[1] instanceof com.soffid.iam.exception.InternalErrorException) 
			throw (com.soffid.iam.exception.InternalErrorException) __r[1];
		org.apache.commons.logging.LogFactory.getLog(com.soffid.iam.base.service.MonitoringReportService.class).
			warn ("Error on MonitoringReportService.getDailyMonitoringReport", (Throwable) __r[1]);
		throw new com.soffid.iam.exception.InternalErrorException(
			"Unexpected error on MonitoringReportService.getDailyMonitoringReport", (Throwable) __r[1]);
	}

	protected abstract java.lang.String handleGetDailyMonitoringReport() throws Exception;

	/**
	 * Gets the current <code>principal</code> if one has been set,
	 * otherwise returns <code>null</code>.
	 *
	 * @return the current principal
	 */
	protected java.security.Principal getPrincipal()
	{
		return com.soffid.iam.PrincipalStore.get();
	}

}
