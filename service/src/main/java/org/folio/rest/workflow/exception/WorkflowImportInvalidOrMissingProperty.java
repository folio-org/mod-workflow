package org.folio.rest.workflow.exception;

public class WorkflowImportInvalidOrMissingProperty extends WorkflowImportException {

  private static final long serialVersionUID = -703730144353588622L;

  private static final String MESSAGE = "The workflow cannot be imported because '%s' has an invalid or a missing property '%s' for tenant '%s'.";

  public WorkflowImportInvalidOrMissingProperty(String name, String property, String tenant) {
    super(String.format(MESSAGE, name, property, tenant));
  }

  public WorkflowImportInvalidOrMissingProperty(String name, String property, String tenant, Exception e) {
    super(String.format(MESSAGE, name, property, tenant), e);
  }

}
