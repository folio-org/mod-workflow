package org.folio.rest.workflow.exception;

public class WorkflowImportAlreadyImported extends WorkflowImportException {

  private static final long serialVersionUID = -703730144353588622L;

  private static final String MESSAGE = "The workflow cannot be imported because workflow '%s' is already imported for tenant '%s'.";

  public WorkflowImportAlreadyImported(String id, String tenant) {
    super(String.format(MESSAGE, id, tenant));
  }

  public WorkflowImportAlreadyImported(String id, String tenant, Exception e) {
    super(String.format(MESSAGE, id, tenant), e);
  }

}
