package org.folio.rest.workflow.exception;

public class WorkflowAlreadyActiveException extends Exception {

  private static final long serialVersionUID = -7896387728725860219L;

  private static final String WORKFLOW_ALREADY_ACTIVE_MESSAGE = "The workflow: %s, is already active for tenant '%s'.";

  public WorkflowAlreadyActiveException(String id, String tenant) {
    super(String.format(WORKFLOW_ALREADY_ACTIVE_MESSAGE, id, tenant));
  }

  public WorkflowAlreadyActiveException(String id, String tenant, Exception e) {
    super(String.format(WORKFLOW_ALREADY_ACTIVE_MESSAGE, id, tenant), e);
  }

}
