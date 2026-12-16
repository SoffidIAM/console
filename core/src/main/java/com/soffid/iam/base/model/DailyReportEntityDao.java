//
// (C) 2013 Soffid
//
//

package com.soffid.iam.base.model;
/**
 * DAO for Entity DailyReportEntity
 * @see com.soffid.iam.base.model.DailyReportEntity
 */
public interface DailyReportEntityDao

{
	/**
	 * Operation findByDay
	 * @param date
	 * @return
	**/
	public com.soffid.iam.base.model.DailyReportEntity findByDay(
		java.lang.String date)  ;

	/**
	 * CriteriaSearchConfiguration finder
	 */
	public com.soffid.iam.base.model.DailyReportEntity findByDay(final com.soffid.iam.model.criteria.CriteriaSearchConfiguration criteria, java.lang.String date)
	;
	/**
	 *  Copy data to {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public void toDailyReport(com.soffid.iam.base.model.DailyReportEntity source, com.soffid.iam.base.api.DailyReport target) ;

	/**
	 *  Transforms to {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public com.soffid.iam.base.api.DailyReport toDailyReport(com.soffid.iam.base.model.DailyReportEntity entity) ;

	/**
	 *  Transforms to {@link com.soffid.iam.base.api.DailyReport} list 
	 */
	public java.util.List<com.soffid.iam.base.api.DailyReport> toDailyReportList (java.util.Collection<com.soffid.iam.base.model.DailyReportEntity> entities) ;

	/**
	 *  Copy data from {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public void dailyReportToEntity (com.soffid.iam.base.api.DailyReport source, com.soffid.iam.base.model.DailyReportEntity target, boolean copyIfNull) ;

	/**
	 *  Transforms from {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public com.soffid.iam.base.model.DailyReportEntity dailyReportToEntity (com.soffid.iam.base.api.DailyReport instance) ;

	/**
	 *  Transforms from {@link com.soffid.iam.base.api.DailyReport} list 
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity>  dailyReportToEntityList (java.util.Collection<com.soffid.iam.base.api.DailyReport> instances) ;

	/**
	 * Creates an instance of {@link com.soffid.iam.base.model.DailyReportEntity} .
	 */
	public com.soffid.iam.base.model.DailyReportEntity newDailyReportEntity();

	/**
	 * Adds an instance of {@link com.soffid.iam.base.model.DailyReportEntity} to the persistent store.
	 */
	public void create (com.soffid.iam.base.model.DailyReportEntity entity);

	/**
	 * Updates an instance of {@link com.soffid.iam.base.model.DailyReportEntity} at the persistent store.
	 */
	public void update (com.soffid.iam.base.model.DailyReportEntity entity);

	/**
	 * Removes an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (com.soffid.iam.base.model.DailyReportEntity entity);

	/**
	 * Loads an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public com.soffid.iam.base.model.DailyReportEntity load(java.lang.Long id);

	/**
	 * Loads all instances of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> loadAll();

	/**
	 * Creates a collection of {@link com.soffid.iam.base.model.DailyReportEntity} and adds it to the persistent store.
	 */
	public void create (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities);

	/**
	 * Updates a collection of {@link com.soffid.iam.base.model.DailyReportEntity} in the persistent store.
	 */
	public void update (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities);

	/**
	 * Removes a collection of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities);

	/**
	 * Removes an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (java.lang.Long id);

	/**
	 * Query of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 * parameter query HQL Query String
	 * parameter parameters HQL Parameters
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> query (String query, com.soffid.iam.model.Parameter[] parameters);

	/**
	 * Query of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 * parameter query HQL Query String
	 * parameter parameters HQL Parameters
	 * parameter maxResults max number of rows to return
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> query (String query, com.soffid.iam.model.Parameter[] parameters, com.soffid.iam.model.criteria.CriteriaSearchConfiguration criteria);

}
