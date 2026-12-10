package org.folio.rest.workflow.exception;

public class WorkflowCreateAlreadyExistsException extends Exception {

  private static final long serialVersionUID = 11120352756118677L;

  private static final String MESSAGE = "The workflow cannot be created because a workflow with UUID '%s' and Version Tag '%s' already exists for tenant '%s'.";

  public WorkflowCreateAlreadyExistsException(String id, String versionTag, String tenant) {
    super(String.format(MESSAGE, id, versionTag, tenant));
  }

  public WorkflowCreateAlreadyExistsException(String id, String versionTag, String tenant, Exception e) {
    super(String.format(MESSAGE, id, versionTag, tenant), e);
  }

}
