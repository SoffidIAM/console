//
// (c) 2014 Soffid
//
//
package com.soffid.iam.base.model;
/**
 * DAO Base for Entity DailyReportEntity
 */
public abstract class DailyReportEntityDaoBase
	extends org.springframework.orm.hibernate3.support.HibernateDaoSupport
	implements com.soffid.iam.base.model.DailyReportEntityDao
{
	com.soffid.iam.base.model.TenantEntityDao tenantEntityDao;

	/**
	 * Sets reference to <code>tenantEntityDao</code>.
	 */
	public void setTenantEntityDao (com.soffid.iam.base.model.TenantEntityDao tenantEntityDao) {
		this.tenantEntityDao = tenantEntityDao;
	}

	/**
	 * Gets reference to <code>tenantEntityDao</code>.
	 */
	public com.soffid.iam.base.model.TenantEntityDao getTenantEntityDao () {
		return tenantEntityDao;
	}


	/**
	 * Operation findByDay
	 * @param date
	 * @return
	**/
	public com.soffid.iam.base.model.DailyReportEntity findByDay(
	    java.lang.String date)
	
	{
		return findByDay((com.soffid.iam.model.criteria.CriteriaSearchConfiguration) null			, date);
	}
	/**
	 * CriteriaSearchConfiguration implementation
	 */
	public com.soffid.iam.base.model.DailyReportEntity findByDay(final com.soffid.iam.model.criteria.CriteriaSearchConfiguration criteria, java.lang.String date)
	
	{
		return findByDay("select r from com.soffid.iam.base.model.DailyReportEntity as r where r.tenant.id = :tenantId and r.date = :date",
			criteria, date);
	}
	/**
	 * Internal implementation
	 */
	public com.soffid.iam.base.model.DailyReportEntity findByDay(final java.lang.String queryString, com.soffid.iam.model.criteria.CriteriaSearchConfiguration criteria, java.lang.String date)
	
	{
		try
		{
			org.hibernate.Query queryObject = super.getSession(false).createQuery(queryString);
			queryObject.setParameter("date", date, org.hibernate.Hibernate.STRING);
			queryObject.setParameter("tenantId", com.soffid.iam.utils.Security.getCurrentTenantId());
			if (criteria != null && criteria.getMaximumResultSize () != null) {
				queryObject.setMaxResults (criteria.getMaximumResultSize ().intValue()); 
			}
			if (criteria != null && criteria.getFirstResult () != null) {
				queryObject.setFirstResult (criteria.getFirstResult().intValue()); 
			}
			java.util.Set results = new java.util.LinkedHashSet(queryObject.list());
			com.soffid.iam.base.model.DailyReportEntity result = null;
			if (results.size() > 1) {
				throw new org.springframework.dao.InvalidDataAccessResourceUsageException(
					"More than one instance of 'com.soffid.iam.base.model.DailyReportEntity' was found when executing query --> '" + queryString + "'");
			}
			else if (results.size() == 1)
			{
				result = (com.soffid.iam.base.model.DailyReportEntity) results.iterator().next();
			}
			return result;
		}
		catch (org.hibernate.HibernateException ex) 
		{
			throw super.convertHibernateAccessException(ex);
		}
	}
	/**
	 *  Copy data to {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public void toDailyReport(com.soffid.iam.base.model.DailyReportEntity source, com.soffid.iam.base.api.DailyReport target) {
		// Attributes for DailyReport
		target.setId(source.getId());
		target.setDate(source.getDate());
		target.setReport(source.getReport());
		// Incompatible types source.tenant and target.tenant
		target.setCreatedOn(source.getCreatedOn());
		target.setCreatedBy(source.getCreatedBy());
		target.setUpdatedOn(source.getUpdatedOn());
		target.setUpdatedBy(source.getUpdatedBy());
		target.setDeletedOn(source.getDeletedOn());
		target.setDeletedBy(source.getDeletedBy());
	}

	/**
	 *  Transforms to {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public com.soffid.iam.base.api.DailyReport toDailyReport(com.soffid.iam.base.model.DailyReportEntity entity) {
		final com.soffid.iam.base.api.DailyReport target = new com.soffid.iam.base.api.DailyReport();
		this.toDailyReport(entity, target);
		return target;
	}

	/**
	 *  Transforms to {@link com.soffid.iam.base.api.DailyReport} list 
	 */
	public java.util.List<com.soffid.iam.base.api.DailyReport> toDailyReportList (java.util.Collection<com.soffid.iam.base.model.DailyReportEntity> instances) {
		if (instances == null)
			return null;
		else {
			java.util.LinkedList<com.soffid.iam.base.api.DailyReport> list =
				new java.util.LinkedList<com.soffid.iam.base.api.DailyReport>();
			for (final com.soffid.iam.base.model.DailyReportEntity instance: instances)
			{
				list.add( toDailyReport(instance));
			}
			return list;
		}
	}
	/**
	 *  Copy data from {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public void dailyReportToEntity (com.soffid.iam.base.api.DailyReport source, com.soffid.iam.base.model.DailyReportEntity target, boolean copyIfNull) {
		// Attributes for DailyReportEntity
		if (copyIfNull || source.getDate() != null)
		{
			target.setDate(source.getDate());
		}
		if (copyIfNull || source.getReport() != null)
		{
			target.setReport(source.getReport());
		}
		if (copyIfNull || source.getTenant() != null)
		{
			// Incompatible types source.tenant and target.tenant
		}
		if (copyIfNull || source.getCreatedOn() != null)
		{
			target.setCreatedOn(source.getCreatedOn());
		}
		if (copyIfNull || source.getCreatedBy() != null)
		{
			target.setCreatedBy(source.getCreatedBy());
		}
		if (copyIfNull || source.getUpdatedOn() != null)
		{
			target.setUpdatedOn(source.getUpdatedOn());
		}
		if (copyIfNull || source.getUpdatedBy() != null)
		{
			target.setUpdatedBy(source.getUpdatedBy());
		}
		if (copyIfNull || source.getDeletedOn() != null)
		{
			target.setDeletedOn(source.getDeletedOn());
		}
		if (copyIfNull || source.getDeletedBy() != null)
		{
			target.setDeletedBy(source.getDeletedBy());
		}
	}

	/**
	 *  Transforms from {@link com.soffid.iam.base.api.DailyReport} object 
	 */
	public com.soffid.iam.base.model.DailyReportEntity dailyReportToEntity (com.soffid.iam.base.api.DailyReport instance) {
		com.soffid.iam.base.model.DailyReportEntity entity = null;
		if (instance.getId() != null) 
			entity = load(instance.getId());
		if (entity == null)
			entity = newDailyReportEntity();
		dailyReportToEntity(instance, entity, true);
		return entity;
	}

	/**
	 *  Transforms from {@link com.soffid.iam.base.api.DailyReport} list 
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity>  dailyReportToEntityList (java.util.Collection<com.soffid.iam.base.api.DailyReport> instances) 
	{
		if (instances == null)
			return null;
		java.util.LinkedList<com.soffid.iam.base.model.DailyReportEntity> list =
			new java.util.LinkedList<com.soffid.iam.base.model.DailyReportEntity>();
		for (com.soffid.iam.base.api.DailyReport instance: instances)
		{
			list.add (dailyReportToEntity(instance));
		}
		return list;
	}

	/**
	 * Creates an instance of {@link com.soffid.iam.base.model.DailyReportEntity} .
	 */
	public com.soffid.iam.base.model.DailyReportEntity newDailyReportEntity()
	{
		return new com.soffid.iam.base.model.DailyReportEntityImpl();
	}

	/**
	 * Loads an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public com.soffid.iam.base.model.DailyReportEntity load(java.lang.Long id) {
		if (id == null) {
			throw new IllegalArgumentException("id cannot be null");
		}
		com.soffid.iam.base.model.DailyReportEntity result = (com.soffid.iam.base.model.DailyReportEntity) this.getHibernateTemplate().get(com.soffid.iam.base.model.DailyReportEntityImpl.class, id);

		if ( result != null && ! com.soffid.iam.utils.Security.isAuthorizedTenant( result.getTenant())) 
			return null;

		return result;
	}
	/**
	 * Loads all instances of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> loadAll() {
		org.hibernate.Query queryObject = super.getSession(false).createQuery
			("from com.soffid.iam.base.model.DailyReportEntity where tenant.id=:tenantId");
		queryObject.setParameter("tenantId", com.soffid.iam.utils.Security.getCurrentTenantId());
		return (java.util.List<com.soffid.iam.base.model.DailyReportEntity> ) queryObject.list();
	};

	/**
	 * Adds an instance of {@link com.soffid.iam.base.model.DailyReportEntity} to the persistent store.
	 */
	public void create (com.soffid.iam.base.model.DailyReportEntity entity)
	{
		if (entity == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.create - 'entity' can not be null");
		}

		entity.setTenant  ( getTenantEntityDao().load (com.soffid.iam.utils.Security.getCurrentTenantId()) );
		entity.setCreatedOn(new java.util.Date());
		entity.setCreatedBy(com.soffid.iam.utils.Security.getCurrentAccount());
		entity.setUpdatedOn(new java.util.Date());
		entity.setUpdatedBy(com.soffid.iam.utils.Security.getCurrentAccount());
		this.getHibernateTemplate().save(entity);
		this.getHibernateTemplate().flush();
	}

	/**
	 * Updates an instance of {@link com.soffid.iam.base.model.DailyReportEntity} at the persistent store.
	 */
	public void update (com.soffid.iam.base.model.DailyReportEntity entity)
	{
		if (entity == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.update - 'entity' can not be null");
		}
		entity.setUpdatedOn(new java.util.Date());
		entity.setUpdatedBy(com.soffid.iam.utils.Security.getCurrentAccount());
		this.getHibernateTemplate().update(entity);
		this.getHibernateTemplate().flush();
	}

	/**
	 * Removes an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (com.soffid.iam.base.model.DailyReportEntity entity)
	{
		if (entity == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.remove - 'entity' can not be null");
		}
		this.getHibernateTemplate().delete(entity);
		this.getHibernateTemplate().flush();
	}

	/**
	 * Creates a collection of {@link com.soffid.iam.base.model.DailyReportEntity} and adds it to the persistent store.
	 */
	public void create (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities) {
		if (entities == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.create - 'entities' cannot be null");
		}
		for (com.soffid.iam.base.model.DailyReportEntity entity: entities) { 
			create(entity);
		}
	}

	/**
	 * Updates a collection of {@link com.soffid.iam.base.model.DailyReportEntity} in the persistent store.
	 */
	public void update (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities) {
		if (entities == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.update - 'entities' cannot be null");
		}
		for (com.soffid.iam.base.model.DailyReportEntity entity: entities) { 
			update(entity);
		}
	}

	/**
	 * Removes a collection of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (java.util.Collection<? extends com.soffid.iam.base.model.DailyReportEntity> entities) {
		if (entities == null)
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.remove - 'entities' cannot be null");
		}
		for (com.soffid.iam.base.model.DailyReportEntity entity: entities) { 
			remove(entity);
		}
	}

	/**
	 * Removes an instance of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 */
	public void remove (java.lang.Long id)
	{
		if (id == null) 
		{
			throw new IllegalArgumentException(
				"DailyReportEntityDao.remove - 'id' can not be null");
		}
		com.soffid.iam.base.model.DailyReportEntity entity = this.load(id);
		if (entity != null)
			this.remove(entity);
	}

	/**
	 * Query of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 * parameter query HQL Query String
	 * parameter parameters HQL Parameters
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> query (String queryString, com.soffid.iam.model.Parameter[] parameters)
	{
		try {
			java.util.List results = new com.soffid.iam.model.QueryBuilder().query(this,
				queryString, parameters);
			return (java.util.List<com.soffid.iam.base.model.DailyReportEntity>) results;
		} catch (org.hibernate.HibernateException ex) {
			throw super.convertHibernateAccessException(ex);
		}
	}

	/**
	 * Query of {@link com.soffid.iam.base.model.DailyReportEntity} from the persistent store.
	 * parameter query HQL Query String
	 * parameter parameters HQL Parameters
	 * parameter maxResults max number of rows to return
	 */
	public java.util.List<com.soffid.iam.base.model.DailyReportEntity> query (String queryString, com.soffid.iam.model.Parameter[] parameters, com.soffid.iam.model.criteria.CriteriaSearchConfiguration criteria)
	{
		try {
			java.util.List results = new com.soffid.iam.model.QueryBuilder().query(this,
				queryString, parameters, criteria);
			return (java.util.List<com.soffid.iam.base.model.DailyReportEntity>) results;
		} catch (org.hibernate.HibernateException ex) {
			throw super.convertHibernateAccessException(ex);
		}
	}

}
