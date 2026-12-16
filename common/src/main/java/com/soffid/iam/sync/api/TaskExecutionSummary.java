//
// (C) 2020 Soffid
//
//

package com.soffid.iam.sync.api;
/**
 * ValueObject TaskExecutionSummary
 **/
public class TaskExecutionSummary

		implements java.io.Serializable
 {

	/**
	 + The serial version UID of this class. Needed for serialization.
	 */
	private static final long serialVersionUID = 1;
	/**
	 * Attribute taskName

	 */
	private java.lang.String taskName;

	/**
	 * Attribute totalExecutions

	 */
	private long totalExecutions;

	/**
	 * Attribute totalErrors

	 */
	private long totalErrors;

	/**
	 * Attribute averageDurationSeconds

	 */
	private double averageDurationSeconds;

	public TaskExecutionSummary()
	{
	}

	public TaskExecutionSummary(java.lang.String taskName, long totalExecutions, long totalErrors, double averageDurationSeconds)
	{
		super();
		this.taskName = taskName;
		this.totalExecutions = totalExecutions;
		this.totalErrors = totalErrors;
		this.averageDurationSeconds = averageDurationSeconds;
	}

	public TaskExecutionSummary(TaskExecutionSummary otherBean)
	{
		this(otherBean.taskName, otherBean.totalExecutions, otherBean.totalErrors, otherBean.averageDurationSeconds);
	}

	/**
	 * Gets value for attribute taskName
	 */
	public java.lang.String getTaskName() {
		return this.taskName;
	}

	/**
	 * Sets value for attribute taskName
	 */
	public void setTaskName(java.lang.String taskName) {
		this.taskName = taskName;
	}

	/**
	 * Gets value for attribute totalExecutions
	 */
	public long getTotalExecutions() {
		return this.totalExecutions;
	}

	/**
	 * Sets value for attribute totalExecutions
	 */
	public void setTotalExecutions(long totalExecutions) {
		this.totalExecutions = totalExecutions;
	}

	/**
	 * Gets value for attribute totalErrors
	 */
	public long getTotalErrors() {
		return this.totalErrors;
	}

	/**
	 * Sets value for attribute totalErrors
	 */
	public void setTotalErrors(long totalErrors) {
		this.totalErrors = totalErrors;
	}

	/**
	 * Gets value for attribute averageDurationSeconds
	 */
	public double getAverageDurationSeconds() {
		return this.averageDurationSeconds;
	}

	/**
	 * Sets value for attribute averageDurationSeconds
	 */
	public void setAverageDurationSeconds(double averageDurationSeconds) {
		this.averageDurationSeconds = averageDurationSeconds;
	}

	/**
	 * Returns a string representation of the value object.
	 */
	public String toString()
	{
		StringBuffer b = new StringBuffer();
		b.append (getClass().getName());
		b.append ("[taskName: ");
		b.append (this.taskName);
		b.append (", totalExecutions: ");
		b.append (this.totalExecutions);
		b.append (", totalErrors: ");
		b.append (this.totalErrors);
		b.append (", averageDurationSeconds: ");
		b.append (this.averageDurationSeconds);
		b.append ("]");
		return b.toString();
	}

}
