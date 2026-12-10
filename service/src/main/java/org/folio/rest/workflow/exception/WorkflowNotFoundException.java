package org.folio.rest.workflow.exception;

public class WorkflowNotFoundException extends Exception {

  private static final long serialVersionUID = -7896387728725860219L;

  private static final String WORKFLOW_NOT_FOUND_MESSAGE = "The workflow '%s' cannot be found for tenant '%s'.";

  public WorkflowNotFoundException(String id, String tenant) {
    super(String.format(WORKFLOW_NOT_FOUND_MESSAGE, id, tenant));
  }

  public WorkflowNotFoundException(String id, String tenant, Exception e) {
    super(String.format(WORKFLOW_NOT_FOUND_MESSAGE, id, tenant), e);
  }

}
